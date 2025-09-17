package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import org.springframework.stereotype.Repository;

@Repository
public interface JdbcAdRoleMappingRepository {

    Long findRoleIdByAdRoleName(String adRoleName);

}
