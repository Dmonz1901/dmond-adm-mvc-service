//package krungthai.gm.rcm.adm.manage.service.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import krungthai.gm.rcm.adm.manage.service.business.MenuBusinessImpl;
//import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
//import krungthai.gm.rcm.adm.manage.service.repository.MenuRepository;
//import krungthai.gm.rcm.adm.manage.service.repository.PermissionRepository;
//import krungthai.gm.rcm.adm.manage.service.repository.RoleRepository;
//import krungthai.gm.rcm.adm.manage.service.repository.UserAccountRepository;
//import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcMenuRepositoryImpl;
//import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcPermissionRepositoryImpl;
//import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcRoleRepositoryImpl;
//import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcUserAccountRepositoryImpl;
//import krungthai.gm.rcm.adm.manage.service.service.MenuServiceImpl;
//import krungthai.gm.rcm.adm.manage.service.service.PermissionServiceImpl;
//import krungthai.gm.rcm.adm.manage.service.service.RoleServiceImpl;
//import krungthai.gm.rcm.adm.manage.service.service.UserAccountServiceImpl;
//import krungthai.gm.rcm.common.service.constants.enums.Action;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//
//import java.util.List;
//import java.util.Set;
//
//import static krungthai.gm.rcm.common.service.constants.GMRConstants.SUCCESS;
//import static org.hamcrest.Matchers.is;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
////@SpringBootTest
//@WebMvcTest(MenuController.class)
//class MenuControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private MenuBusinessImpl menuBusiness;
//
//    @MockBean
//    private JdbcRoleRepositoryImpl jdbcRoleRepository;
//
//    @MockBean
//    private RoleServiceImpl roleService;
//
//    @MockBean
//    private RoleRepository roleRepository;
//
//    @MockBean
//    private PermissionServiceImpl permissionService;
//
//    @MockBean
//    private PermissionRepository permissionRepository;
//
//    @MockBean
//    private MenuServiceImpl menuService;
//
//    @MockBean
//    private MenuRepository menuRepository;
//
//    @MockBean
//    private UserAccountServiceImpl userAccountService;
//
//    @MockBean
//    private UserAccountRepository userAccountRepository;
//
//    @MockBean
//    private JdbcMenuRepositoryImpl jdbcMenuRepository;
//
//    @MockBean
//    private JdbcPermissionRepositoryImpl jdbcPermissionRepository;
//
//    @MockBean
//    private JdbcUserAccountRepositoryImpl jdbcUserAccountRepository;
//
//    @Test
//    void given_getMethod_when_getAllMenu_return_httpStatusIsMethodNotFound() throws Exception {
//        mockMvc
//                .perform(
//                        post("/api/menu/list123")
//                                .content(objectMapper.writeValueAsString(menuDTOList()))
//                                .contentType(MediaType.APPLICATION_JSON_VALUE)
//                ).andDo(print())
//                .andExpect(status().isNotFound());
//    }
//
//    @Test
//    void given_getMethod_when_getAllMenu_return_httpStatusIsMethodNotAllowed() throws Exception {
//        mockMvc
//                .perform(
//                        get("/api/menu/list")
//                                .content(objectMapper.writeValueAsString(menuDTOList()))
//                                .contentType(MediaType.APPLICATION_JSON_VALUE)
//                ).andDo(print())
//                .andExpect(status().isMethodNotAllowed());
//    }
//
//    @Test
//    void given_getMethod_when_getAllMenu_return_success() throws Exception {
//            mockMvc
//                    .perform(
//                            MockMvcRequestBuilders.post("/api/menu/list")
//                                    .content(objectMapper.writeValueAsString(menuDTOList()))
//                                    .contentType(MediaType.APPLICATION_JSON)
//                    ).andDo(print())
//                    .andExpect(status().isOk())
//                    .andExpect(jsonPath("$.status", is(SUCCESS)))
//                    .andExpect(jsonPath("$.responseCode", is(String.valueOf(HttpStatus.OK.value()))));
//    }
//
//
//
//
//
//    List<MenuDTO> menuDTOList() {
//        return List.of(
//                new MenuDTO(1L, "DASHBOARD", "Dashboard", "/dashboard", "PAGE",
//                        "1", null, true, Set.of(Action.CREATE, Action.VIEW, Action.DELETE, Action.EDIT)),
//                new MenuDTO(2L, "SETTINGS", "Settings", "/settings", "PAGE",
//                        "2", null, true, Set.of(Action.VIEW)));
//    }
//
//}
//
//
//
//
//
//
//
//
//
