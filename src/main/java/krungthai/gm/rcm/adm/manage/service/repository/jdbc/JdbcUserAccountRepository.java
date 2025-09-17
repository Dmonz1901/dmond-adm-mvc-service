package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import org.springframework.stereotype.Repository;

@Repository
public interface JdbcUserAccountRepository {

    UserAccountDTO saveUserAccount(UserAccountDTO user);

    UserAccountDTO findByUsername(String username);

    SearchDTO searchUserAccount(SearchUserAccountVM searchVM);
    
}
