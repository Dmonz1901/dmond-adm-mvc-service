//package krungthai.gm.rcm.adm.manage.service.business;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
//import krungthai.gm.rcm.adm.manage.service.model.Menu;
//import krungthai.gm.rcm.adm.manage.service.service.MenuServiceImpl;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//@MockitoSettings
//class MenuBusinessImplTest {
//
//    @InjectMocks
//    private MenuBusinessImpl menuBusiness;
//
//    @MockBean
//    private MenuServiceImpl menuService;
//
//    @BeforeEach
//    void setUp() {
//        menuService = mock(MenuServiceImpl.class);
//        menuBusiness = new MenuBusinessImpl(menuService);
//    }
//
//    @Test
//    void test_getAllMenu_return_dataFound() throws JsonProcessingException {
//        when(menuService.getAllMenu()).thenReturn(responseMenuDTOList());
//
//        List<MenuDTO> result = menuBusiness.getAllMenu();
//
//        assertNotNull(result);
//        assertEquals(2, result.size());
//        verify(menuService, times(1)).getAllMenu();
//    }
//
//    @Test
//    void test_getAllMenu_return_dataNotFound() throws JsonProcessingException {
//        when(menuService.getAllMenu()).thenReturn(List.of());
//
//        List<MenuDTO> result = menuBusiness.getAllMenu();
//
//        Assertions.assertEquals(0, result.size());
//        verify(menuService, times(1)).getAllMenu();
//    }
//
//    List<MenuDTO> responseMenuDTOList() {
//        return List.of(new MenuDTO(1L, "DASHBOARD", "Dashboard", "/dashboard", "PAGE", "1", null, true, null)
//                , new MenuDTO(2L, "SETTINGS", "Settings", "/settings", "PAGE", "2", null, true, null));
//    }
//
//    List<Menu> responseMenuList() {
//        return List.of(
//                new Menu(1L, "DASHBOARD", "Dashboard", "/dashboard", "PAGE", "1", null, true, null),
//                new Menu(2L, "SETTINGS", "Settings", "/settings", "PAGE", "2", null, true, null)
//        );
//    }
//}