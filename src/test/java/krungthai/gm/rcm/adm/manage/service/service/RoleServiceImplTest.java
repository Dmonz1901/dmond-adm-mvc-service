//package krungthai.gm.rcm.adm.manage.service.service;
//
//import krungthai.gm.rcm.adm.manage.service.mapper.RoleMapper;
//import krungthai.gm.rcm.adm.manage.service.repository.RoleRepository;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mapstruct.Mapper;
//import org.mapstruct.factory.Mappers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Spy;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@MockitoSettings
//@ExtendWith(MockitoExtension.class)
//class RoleServiceImplTest {
//
//    @Mock
//    private RoleRepository roleRepository;
//
//    @Spy
//    private RoleMapper roleMapper = Mappers.getMapper(RoleMapper.class);
//
//    @InjectMocks
//    private RoleServiceImpl roleService;
//
//    @Test
//    void test_existsById_given_id_return_exists() {
//        when(roleRepository.existsById(any())).thenReturn(true);
//        boolean existsById = roleService.existsById(1L);
//
//        Assertions.assertTrue(existsById);
//        verify(roleRepository, times(1)).existsById(any());
//    }
//
//    @Test
//    void test_existsById_given_id_return_notExists() {
//        when(roleRepository.existsById(any())).thenReturn(false);
//        boolean existsById = roleService.existsById(1L);
//
//        Assertions.assertTrue(existsById);
//        verify(roleRepository, times(1)).existsById(any());
//    }
//
//    @Test
//    void test_existsByRoleIdAndActive_given_idAndActiveTrue_return_exists() {
//        when(roleRepository.existsByRoleIdAndActive(any(), any())).thenReturn(true);
//        boolean existsById = roleService.existsByRoleIdAndActive(1L, true);
//
//        Assertions.assertTrue(existsById);
//        verify(roleRepository, times(1)).existsByRoleIdAndActive(any(), any());
//    }
////
////    @Test
////    void existsByRoleCode() {
////    }
////
////    @Test
////    void existsByRoleIdNotAndRoleCode() {
////    }
////
////    @Test
////    void findById() {
////    }
////
////    @Test
////    void getAllRole() {
////    }
////
////    @Test
////    void searchRole() {
////    }
////
////    @Test
////    void saveRole() {
////    }
////
////    @Test
////    void deleteRoleById() {
////    }
//}