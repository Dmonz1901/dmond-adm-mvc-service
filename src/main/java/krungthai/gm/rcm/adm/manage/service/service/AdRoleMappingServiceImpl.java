package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcAdRoleMappingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdRoleMappingServiceImpl implements AdRoleMappingService {

    private final JdbcAdRoleMappingRepository jdbcAdRoleMappingRepository;

    @Override
    public Long findRoleIdByAdRoleName(String adRoleName) {
        return jdbcAdRoleMappingRepository.findRoleIdByAdRoleName(adRoleName);
    }

}
