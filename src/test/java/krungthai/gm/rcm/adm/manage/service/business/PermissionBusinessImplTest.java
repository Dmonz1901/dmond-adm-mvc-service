//package krungthai.gm.rcm.adm.manage.service.business;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import krungthai.gm.rcm.adm.manage.service.controller.vm.CreatePermissionVM;
//import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateRolePermissionVM;
//import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateRoleVM;
//import krungthai.gm.rcm.adm.manage.service.dto.PermissionDTO;
//import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
//import krungthai.gm.rcm.adm.manage.service.dto.RolePermissionDTO;
//import krungthai.gm.rcm.adm.manage.service.mapper.RoleMapper;
//import krungthai.gm.rcm.adm.manage.service.model.Menu;
//import krungthai.gm.rcm.adm.manage.service.model.Permission;
//import krungthai.gm.rcm.adm.manage.service.model.Role;
//import krungthai.gm.rcm.adm.manage.service.service.MenuServiceImpl;
//import krungthai.gm.rcm.adm.manage.service.service.PermissionServiceImpl;
//import krungthai.gm.rcm.adm.manage.service.service.RoleServiceImpl;
//import krungthai.gm.rcm.common.service.constants.enums.Action;
//import krungthai.gm.rcm.common.service.exception.ErrorCode;
//import krungthai.gm.rcm.common.service.exception.ErrorException;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mapstruct.factory.Mappers;
//import org.mockito.InjectMocks;
//import org.mockito.Spy;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import java.util.Collections;
//import java.util.List;
//import java.util.Set;
//
//import static krungthai.gm.rcm.common.service.constants.enums.Action.*;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@MockitoSettings
//@ExtendWith(MockitoExtension.class)
//class PermissionBusinessImplTest {
//
//    public static final String ADMIN = "ADMIN";
//
//    @InjectMocks
//    private PermissionBusinessImpl permissionBusiness;
//
//    @MockBean
//    private RoleServiceImpl roleService;
//
//    @MockBean
//    private PermissionServiceImpl permissionService;
//
//    @MockBean
//    private MenuServiceImpl menuService;
//
//    @Spy
//    private RoleMapper roleMapper = Mappers.getMapper(RoleMapper.class);
//
//
//    @BeforeEach
//    void setup(){
//        roleService = mock(RoleServiceImpl.class);
//        permissionService = mock(PermissionServiceImpl.class);
//        menuService = mock(MenuServiceImpl.class);
//        permissionBusiness = new PermissionBusinessImpl(permissionService, roleService, menuService, roleMapper);
//    }
//
//    @Test
//    void test_createRolePermission_give_rolePermissionVM_return_success() throws ErrorException, JsonProcessingException {
//        when(roleService.existsByRoleCode(any())).thenReturn(false);
//        when(roleMapper.createRoleVMToRole(any())).thenReturn(role());
//        when(roleService.saveRole(any())).thenReturn(role());
//
//        when(menuService.existsByMenuIdAndActive(any(), anyBoolean())).thenReturn(true);
//        when(permissionService.existsByMenuMenuIdAndRoleRoleId(any(), any())).thenReturn(false);
//        when(permissionService.saveAllPermission(any())).thenReturn(permissionList());
//
//        when(roleMapper.roleToRoleDTO(any(Role.class))).thenReturn(roleDTO());
//        when(roleMapper.rolePermissionToRolePermissionRefDTO(anyList())).thenReturn(permissionDTO());
//
//        RolePermissionDTO rolePermission = permissionBusiness.createRolePermission(createRolePermissionVM());
//        Assertions.assertEquals(ADMIN, rolePermission.role().roleCode());
//        Assertions.assertEquals(1, rolePermission.permission().size());
//
//        verify(roleService, times(1)).existsByRoleCode(any());
//        verify(roleMapper, times(1)).createRoleVMToRole(any());
//        verify(roleService, times(1)).saveRole(any());
//
//        verify(menuService, times(2)).existsByMenuIdAndActive(any(), anyBoolean());
//        verify(permissionService, times(2)).existsByMenuMenuIdAndRoleRoleId(any(), any());
//        verify(permissionService, times(1)).saveAllPermission(any());
//
//        verify(roleMapper, times(1)).roleToRoleDTO(any(Role.class));
//        verify(roleMapper, times(1)).rolePermissionToRolePermissionRefDTO(anyList());
//    }
//
//    @Test
//    void test_createRolePermission_give_rolePermissionVM_return_error_existsByRoleCode() {
//        when(roleService.existsByRoleCode(any())).thenReturn(true);
//
//        ErrorException exception = assertThrows(ErrorException.class, () -> {
//            permissionBusiness.createRolePermission(createRolePermissionVM());
//        });
//
//        Assertions.assertEquals(ErrorCode.DUPLICATE_KEY.getDesc(), exception.getTopic());
//        Assertions.assertEquals(ErrorCode.EC0003.getCode(), exception.getError().getErrorCode());
//        verify(roleService, times(1)).existsByRoleCode(any());
//    }
//
//
//    @Test
//    void test_createRolePermission_give_rolePermissionVM_return_error_existsByMenuIdAndActive() {
//        when(roleService.existsByRoleCode(any())).thenReturn(false);
//        when(roleMapper.createRoleVMToRole(any())).thenReturn(role());
//        when(roleService.saveRole(any())).thenReturn(role());
//        when(menuService.existsByMenuIdAndActive(any(),anyBoolean())).thenReturn(false);
//
//        ErrorException exception = assertThrows(ErrorException.class, () -> {
//            permissionBusiness.createRolePermission(createRolePermissionVM());
//        });
//
//        Assertions.assertEquals(ErrorCode.INVALID_REQUEST.getDesc(), exception.getTopic());
//        Assertions.assertEquals(ErrorCode.EC0005.getCode(), exception.getError().getErrorCode());
//        verify(roleService, times(1)).existsByRoleCode(any());
//        verify(roleMapper, times(1)).createRoleVMToRole(any());
//        verify(roleService, times(1)).saveRole(any());
//
//        verify(menuService, times(1)).existsByMenuIdAndActive(any(), anyBoolean());
//    }
//
//
//    @Test
//    void test_createRolePermission_give_rolePermissionVM_return_error_existsByMenuMenuIdAndRoleRoleId() {
//        when(roleService.existsByRoleCode(any())).thenReturn(false);
//        when(roleMapper.createRoleVMToRole(any())).thenReturn(role());
//        when(roleService.saveRole(any())).thenReturn(role());
//
//        when(menuService.existsByMenuIdAndActive(any(), anyBoolean())).thenReturn(true);
//        when(permissionService.existsByMenuMenuIdAndRoleRoleId(any(),any())).thenReturn(true);
//
//        ErrorException exception = assertThrows(ErrorException.class, () -> {
//            permissionBusiness.createRolePermission(createRolePermissionVM());
//        });
//
//        Assertions.assertEquals(ErrorCode.DUPLICATE_KEY.getDesc(), exception.getTopic());
//        Assertions.assertEquals(ErrorCode.EC0004.getCode(), exception.getError().getErrorCode());
//
//        verify(roleService, times(1)).existsByRoleCode(any());
//        verify(roleMapper, times(1)).createRoleVMToRole(any());
//        verify(roleService, times(1)).saveRole(any());
//
//        verify(menuService, times(1)).existsByMenuIdAndActive(any(), anyBoolean());
//        verify(permissionService, times(1)).existsByMenuMenuIdAndRoleRoleId(any(), any());
//    }
//
//
//    List<CreatePermissionVM> createPermissionVM() {
//        return List.of(
//                new CreatePermissionVM(Set.of(CREATE, EDIT, DELETE, VIEW), 1L),
//                new CreatePermissionVM(Set.of(VIEW), 2L)
//        );
//    }
//
//    CreateRoleVM createRoleVM() {
//        return new CreateRoleVM(ADMIN, ADMIN, true);
//    }
//
//    Role role() {
//        return Role.builder().roleId(1L).roleCode(ADMIN)
//                .roleCode(ADMIN)
//                .active(true).build();
//    }
//
//    CreateRolePermissionVM createRolePermissionVM() {
//        return new CreateRolePermissionVM(createPermissionVM(), createRoleVM());
//    }
//
//    RoleDTO roleDTO() {
//        return new RoleDTO(1L, ADMIN, ADMIN, true);
//    }
//
//    List<PermissionDTO> permissionDTO() {
//        return Collections.singletonList(new PermissionDTO(
//                1L,
//                101L,
//                "MENU_ADMIN",
//                "Admin Menu",
//                "/admin",
//                "MAIN",
//                "1",
//                null,
//                Set.of(CREATE, VIEW, EDIT, DELETE)
//        ));
//    }
//
//    List<Permission> permissionList() {
//        Permission permission = new Permission();
//        permission.setPermissionId(1L);
//        permission.setActionCode(Set.of(Action.CREATE, Action.VIEW, Action.EDIT, Action.DELETE));
//        permission.setMenu(menu());
//        permission.setRole(role());
//        return Collections.singletonList(permission);
//    }
//
//    Menu menu() {
//        Menu menu = new Menu();
//        menu.setMenuId(101L);
//        menu.setMenuCode("MENU_ADMIN");
//        menu.setMenuName("Admin Menu");
//        menu.setMenuPath("/admin");
//        menu.setMenuType("MAIN");
//        menu.setSortIndex("1");
//        menu.setRefMenuId(null);
//        menu.setActive(true);
//        return menu;
//    }
//
//    RolePermissionDTO rolePermissionDTO() {
//        return new RolePermissionDTO(roleDTO(), permissionDTO());
//    }
//}