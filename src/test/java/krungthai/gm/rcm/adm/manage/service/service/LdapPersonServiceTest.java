//package krungthai.gm.rcm.adm.manage.service.service;
//
//import krungthai.gm.rcm.adm.manage.service.dto.LdapPersonDTO;
//import krungthai.gm.rcm.adm.manage.service.repository.LdapADPersonRepository;
//import krungthai.gm.rcm.common.service.dto.PageableDTO;
//import krungthai.gm.rcm.common.service.dto.SearchDTO;
//import krungthai.gm.rcm.common.service.dto.SortDTO;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.mockito.junit.jupiter.MockitoSettings;
//
//import java.util.List;
//
//import static krungthai.gm.rcm.common.service.constants.enums.OrderDirection.ASC;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//@MockitoSettings
//class LdapPersonServiceTest {
//
//    @Mock
//    private LdapADPersonRepository ldapADPersonRepository;
//
//    @InjectMocks
//    private LdapPersonServiceImpl ldapPersonService;
//
//    private final String username = "Admin123";
//    private final String password = "secretPassword";
//
//
//    @Test
//    void test_findADByUsername_given_username_return_dataFound() {
//        when(ldapADPersonRepository.findOne(any())).thenReturn(responseLdapPersonDTO());
//        LdapPersonDTO ldapPersonDTO = ldapPersonService.findADByUsername(username);
//
//        Assertions.assertEquals(username, ldapPersonDTO.getUsername());
//        Assertions.assertEquals(password, ldapPersonDTO.getPassword());
//        verify(ldapADPersonRepository, times(1)).findOne(any());
//    }
//
//    @Test
//    void test_findADByUsername_given_username_return_dataNotFound() {
//        when(ldapADPersonRepository.findOne(any())).thenReturn(null);
//        LdapPersonDTO ldapPersonDTO = ldapPersonService.findADByUsername(username);
//
//        Assertions.assertNull(ldapPersonDTO);
//        verify(ldapADPersonRepository, times(1)).findOne(any());
//    }
//
//    @Test
//    void test_findADByUsername_given_null_return_dataNotFound() {
//        doReturn(null).when(ldapADPersonRepository).findOne(null);
//        LdapPersonDTO ldapPersonDTO = ldapPersonService.findADByUsername(null);
//
//        Assertions.assertNull(ldapPersonDTO);
//        verify(ldapADPersonRepository, times(1)).findOne(any());
//    }
//
//
//    @Test
//    void test_findAdListByUsername_given_any_return_dataFound() {
//        when(ldapADPersonRepository.findADByUsername(any())).thenReturn(responseSearchDTO());
//        SearchDTO searchDTO = ldapPersonService.findAdListByUsername(any());
//
//        Assertions.assertNotNull(searchDTO.list());
//        Assertions.assertEquals(1, searchDTO.totalRecords());
//        Assertions.assertEquals(20, searchDTO.pageable().rowPerPage());
//        Assertions.assertEquals(1, searchDTO.pageable().currentPage());
//        verify(ldapADPersonRepository, times(1)).findADByUsername(any());
//    }
//
//    @Test
//    void test_findAdListByUsername_given_any_return_dataNotFound() {
//        when(ldapADPersonRepository.findADByUsername(any())).thenReturn(responseSearchDTONotFound());
//        SearchDTO searchDTO = ldapPersonService.findAdListByUsername(any());
//
//        Assertions.assertNull(searchDTO.list());
//        Assertions.assertEquals(0, searchDTO.totalRecords());
//        Assertions.assertEquals(20, searchDTO.pageable().rowPerPage());
//        Assertions.assertEquals(1, searchDTO.pageable().currentPage());
//        verify(ldapADPersonRepository, times(1)).findADByUsername(any());
//    }
//
//    LdapPersonDTO responseLdapPersonDTO() {
//        return LdapPersonDTO.builder()
//                .username(username)
//                .password(password)
//                .titleNameEn("Mr.")
//                .firstNameEn("John")
//                .lastNameEn("Doe")
//                .titleNameTh("นาย")
//                .firstNameTh("จอห์น")
//                .lastNameTh("โด")
//                .birthDate("1980-01-01")
//                .position("Software Engineer")
//                .email("john.doe@example.com")
//                .updateDate("2025-01-16")
//                .departmentCode("DEV")
//                .build();
//    }
//
//    PageableDTO responsePageableDTO() {
//        return new PageableDTO(
//                20,
//                1,
//                List.of(new SortDTO("titleNameEn", ASC.getValue()))
//        );
//    }
//
//    SearchDTO responseSearchDTO() {
//        return new SearchDTO(
//                List.of(responseLdapPersonDTO()),
//                1,
//                responsePageableDTO()
//        );
//    }
//
//    SearchDTO responseSearchDTONotFound() {
//        return new SearchDTO(
//                null,
//                0,
//                responsePageableDTO()
//        );
//    }
//
//
//}