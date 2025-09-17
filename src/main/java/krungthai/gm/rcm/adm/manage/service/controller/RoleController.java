package krungthai.gm.rcm.adm.manage.service.controller;

import krungthai.gm.rcm.adm.manage.service.business.PermissionBusiness;
import krungthai.gm.rcm.adm.manage.service.common.enumsOrderby.RoleSearchRoleEnums;
import krungthai.gm.rcm.adm.manage.service.controller.vm.CreateRolePermissionVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.RoleParamVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchRoleVM;
import krungthai.gm.rcm.adm.manage.service.controller.vm.UpdateRolePermissionVM;
import krungthai.gm.rcm.adm.manage.service.dto.ResponseDTO;
import krungthai.gm.rcm.adm.manage.service.dto.RolePermissionDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.exception.Error;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import krungthai.gm.rcm.adm.manage.service.utils.ObjectMapperUtils;
import krungthai.gm.rcm.adm.manage.service.utils.ValidatorUtils;
import krungthai.gm.rcm.adm.manage.service.validation.RequestValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC8004;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/role")
public class RoleController {

    private final PermissionBusiness permissionBusiness;

    private final RequestValidator requestValidator;

    // ******************************** Role ********************************
    @PostMapping(value = "/search")
    public ResponseDTO<SearchDTO> searchRole(@RequestBody SearchRoleVM searchRoleVM) throws ErrorException {
        log.debug("********* Start search role permission *********");
        log.info("Search role permission request body {}", ObjectMapperUtils.writeValueAsString(searchRoleVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(searchRoleVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }
        ValidatorUtils.validateSortFields(searchRoleVM.pageable().sort(),  RoleSearchRoleEnums.class);

        SearchDTO searchDTO = permissionBusiness.searchRole(searchRoleVM);
        log.info("Response search role permission {}", ObjectMapperUtils.writeValueAsString(searchDTO));
        return new ResponseDTO<>(searchDTO);
    }

    @PostMapping(value = "/permission/id")
    public ResponseDTO<RolePermissionDTO> getRole(@RequestBody RoleParamVM roleParamVM) throws ErrorException {
        log.debug("********* Start get role permission *********");
        log.info("Get role permission with role id {}", roleParamVM.roleId());

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(roleParamVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        RolePermissionDTO rolePermissionByRoleId = permissionBusiness.findRolePermissionByRoleId(roleParamVM.roleId());
        log.info("Response role permission {}", ObjectMapperUtils.writeValueAsString(rolePermissionByRoleId));
        return new ResponseDTO<>(rolePermissionByRoleId);
    }

    @PostMapping(value = "/permission/create")
    public ResponseDTO<RolePermissionDTO> createRole(@RequestBody CreateRolePermissionVM createRolePermissionVM) throws ErrorException {
        log.debug("********* Start create role permission *********");
        log.info("Create role permission request body {}", ObjectMapperUtils.writeValueAsString(createRolePermissionVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(createRolePermissionVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        RolePermissionDTO rolePermissionDTO = permissionBusiness.createRolePermission(createRolePermissionVM);
        log.info("Response create role permission {}", ObjectMapperUtils.writeValueAsString(rolePermissionDTO));
        return new ResponseDTO<>(rolePermissionDTO);
    }

    @PostMapping("/permission/update")
    public ResponseDTO<RolePermissionDTO> updateRole(@RequestBody UpdateRolePermissionVM updateRolePermissionVM) throws ErrorException {
        log.debug("********* Start update role permission *********");
        log.info("Update role permission request body {}", ObjectMapperUtils.writeValueAsString(updateRolePermissionVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(updateRolePermissionVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        RolePermissionDTO rolePermissionDTO = permissionBusiness.updateRolePermission(updateRolePermissionVM);
        log.info("Response update role permission {}", ObjectMapperUtils.writeValueAsString(rolePermissionDTO));
        return new ResponseDTO<>(rolePermissionDTO);
    }

    @PostMapping("/delete")
    public ResponseDTO<String> deleteRole(@RequestBody RoleParamVM roleRequestVM) throws ErrorException {
        log.debug("********* Start delete role permission *********");
        log.info("Delete role permission with role id {}", roleRequestVM.roleId());

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(roleRequestVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        permissionBusiness.removeRole(roleRequestVM.roleId());
        return new ResponseDTO<>("Delete role permission success");
    }


}
