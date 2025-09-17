package krungthai.gm.rcm.adm.manage.service.mapper;

import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.MeUserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.model.UserAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserAccountMapper {

//    @Mapping(source = "roleId", target = "role.roleId")
//    UserAccount createUserAccountVMoUserAccount(CreateUserAccountVM createUserAccountVM);
//
//    @Mapping(source = "roleId", target = "role.roleId")
//    UserAccount updateUserAccountVMToUserAccount(UpdateUserAccountVM updateUserAccountVM);

    UserAccountDTO createUserAccountVMToUserAccountDTO(CreateUserAccountVM createUserAccountVM);

    UserAccountDTO updateUserAccountVMToUserAccountDTO(UpdateUserAccountVM updateUserAccountVM);

    @Mapping(source = "userAccount.role.roleId", target = "roleId")
    @Mapping(source = "userAccount.role.roleCode", target = "roleCode")
    @Mapping(source = "userAccount.role.roleName", target = "roleName")
    @Mapping(source = "userAccount.role.defaultMenuId", target = "defaultMenuPath")
    UserAccountDTO userAccountToUserAccountDto(UserAccount userAccount);

    List<UserAccountDTO> userAccountToUserAccountDto(List<UserAccount> userAccount);

    MeUserAccountDTO toMeUserAccountDTO(UserAccountDTO uerAccountDTO);

    @Mapping(source = "roleId", target = "role.roleId")
    UserAccount uerAccountDTOToUserAccount(UserAccountDTO uerAccountDTO);


}
