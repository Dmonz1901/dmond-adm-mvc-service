package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.model.Role;
import krungthai.gm.rcm.adm.manage.service.repository.RoleRepository;
import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final JdbcRoleRepository jdbcRoleRepository;

    private final RoleRepository roleRepository;


    @Override
    public boolean existsById(Long roleId) {
        return roleRepository.existsById(roleId);
    }

    @Override
    public boolean existsByRoleIdAndActive(Long roleId, boolean active) {
        return roleRepository.existsByRoleIdAndActive(roleId, active);
    }

    @Override
    public boolean existsByRoleCode(String roleCode) {
        return roleRepository.existsByRoleCode(roleCode);
    }

    @Override
    public boolean existsByRoleIdNotAndRoleCode(Long roleId, String roleCode) {
        return roleRepository.existsByRoleIdNotAndRoleCode(roleId, roleCode);
    }

    @Override
    public Optional<Role> findById(Long roleId) {
        return roleRepository.findById(roleId);
    }

    @Override
    public List<RoleDTO> getAllRole() {
        return jdbcRoleRepository.findAll();
    }

    @Override
    public SearchDTO searchRole(SearchRoleVM searchRoleVM) {
        return jdbcRoleRepository.searchRole(searchRoleVM);
    }

    @Override
    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public void deleteRoleById(Long roleId) {
        roleRepository.deleteById(roleId);
    }

}
