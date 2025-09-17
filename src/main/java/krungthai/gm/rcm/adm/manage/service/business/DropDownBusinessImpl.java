package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.common.enums.DropDown;
import krungthai.gm.rcm.adm.manage.service.dto.ConstantDTO;
import krungthai.gm.rcm.adm.manage.service.dto.DropDownDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.mapper.RoleMapper;
import krungthai.gm.rcm.adm.manage.service.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class DropDownBusinessImpl implements DropDownBusiness {

    private final RoleService roleService;

    private final RoleMapper roleMapper;

    @Override
    public ConstantDTO dropdownRole() {
        Map<String, List<DropDownDTO<?, ?>>> constantsMap = new HashMap<>();
        List<RoleDTO> roleList = roleService.getAllRole();
        List<DropDownDTO<?, ?>> dropdownList = List.copyOf(
                roleList.stream().map(bean -> {
                    // setup
                    DropDownDTO<Long, RoleDTO> dropdown = new DropDownDTO<>();
                    dropdown.setLabel(bean.roleName());
                    dropdown.setValue(bean.roleId());
                    dropdown.setObj(bean);
                    return dropdown;
                }).toList()
        );

        constantsMap.put(DropDown.ROLE.getValue(), dropdownList);
        return new ConstantDTO(constantsMap);
    }

}
