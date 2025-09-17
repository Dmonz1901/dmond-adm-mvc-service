package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.controller.vm.*;
import krungthai.gm.rcm.adm.manage.service.dto.PermissionDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RolePermissionDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import krungthai.gm.rcm.adm.manage.service.mapper.RoleMapper;
import krungthai.gm.rcm.adm.manage.service.model.Menu;
import krungthai.gm.rcm.adm.manage.service.model.Permission;
import krungthai.gm.rcm.adm.manage.service.model.Role;
import krungthai.gm.rcm.adm.manage.service.service.MenuService;
import krungthai.gm.rcm.adm.manage.service.service.PermissionService;
import krungthai.gm.rcm.adm.manage.service.service.RoleService;
import krungthai.gm.rcm.adm.manage.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class PermissionBusinessImpl implements PermissionBusiness {

    private static final String ROLE = "role";
    private static final String ROLE_PERMISSION = "role permission";
    private static final String CREATE = "create";
    private static final String UPDATE = "update";

    private final PermissionService permissionService;

    private final RoleService roleService;

    private final MenuService menuService;

    private final RoleMapper roleMapper;

    // ******************************** Role Permission ********************************

    private static void logError(String action, String menu) {
        log.warn("Can not {} {}", action, menu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RolePermissionDTO createRolePermission(CreateRolePermissionVM createRolePermissionVM) throws ErrorException {
        List<Permission> permissionList = new ArrayList<>();
        List<Permission> response = new ArrayList<>();

        // **************** Save role ****************
        Long defaultMenuId = createRolePermissionVM.getRole().getDefaultMenuId();
        boolean checkDefaultMenu = createRolePermissionVM.getPermission().stream()
                .filter(p -> defaultMenuId.equals(p.getMenuId()))
                .anyMatch(p -> p.getActionCode() != null && p.getActionCode().contains(Action.VIEW));

        if (!checkDefaultMenu) {
            logError(CREATE, ROLE);
            // Role code {} already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0020
                    , String.valueOf(defaultMenuId))
                    , ErrorCode.EC8004);
        }
        log.info("Create role request {}", ObjectMapperUtils.writeValueAsString(createRolePermissionVM.getRole()));
        Role role = createRole(createRolePermissionVM.getRole());
        // **************** Save permission ****************
        if (!CollectionUtils.isEmpty(createRolePermissionVM.getPermission())) {
            for (CreatePermissionVM createPermissionVM : createRolePermissionVM.getPermission()) {
                permissionList.add(createPermission(createPermissionVM, role));
            }

            log.info("Create permission request {}", ObjectMapperUtils.writeValueAsString(permissionList));
            response = permissionService.saveAllPermission(permissionList);
        }

        return new RolePermissionDTO(
                roleMapper.roleToRoleDTO(role),
                roleMapper.rolePermissionToRolePermissionRefDTO(response)
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RolePermissionDTO updateRolePermission(UpdateRolePermissionVM updateRolePermissionVM) throws ErrorException {
        List<Permission> permissionList = new ArrayList<>();
        List<Permission> response = new ArrayList<>();

        // **************** Update role ****************
        Long defaultMenuId = updateRolePermissionVM.getRole().getDefaultMenuId();
        boolean checkDefaultMenu = updateRolePermissionVM.getPermission().stream()
                .filter(p -> defaultMenuId.equals(p.getMenuId()))
                .anyMatch(p -> p.getActionCode() != null && p.getActionCode().contains(Action.VIEW));

        if (!checkDefaultMenu) {
            logError(CREATE, ROLE);
            // Role code {} already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0020
                    , String.valueOf(defaultMenuId))
                    , ErrorCode.EC8004);
        }

        log.info("Update role request {}", ObjectMapperUtils.writeValueAsString(updateRolePermissionVM.getRole()));
        Role role = updateRole(updateRolePermissionVM.getRole());
        // **************** Save and Update permission ****************
        if (!CollectionUtils.isEmpty(updateRolePermissionVM.getPermission())) {
            for (UpdatePermissionVM updatePermissionVM : updateRolePermissionVM.getPermission()) {
                if (ObjectUtils.isEmpty(updatePermissionVM.getPermissionId())) {
                    permissionList.add(createPermission(updatePermissionVM, role));
                } else {
                    permissionList.add(updatePermission(updatePermissionVM, role));
                }
            }

            log.info("Update permission request {}", ObjectMapperUtils.writeValueAsString(permissionList));
            response = permissionService.saveAllPermission(permissionList);
        }

        return new RolePermissionDTO(
                roleMapper.roleToRoleDTO(role),
                roleMapper.rolePermissionToRolePermissionRefDTO(response)
        );
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeRole(Long roleId) throws ErrorException {
        boolean existsById = roleService.existsById(roleId);
        if (!existsById) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , ROLE_ID + " " + roleId)
                    , ErrorCode.EC8004);
        }

        // Delete permission
        boolean existsByRoleRoleId = permissionService.existsByRoleRoleId(roleId);
        if (existsByRoleRoleId) {
            permissionService.deleteAllByRoleRoleId(roleId);
        }

        // Delete role
        roleService.deleteRoleById(roleId);
    }

    @Override
    public RolePermissionDTO findRolePermissionByRoleId(Long roleId) throws ErrorException {
        List<Permission> permissionList = permissionService.findByRoleRoleId(roleId);
        log.debug("Response permission {}", ObjectMapperUtils.writeValueAsString(permissionList));

        RoleDTO roleDTO = roleMapper.roleToRoleDTO(roleService.findById(roleId)
                .orElseThrow(() -> //Role id {} is not found
                        new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                                , ROLE_ID + " " + roleId)
                                , ErrorCode.EC8004)));
        log.debug("Response role {}", ObjectMapperUtils.writeValueAsString(roleId));

        List<PermissionDTO> permissionDTOList = roleMapper.rolePermissionToRolePermissionRefDTO(permissionList);
        permissionDTOList.sort(
                Comparator.comparing(PermissionDTO::refMenuId, Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(PermissionDTO::sortIndex, Comparator.nullsLast(Comparator.naturalOrder()))
        );

        return new RolePermissionDTO(roleDTO, permissionDTOList);
    }

    @Override
    public SearchDTO searchRole(SearchRoleVM searchRoleVM) {
        return roleService.searchRole(searchRoleVM);
    }

    private Permission createPermission(CreatePermissionVM createPermissionVM, Role role) throws ErrorException {
        if (!menuService.existsByMenuIdAndActive(createPermissionVM.getMenuId(), true)) {
            logError(CREATE, ROLE_PERMISSION);
            //Menu id {} is not found
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , MENU_ID + " " + createPermissionVM.getMenuId())
                    , ErrorCode.EC8004);
        }

        if (permissionService.existsByMenuMenuIdAndRoleRoleId(createPermissionVM.getMenuId(), role.getRoleId())) {
            logError(CREATE, ROLE_PERMISSION);
            //Menu id {} and Role id {} are already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0004
                    , MENU_ID + " " + createPermissionVM.getMenuId()
                    , ROLE_ID + " " + role.getRoleId())
                    , ErrorCode.EC8001);
        }

        Permission permission = new Permission();
        permission.setRole(role);
        permission.setMenu(Menu.builder().menuId(createPermissionVM.getMenuId()).build());
        permission.setActionCode(createPermissionVM.getActionCode());
        return permission;
    }

    private Role createRole(CreateRoleVM createRoleVM) throws ErrorException {
        if (roleService.existsByRoleCode(createRoleVM.getRoleCode())) {
            logError(CREATE, ROLE);
            // Role code {} already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0003
                    , ROLE_CODE + " " + createRoleVM.getRoleCode())
                    , ErrorCode.EC8001);
        }

        return roleService.saveRole(roleMapper.createRoleVMToRole(createRoleVM));
    }

    private Permission updatePermission(UpdatePermissionVM updatePermissionVM, Role role) throws ErrorException {
        if (!menuService.existsByMenuIdAndActive(updatePermissionVM.getMenuId(), true)) {
            logError(UPDATE, ROLE_PERMISSION);
            //Menu id {} is not found
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , MENU_ID + " " + updatePermissionVM.getMenuId())
                    , ErrorCode.EC8004);
        }

        if (!permissionService.existsById(updatePermissionVM.getPermissionId())) {
            logError(UPDATE, ROLE_PERMISSION);
            // Role permission id {} not found
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , ROLE_PERMISSION_ID + " " + updatePermissionVM.getPermissionId())
                    , ErrorCode.EC8003);
        }

        if (permissionService.existsByPermissionIdNotAndMenuMenuIdAndRoleRoleId(updatePermissionVM.getPermissionId(), updatePermissionVM.getMenuId(), role.getRoleId())) {
            logError(UPDATE, ROLE_PERMISSION);
            //Role Permission id {}, menu id {} and role id {} are already exist
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0004
                    , ROLE_PERMISSION_ID + " " + updatePermissionVM.getPermissionId()
                            + ", " + MENU_ID + " " + updatePermissionVM.getMenuId()
                    , ROLE_ID + " " + role.getRoleId())
                    , ErrorCode.EC8001);
        }

        Permission permission = new Permission();
        permission.setRole(role);
        permission.setPermissionId(updatePermissionVM.getPermissionId());
        permission.setMenu(Menu.builder().menuId(updatePermissionVM.getMenuId()).build());
        permission.setActionCode(updatePermissionVM.getActionCode());
        return permission;
    }

    private Role updateRole(UpdateRoleVM updateRoleVM) throws ErrorException {
        if (!roleService.existsById(updateRoleVM.getRoleId())) {
            logError(UPDATE, ROLE);
            // Role code {} is not found
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                    , ROLE_CODE + " " + updateRoleVM.getRoleCode())
                    , ErrorCode.EC8004);
        }

        if (roleService.existsByRoleIdNotAndRoleCode(updateRoleVM.getRoleId(), updateRoleVM.getRoleCode())) {
            logError(UPDATE, ROLE);
            //Role code {} already exists
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0003
                    , ROLE_CODE + " " + updateRoleVM.getRoleCode())
                    , ErrorCode.EC8001);
        }

        return roleService.saveRole(roleMapper.updateRoleVMToRole(updateRoleVM));
    }
}
