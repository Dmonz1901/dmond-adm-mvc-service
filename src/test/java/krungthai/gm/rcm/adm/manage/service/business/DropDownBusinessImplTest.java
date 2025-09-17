//package krungthai.gm.rcm.adm.manage.service.business;
//
//import krungthai.gm.rcm.adm.manage.service.mapper.RoleMapper;
//import krungthai.gm.rcm.adm.manage.service.service.RoleService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Spy;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import static org.mockito.Mockito.mock;
//
//@ExtendWith(MockitoExtension.class)
//@MockitoSettings
//class DropDownBusinessImplTest {
//
//    @InjectMocks
//    private DropDownBusinessImpl dropDownBusiness;
//
//    @MockBean
//    private RoleService roleService;
//
//    @Spy
//    private RoleMapper roleMapper;
//
//    @BeforeEach
//    void setup(){
//        roleService = mock(RoleService.class);
//        dropDownBusiness = new DropDownBusinessImpl(roleService, roleMapper);
//    }
//
//    @Test
//    void dropdownRole() {
//    }
//
//}