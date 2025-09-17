package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JdbcPermissionRepository {

    List<MenuDTO> getMainMenu(long roleId);

    List<MenuDTO> getScreenMenu(long roleId);

}
