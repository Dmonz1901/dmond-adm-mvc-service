package krungthai.gm.rcm.adm.manage.service.mapper;

import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateRoleVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateRoleVM;
import krungthai.gm.rcm.adm.manage.service.dto.MenuDTO;
import krungthai.gm.rcm.adm.manage.service.dto.PermissionDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RoleDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RolePermissionDTO;
import krungthai.gm.rcm.adm.manage.service.model.Permission;
import krungthai.gm.rcm.adm.manage.service.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {

	// ******************************** Role ********************************

    Role createRoleVMToRole(CreateRoleVM createRoleVM);

    Role updateRoleVMToRole(UpdateRoleVM updateRoleVM);


    RoleDTO roleToRoleDTO(Role role);
	List<RoleDTO> roleToRoleDTO(List<Role> role);

	// ******************************** Role Permission ********************************

	@Mapping(source = "menu.menuId", target = "menuId")
	@Mapping(source = "menu.menuCode", target = "menuCode")
	@Mapping(source = "menu.menuName", target = "menuName")
	@Mapping(source = "menu.menuPath", target = "menuPath")
	@Mapping(source = "menu.menuType", target = "menuType")
	@Mapping(source = "menu.sortIndex", target = "sortIndex")
	@Mapping(source = "menu.refMenuId", target = "refMenuId")
	PermissionDTO rolePermissionToRolePermissionRefDTO(Permission permission);
	List<PermissionDTO> rolePermissionToRolePermissionRefDTO(List<Permission> permission);

	RolePermissionDTO menuDTOToRolePermissionDTO(MenuDTO menuDTO);
	List<RolePermissionDTO> menuDTOToRolePermissionDTO(List<MenuDTO> menuDTO);

}
