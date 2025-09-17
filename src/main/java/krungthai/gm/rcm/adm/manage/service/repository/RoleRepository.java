package krungthai.gm.rcm.adm.manage.service.repository;

import krungthai.gm.rcm.adm.manage.service.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

	boolean existsByRoleIdAndActive(Long id, boolean active);

	boolean existsByRoleCode(String roleCode);

	boolean existsByRoleIdNotAndRoleCode(Long roleId, String roleCode);

}

