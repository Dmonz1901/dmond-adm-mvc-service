package krungthai.gm.rcm.adm.manage.service.repository;

import krungthai.gm.rcm.adm.manage.service.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface PermissionRepository extends JpaRepository<Permission, Long> {

    @Transactional
    void deleteAllByRoleRoleId(Long roleId);

    boolean existsByRoleRoleId(Long roleId);

    boolean existsByMenuMenuIdAndRoleRoleId(Long menuId, Long roleId);

     boolean existsByPermissionIdNotAndMenuMenuIdAndRoleRoleId(Long id, Long menuId, Long roleId);

    List<Permission> findByRoleRoleId(Long roleId);

}


