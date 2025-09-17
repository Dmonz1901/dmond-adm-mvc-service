package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;

import java.util.List;

public interface UserAccountService {

    boolean existsById(Long userId);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndUserIdNot(String username, Long userId);

    UserAccountDTO findUserAccountByUserId(Long userId) throws ErrorException;

    UserAccountDTO findUserAccountByUsername(String username);

    List<UserAccountDTO> listAllUserAccount();

    SearchDTO searchUserAccount(SearchUserAccountVM searchUserAccountVM);

    UserAccountDTO save(UserAccountDTO userAccountDTO);

    void saveAsync(UserAccountDTO userAccountDTO);

    void deleteById(Long userId);
}
