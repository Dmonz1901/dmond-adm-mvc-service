//package krungthai.gm.rcm.adm.manage.service.controller;
//
//import krungthai.gm.rcm.adm.manage.service.business.PermissionBusiness;
//import krungthai.gm.rcm.common.service.validation.RequestValidator;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//
//@SpringBootTest
//class RoleControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private PermissionBusiness permissionBusiness;
//
//    @MockBean
//    private RequestValidator requestValidator;
//
//    @Test
//    void searchRole() throws Exception {
//        mockMvc
//                .perform(
//                        MockMvcRequestBuilders.get("/api")
//                ).andDo(print())
//                .andExpect(status().isMethodNotAllowed());
//    }
//
//    @Test
//    void getRole() {
//    }
//
//    @Test
//    void createRole() {
//    }
//
//    @Test
//    void updateRole() {
//    }
//
//    @Test
//    void deleteRole() {
//    }
//}