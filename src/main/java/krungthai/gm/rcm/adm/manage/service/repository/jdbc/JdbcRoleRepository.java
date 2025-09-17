package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JdbcRoleRepository {

    List<RoleDTO> findAll();

    SearchDTO searchRole(SearchRoleVM searchRoleVM);
    
}
