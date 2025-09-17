package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.model.Role;

import java.util.List;
import java.util.Optional;

public interface RoleService {

    boolean existsById(Long roleId);

    boolean existsByRoleIdAndActive(Long roleId, boolean active);

    boolean existsByRoleCode(String roleCode);

    boolean existsByRoleIdNotAndRoleCode(Long roleId, String roleCode);

    Optional<Role> findById(Long roleId);

    List<RoleDTO> getAllRole();

    SearchDTO searchRole(SearchRoleVM searchRoleVM);

    Role saveRole(Role role);

    void deleteRoleById(Long roleId);

}
