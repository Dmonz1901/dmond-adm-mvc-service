package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.mapper.MenuMapper;
import krungthai.gm.rcm.adm.manage.service.repository.MenuRepository;
import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcMenuRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;

    private final JdbcMenuRepository jdbcMenuRepository;

    private final MenuMapper menuMapper;

    @Override
    public boolean existsByMenuIdAndActive(Long menuId, boolean active) {
        return menuRepository.existsByMenuIdAndActive(menuId, active);
    }

    @Override
    public List<MenuDTO> getAllMenu() {
        return menuMapper.menuToMenuDto(menuRepository.findByActiveTrueOrderBySortIndexAsc());
    }

    @Override
    public List<MenuDTO> getMainMenu() {
        return jdbcMenuRepository.getMainMenu();
    }

    @Override
    public List<MenuDTO> getScreenMenu() {
        return jdbcMenuRepository.getScreenMenu();
    }
}
