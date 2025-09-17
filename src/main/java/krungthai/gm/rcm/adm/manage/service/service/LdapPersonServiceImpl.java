package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.LdapPersonDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.repository.LdapADPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LdapPersonServiceImpl implements LdapPersonService {

    private final LdapADPersonRepository ldapPersonADRepository;

    @Override
    public LdapPersonDTO findADByUsername(String username) {
        return ldapPersonADRepository.findOne(username);
    }

    @Override
    public SearchDTO findAdListByUsername(SearchUserAccountVM searchUserAccountVM) {
        return ldapPersonADRepository.findADByUsername(searchUserAccountVM);
    }

}
