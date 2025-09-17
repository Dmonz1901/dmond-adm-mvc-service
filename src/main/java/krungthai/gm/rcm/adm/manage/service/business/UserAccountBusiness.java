package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.MeUserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;

import java.util.List;
import java.util.Optional;

public interface UserAccountBusiness {

    UserAccountDTO addUser(CreateUserAccountVM createUserAccountVM) throws ErrorException;

    UserAccountDTO updateUser(UpdateUserAccountVM updateUserAccountVM) throws ErrorException;

    void removeUser(Long id) throws ErrorException;

    List<UserAccountDTO> listAllUserAccount();

    UserAccountDTO findUserAccountByUserId(Long userId) throws ErrorException;

    UserAccountDTO findUserAccountByUsername(String username);

    SearchDTO searchAdByUsername(SearchUserAccountVM searchVM);

    Optional<UserAccountDTO> findAdminOrUserByUsername(String username);

    SearchDTO searchUserAccount(SearchUserAccountVM searchUserAccountVM);

    MeUserAccountDTO getMeUserAccountDTO(String username) throws ErrorException;
}
