package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.common.enums.MenuType;
import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.config.AdmUsersProperties;
import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.*;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import krungthai.gm.rcm.adm.manage.service.mapper.UserAccountMapper;
import krungthai.gm.rcm.adm.manage.service.model.Role;
import krungthai.gm.rcm.adm.manage.service.service.*;
import krungthai.gm.rcm.adm.manage.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.USERNAME;
import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.USER_ID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountBusinessImpl implements UserAccountBusiness {

    private static final String USER = "user";
    private static final String CREATE = "create";
    private static final String UPDATE = "update";

    private final AdmUsersProperties admUserConfig;

    private final UserAccountService userAccountService;

    private final LdapPersonService ldapPersonService;

    private final PermissionService permissionService;

    private final RoleService roleService;

    private final AdRoleMappingService adRoleMappingService;

    private final MenuService menuService;

    private final UserAccountMapper userAccountMapper;

    @Value("${app.adm.iam.enable}")
    private boolean iamEnable;

    private static void logError(String action) {
        log.warn("Can not {} {}", action, USER);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserAccountDTO addUser(CreateUserAccountVM createUserAccountVM) throws ErrorException {
        if (userAccountService.existsByUsername(createUserAccountVM.getUsername())) {
            logError(CREATE);
            // Username {} already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0003
                    , USERNAME + " " + createUserAccountVM.getUsername())
                    , ErrorCode.EC8001);
        }

        UserAccountDTO userAccountDTO = userAccountMapper.createUserAccountVMToUserAccountDTO(createUserAccountVM);
        setLdapPersonInformation(userAccountDTO);
        UserAccountDTO response = userAccountService.save(userAccountDTO);

        log.info("Create user account {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserAccountDTO updateUser(UpdateUserAccountVM updateUserAccountVM) throws ErrorException {
        if (!userAccountService.existsById(updateUserAccountVM.getUserId())) {
            logError(UPDATE);
            //  User id {} not found
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , USER_ID + " " + updateUserAccountVM.getUserId())
                    , ErrorCode.EC8003);
        }
        if (userAccountService.existsByUsernameAndUserIdNot(updateUserAccountVM.getUsername(), updateUserAccountVM.getUserId())) {
            logError(UPDATE);
            // Username {} is already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0003
                    , USERNAME + " " + updateUserAccountVM.getUsername())
                    , ErrorCode.EC8001);
        }

        UserAccountDTO userAccountDTO = userAccountMapper.updateUserAccountVMToUserAccountDTO(updateUserAccountVM);
        setLdapPersonInformation(userAccountDTO);
        UserAccountDTO response = userAccountService.save(userAccountDTO);

        log.debug("Update user account {}", ObjectMapperUtils.writeValueAsString(response));
        return response;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeUser(Long id) throws ErrorException {
        UserAccountDTO userAccount = userAccountService.findUserAccountByUserId(id);
        userAccountService.deleteById(userAccount.getUserId());
    }

    @Override
    public List<UserAccountDTO> listAllUserAccount() {
        return userAccountService.listAllUserAccount();
    }

    @Override
    public UserAccountDTO findUserAccountByUserId(Long userId) throws ErrorException {
        return userAccountService.findUserAccountByUserId(userId);
    }

    @Override
    public UserAccountDTO findUserAccountByUsername(String username) {
        return userAccountService.findUserAccountByUsername(username);
    }

    @Override
    public SearchDTO searchAdByUsername(SearchUserAccountVM searchVM) {
        return ldapPersonService.findAdListByUsername(searchVM);
    }

    @Override
    public Optional<UserAccountDTO> findAdminOrUserByUsername(String username) {
        // find admin
        var admUserDtoOpt = findByUsername(username);
        if (admUserDtoOpt.isPresent()) {
            log.info("Is SUPER ADMIN user");
            return admUserDtoOpt;
        }
        // find user
        return Optional.ofNullable(findUserAccountByUsername(username));
    }

    @Override
    public SearchDTO searchUserAccount(SearchUserAccountVM searchUserAccountVM) {
        return userAccountService.searchUserAccount(searchUserAccountVM);
    }

    @Override
    public MeUserAccountDTO getMeUserAccountDTO(String username) throws ErrorException {
        MeUserAccountDTO meUserAccountDTO;
        List<MenuDTO> mainMenu;
        List<MenuDTO> screenMenu;
        List<String> permissions = new ArrayList<>();

        // check user in db
        UserAccountDTO userAccountDTO = findAdminOrUserByUsername(username)
                .orElseThrow(() -> new ErrorException(ErrorFactory.build(ErrorCode.EC0007, username), ErrorCode.EC8003));
        log.info("Response user account {}", ObjectMapperUtils.writeValueAsString(userAccountDTO));

        if (!isAdmUser(username)) {
            // ------- is normal user
            // check user in ldap
            setLdapPersonInformation(userAccountDTO);

            userAccountService.saveAsync(userAccountDTO);

            meUserAccountDTO = userAccountMapper.toMeUserAccountDTO(userAccountDTO);
            meUserAccountDTO.setShortName(Character.toString(meUserAccountDTO.getFirstNameEn().charAt(0)).toUpperCase()
                    + Character.toString(meUserAccountDTO.getLastNameEn().charAt(0)).toUpperCase());

            CompletableFuture<List<MenuDTO>> mainMenuFuture = CompletableFuture.supplyAsync(() ->
                    permissionService.getMainMenu(userAccountDTO.getRoleId()));
            CompletableFuture<List<MenuDTO>> screenMenuFuture = CompletableFuture.supplyAsync(() ->
                    permissionService.getScreenMenu(userAccountDTO.getRoleId()));

            CompletableFuture<Void> combinedFuture = CompletableFuture.allOf(mainMenuFuture, screenMenuFuture);
            combinedFuture.join();

            mainMenu = mainMenuFuture.join();
            screenMenu = screenMenuFuture.join();

            // map main & screen menu
            mapMenu(mainMenu, permissions, screenMenu);
        } else {
            // ------- is super admin user
            meUserAccountDTO = userAccountMapper.toMeUserAccountDTO(userAccountDTO);
            meUserAccountDTO.setShortName(Character.toString(meUserAccountDTO.getFirstNameEn().charAt(0)).toUpperCase()
                    + Character.toString(meUserAccountDTO.getLastNameEn().charAt(0)).toUpperCase());

            CompletableFuture<List<MenuDTO>> mainMenuFuture = CompletableFuture.supplyAsync(menuService::getMainMenu);
            CompletableFuture<List<MenuDTO>> screenMenuFuture = CompletableFuture.supplyAsync(menuService::getScreenMenu);

            CompletableFuture<Void> combinedFuture = CompletableFuture.allOf(mainMenuFuture, screenMenuFuture);
            combinedFuture.join();

            mainMenu = mainMenuFuture.join();
            screenMenu = screenMenuFuture.join();

            // map main & screen menu
            mapMenu(mainMenu, permissions, screenMenu);

            meUserAccountDTO.setDefaultMenuPath(screenMenu.getFirst().menuPath());
        }
        log.info("Response main menu {}", ObjectMapperUtils.writeValueAsString(mainMenu));
        log.info("Response screen menu {}", ObjectMapperUtils.writeValueAsString(screenMenu));

        meUserAccountDTO.setPermissions(permissions);
        meUserAccountDTO.setMainMenu(mainMenu.stream()
                .sorted(Comparator.comparing(MenuDTO::sortIndex))
                .toList());
        meUserAccountDTO.setScreenMenu(screenMenu.stream()
                .sorted(Comparator.comparing(MenuDTO::sortIndex))
                .toList());

//        if (meUserAccountDTO.getDefaultMenuPath() != null) {
//            List<MenuDTO> menuDTOList = new ArrayList<>();
//            Long defaultMenuId = Long.valueOf(meUserAccountDTO.getDefaultMenuPath());
//
//            if (!mainMenu.isEmpty()) {
//                menuDTOList.addAll(mainMenu);
//            }
//
//            if (!screenMenu.isEmpty()) {
//                menuDTOList.addAll(screenMenu);
//            }
//
//            for (MenuDTO e : menuDTOList) {
//                if (defaultMenuId.equals(e.menuId())) {
//                    meUserAccountDTO.setDefaultMenuPath(e.menuPath());
//                    break;
//                }
//            }
//        }

        log.debug("Response user me account -> {}", ObjectMapperUtils.writeValueAsString(meUserAccountDTO));
        return meUserAccountDTO;
    }

    private static void mapMenu(List<MenuDTO> mainMenu, List<String> permissions, List<MenuDTO> screenMenu) {
        if (!CollectionUtils.isEmpty(mainMenu)) {
            mainMenu.stream().filter(e -> e.menuType().equals(MenuType.SCREEN.name())).toList().forEach(e ->
                    permissions.addAll(e.actionCode().stream()
                            .map(action -> e.menuCode() + "." + action.getValue())
                            .toList()));
        }

        if (!CollectionUtils.isEmpty(screenMenu)) {
            screenMenu.forEach(e -> permissions.addAll(e.actionCode().stream()
                    .map(action -> e.menuCode() + "." + action.getValue())
                    .toList()));
        }
    }

    private boolean isAdmUser(String username) {
        return getAdmUser(username) != null;
    }

    private void setLdapPersonInformation(UserAccountDTO userDto) throws ErrorException {
        log.info("Get ldap person by user name {}", ObjectMapperUtils.writeValueAsString(userDto.getUsername()));
        LdapPersonDTO ldapPersonDTO = ldapPersonService.findADByUsername(userDto.getUsername());
        if (ObjectUtils.isEmpty(ldapPersonDTO)) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0022
                    , USERNAME + " " + userDto.getUsername())
                    , ErrorCode.EC8003);
        }

        log.info("Response ldap person {}", ObjectMapperUtils.writeValueAsString(ldapPersonDTO));
        userDto.setFirstNameEn(ldapPersonDTO.getFirstNameEn());
        userDto.setLastNameEn(ldapPersonDTO.getLastNameEn());
        userDto.setFirstNameTh(ldapPersonDTO.getFirstNameTh());
        userDto.setLastNameTh(ldapPersonDTO.getLastNameTh());
        userDto.setEmail(StringUtils.isNotEmpty(ldapPersonDTO.getEmail()) ? ldapPersonDTO.getEmail() : "-");
        userDto.setDepartmentCode(ldapPersonDTO.getDepartmentCode());

//        String roleName = ldapPersonDTO.getRole().substring(system.length());
        if (iamEnable) {
            log.info("Ad IAM is enable");
            Long roleId = adRoleMappingService.findRoleIdByAdRoleName(ldapPersonDTO.getRole());
            if (userDto.getRoleId() == null) {
                userDto.setRoleId(roleId);
            } else {
                if (!userDto.getRoleId().equals(roleId)) {
                    Optional<Role> optionalRole = roleService.findById(roleId);
                    if (optionalRole.isPresent()) {
                        Role role = optionalRole.get();
                        userDto.setRoleId(role.getRoleId());
                        userDto.setRoleName(role.getRoleName());
                        userDto.setRoleCode(role.getRoleCode());
                    }
                }
            }
        }
    }

    private Optional<UserAccountDTO> findByUsername(String username) {
        AdmUserDTO admUser = getAdmUser(username);
        if (admUser == null) {
            return Optional.empty();
        }

        UserAccountDTO userDTO = UserAccountDTO.builder()
                .username(admUser.username())
                .firstNameEn(admUser.username())
                .lastNameEn(admUser.username())
                .roleCode(admUser.roleCode())
                .roleName(admUser.roleCode())
                .email("")
                .active(true)
                .departmentCode(null)
                .admin(true)
                .build();
        return Optional.ofNullable(userDTO);
    }

    private AdmUserDTO getAdmUser(String username) {
        return admUserConfig.getUsers().stream()
                .filter(o -> o.username().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

}
