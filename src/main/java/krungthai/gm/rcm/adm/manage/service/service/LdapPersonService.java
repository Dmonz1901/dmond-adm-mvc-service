package krungthai.gm.rcm.adm.manage.service.service;


import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.LdapPersonDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;

public interface LdapPersonService {

    LdapPersonDTO findADByUsername(String username);

    SearchDTO findAdListByUsername(SearchUserAccountVM searchUserAccountVM);

}
