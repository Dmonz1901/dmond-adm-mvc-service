package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateRolePermissionVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateRolePermissionVM;
import krungthai.gm.rcm.adm.manage.service.dto.RolePermissionDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;


public interface PermissionBusiness {

    RolePermissionDTO createRolePermission(CreateRolePermissionVM createRolePermissionVM) throws ErrorException;

    RolePermissionDTO updateRolePermission(UpdateRolePermissionVM updateRolePermissionVM) throws ErrorException;

    void removeRole(Long roleId) throws ErrorException;

    RolePermissionDTO findRolePermissionByRoleId(Long roleId) throws ErrorException;

    SearchDTO searchRole(SearchRoleVM searchRoleVM);

}
