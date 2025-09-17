//package krungthai.gm.rcm.adm.manage.service.service;
//
//import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
//import krungthai.gm.rcm.adm.manage.service.mapper.MenuMapper;
//import krungthai.gm.rcm.adm.manage.service.model.Menu;
//import krungthai.gm.rcm.adm.manage.service.repository.MenuRepository;
//import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcMenuRepository;
//import krungthai.gm.rcm.common.service.constants.enums.Action;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mapstruct.factory.Mappers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Spy;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//import org.springframework.context.annotation.Import;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Set;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//@MockitoSettings
//@Import(MenuService.class)
//class MenuServiceTest {
//
//    @Mock
//    private MenuRepository menuRepository;
//
//    @Mock
//    private JdbcMenuRepository jdbcMenuRepository;
//
//    @InjectMocks
//    private MenuServiceImpl menuServiceImpl;
//
//    @Spy
//    private MenuMapper menuMapper = Mappers.getMapper(MenuMapper.class);
//
//    //  ******* existsByMenuIdAndActive *******
//    @Test
//    void test_existsByMenuIdAndActive_given_roleIdAndActiveTrueNotFound_return_false() {
//        when(menuRepository.existsByMenuIdAndActive(any(), any()))
//                .thenReturn(false);
//
//        boolean response = menuServiceImpl.existsByMenuIdAndActive(1L, true);
//
//        //result
//        Assertions.assertFalse(response);
//        verify(menuRepository, times(1)).existsByMenuIdAndActive(1L, true);
//    }
//
//    @Test
//    void test_existsByMenuIdAndActive_given_roleIdAndActiveTrueFound_return_true() {
//        when(menuRepository.existsByMenuIdAndActive(any(), any()))
//                .thenReturn(true);
//
//        boolean response = menuServiceImpl.existsByMenuIdAndActive(1L, true);
//
//        //result
//        Assertions.assertTrue(response);
//        verify(menuRepository, times(1)).existsByMenuIdAndActive(1L, true);
//    }
//
//    @Test
//    void test_existsByMenuIdAndActive_given_roleIdAndActiveFalseNotFound_return_false() {
//        when(menuRepository.existsByMenuIdAndActive(any(), any()))
//                .thenReturn(false);
//
//        boolean response = menuServiceImpl.existsByMenuIdAndActive(1L, false);
//
//        //result
//        Assertions.assertFalse(response);
//        verify(menuRepository, times(1)).existsByMenuIdAndActive(1L, false);
//    }
//
//
//    @Test
//    void test_existsByMenuIdAndActive_given_roleIdAndActiveFalseFound_return_true() {
//        when(menuRepository.existsByMenuIdAndActive(any(), any()))
//                .thenReturn(true);
//
//        boolean response = menuServiceImpl.existsByMenuIdAndActive(1L, false);
//
//        //result
//        Assertions.assertTrue(response);
//        verify(menuRepository, times(1)).existsByMenuIdAndActive(1L, false);
//    }
//
//    //  ******* existsByMenuIdAndActive *******
//    @Test
//    void test_getAllMenu_return_dataListFound() {
//        when(menuRepository.findAll()).thenReturn(menuList());
//        when(menuMapper.menuToMenuDto(anyList())).thenReturn(menuDTOList());
//
//        List<MenuDTO> resultList = menuServiceImpl.getAllMenu();
//
//        Assertions.assertEquals(2, resultList.size());
//        verify(menuRepository, times(1)).findAll();
//        verify(menuMapper, times(1)).menuToMenuDto(anyList());
//    }
//
//    @Test
//    void test_getAllMenu_return_dataListNotFound() {
//        List<Menu> menuList = new ArrayList<>();
//        List<MenuDTO> menuDTOList = new ArrayList<>();
//
//        when(menuRepository.findAll()).thenReturn(menuList);
//        when(menuMapper.menuToMenuDto(menuList)).thenReturn(menuDTOList);
//
//        List<MenuDTO> resultList = menuServiceImpl.getAllMenu();
//
//        Assertions.assertEquals(0, resultList.size());
//        verify(menuRepository, times(1)).findAll();
//        verify(menuMapper, times(1)).menuToMenuDto(anyList());
//    }
//
//    //  ******* getMainMenu *******
//    @Test
//    void test_getMainMenu_return_dataListFound() {
//        when(jdbcMenuRepository.getMainMenu()).thenReturn(menuDTOList());
//
//        List<MenuDTO> mainMenu = menuServiceImpl.getMainMenu();
//
//        Assertions.assertEquals(2, mainMenu.size());
//        Assertions.assertEquals(1L, mainMenu.getFirst().menuId());
//        verify(jdbcMenuRepository, times(1)).getMainMenu();
//    }
//
//    @Test
//    void test_getMainMenu_return_dataListNotFound() {
//        when(jdbcMenuRepository.getMainMenu()).thenReturn(new ArrayList<>());
//
//        List<MenuDTO> mainMenu = menuServiceImpl.getMainMenu();
//
//        Assertions.assertEquals(0, mainMenu.size());
//        verify(jdbcMenuRepository, times(1)).getMainMenu();
//    }
//
//    @Test
//    void test_getScreenMenu_return_dataListFound() {
//        when(jdbcMenuRepository.getScreenMenu()).thenReturn(menuDTOList());
//
//        List<MenuDTO> screenMenu = menuServiceImpl.getScreenMenu();
//
//        Assertions.assertEquals(2, screenMenu.size());
//        Assertions.assertEquals(2L, screenMenu.get(1).menuId());
//        verify(jdbcMenuRepository, times(1)).getScreenMenu();
//    }
//
//    @Test
//    void test_getScreenMenu_return_dataListNotFound() {
//        when(jdbcMenuRepository.getScreenMenu()).thenReturn(new ArrayList<>());
//
//        List<MenuDTO> screenMenu = menuServiceImpl.getScreenMenu();
//
//        Assertions.assertEquals(0, screenMenu.size());
//        verify(jdbcMenuRepository, times(1)).getScreenMenu();
//    }
//
//    List<MenuDTO> menuDTOList() {
//        return List.of(
//                new MenuDTO(1L, "DASHBOARD", "Dashboard", "/dashboard", "PAGE",
//                        "1", null, true, Set.of(Action.CREATE, Action.VIEW, Action.DELETE, Action.EDIT)),
//                new MenuDTO(2L, "SETTINGS", "Settings", "/settings", "PAGE",
//                        "2", null, true, Set.of(Action.VIEW)));
//    }
//
//    List<Menu> menuList() {
//        return List.of(
//                new Menu(1L, "DASHBOARD", "Dashboard", "/dashboard", "PAGE",
//                        "1", null, true, Set.of(Action.CREATE, Action.VIEW, Action.DELETE, Action.EDIT)),
//                new Menu(2L, "SETTINGS", "Settings", "/settings", "PAGE",
//                        "2", null, true, Set.of(Action.VIEW)));
//    }
//
//}
