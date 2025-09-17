package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;

import java.util.List;

public interface MenuService {

    boolean existsByMenuIdAndActive(Long menuId, boolean active);

    List<MenuDTO> getAllMenu();

    List<MenuDTO> getMainMenu();

    List<MenuDTO> getScreenMenu();

}
