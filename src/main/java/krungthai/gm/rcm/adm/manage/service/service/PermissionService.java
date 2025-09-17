package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.model.Permission;

import java.util.List;

public interface PermissionService {

	boolean existsById(Long id);

	boolean existsByRoleRoleId(Long roleId);

	boolean existsByMenuMenuIdAndRoleRoleId(Long menuId, Long roleId);

	boolean existsByPermissionIdNotAndMenuMenuIdAndRoleRoleId(Long permissionId, Long menuId, Long roleId);

	List<Permission> findByRoleRoleId(long roleId);

	List<MenuDTO> getMainMenu(long roleId);

	List<MenuDTO> getScreenMenu(long roleId);

	List<Permission> saveAllPermission(List<Permission> permissionList);

	void deleteAllByRoleRoleId(Long roleId);

}
