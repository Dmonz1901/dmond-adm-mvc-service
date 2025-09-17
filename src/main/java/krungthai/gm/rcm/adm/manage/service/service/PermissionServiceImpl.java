package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.model.Permission;
import krungthai.gm.rcm.adm.manage.service.repository.PermissionRepository;
import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcPermissionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    private final JdbcPermissionRepository jdbcPermissionRepository;

    @Override
    public boolean existsById(Long id) {
        return permissionRepository.existsById(id);
    }

    @Override
    public boolean existsByRoleRoleId(Long roleId) {
        return permissionRepository.existsByRoleRoleId(roleId);
    }

    @Override
    public boolean existsByMenuMenuIdAndRoleRoleId(Long menuId, Long roleId) {
        return permissionRepository.existsByMenuMenuIdAndRoleRoleId(menuId, roleId);
    }

    @Override
    public boolean existsByPermissionIdNotAndMenuMenuIdAndRoleRoleId(Long permissionId, Long menuId, Long roleId) {
        return permissionRepository.existsByPermissionIdNotAndMenuMenuIdAndRoleRoleId(permissionId, menuId, roleId);
    }

    @Override
    public List<Permission> findByRoleRoleId(long roleId) {
        return permissionRepository.findByRoleRoleId(roleId);
    }

    @Override
    public List<MenuDTO> getMainMenu(long roleId) {
        return jdbcPermissionRepository.getMainMenu(roleId);
    }

    @Override
    public List<MenuDTO> getScreenMenu(long roleId) {
        return jdbcPermissionRepository.getScreenMenu(roleId);
    }

    @Override
    public List<Permission> saveAllPermission(List<Permission> permissionList) {
        return permissionRepository.saveAll(permissionList);
    }

    @Override
    public void deleteAllByRoleRoleId(Long roleId) {
        permissionRepository.deleteAllByRoleRoleId(roleId);
    }

}
