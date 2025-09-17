package krungthai.gm.rcm.adm.manage.service.controller;

import jakarta.servlet.http.HttpServletRequest;
import krungthai.gm.rcm.adm.manage.service.business.UserAccountBusiness;
import krungthai.gm.rcm.adm.manage.service.common.enumsOrderby.UserAccountSearchAdByUsernameEnums;
import krungthai.gm.rcm.adm.manage.service.common.enumsOrderby.UserAccountSearchUserAccountEnums;
import krungthai.gm.rcm.adm.manage.service.controller.vm.*;
import krungthai.gm.rcm.adm.manage.service.dto.MeUserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.dto.ResponseDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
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

import java.util.List;
import java.util.Optional;

import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC8004;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserAccountController {

    private final UserAccountBusiness userAccountBusiness;

    private final RequestValidator requestValidator;

    @PostMapping("/me")
    public ResponseDTO<MeUserAccountDTO> user(HttpServletRequest request) throws ErrorException {
        log.debug("********* Start get user me *********");
        String username = request.getHeader("username");
        log.info("Get user me with username {}", username);

        MeUserAccountDTO meUserAccountDTO = userAccountBusiness.getMeUserAccountDTO(username);
        log.info("Response user me {}", ObjectMapperUtils.writeValueAsString(meUserAccountDTO));
        return new ResponseDTO<>(meUserAccountDTO);
    }

    @PostMapping(value = "/search")
    public ResponseDTO<SearchDTO> searchUserAccount(@RequestBody SearchUserAccountVM searchUserAccountVM) throws ErrorException {
        log.debug("********* Start search user account *********");
        log.info("Search user account request body {}", ObjectMapperUtils.writeValueAsString(searchUserAccountVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(searchUserAccountVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }
        ValidatorUtils.validateSortFields(searchUserAccountVM.pageable().sort(), UserAccountSearchUserAccountEnums.class);

        SearchDTO searchDTO = userAccountBusiness.searchUserAccount(searchUserAccountVM);
        log.info("Response search user account {}", ObjectMapperUtils.writeValueAsString(searchDTO));
        return new ResponseDTO<>(searchDTO);
    }

    @PostMapping(value = "/id")
    public ResponseDTO<UserAccountDTO> getUser(@RequestBody UserAccountParamVM userAccountRequestVM) throws ErrorException {
        log.debug("********* Start get user account by user id *********");
        log.debug("Get user account with user id {}", userAccountRequestVM.userId());

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(userAccountRequestVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        UserAccountDTO userAccountDTO = userAccountBusiness.findUserAccountByUserId(userAccountRequestVM.userId());
        log.debug("Response get user account with user id {}", ObjectMapperUtils.writeValueAsString(userAccountDTO));
        return new ResponseDTO<>(userAccountDTO);
    }

    @PostMapping(value = "/name")
    public ResponseDTO<UserAccountDTO> getUserByUsername(@RequestBody UsernameVM usernameVM) throws ErrorException {
        log.debug("********* Start get user account by user name *********");
        log.debug("Get user account with user name {}", usernameVM.getUsername());

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(usernameVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        UserAccountDTO userAccountDTO = userAccountBusiness.findUserAccountByUsername(usernameVM.getUsername());
        log.debug("Response get user account with user name {}", ObjectMapperUtils.writeValueAsString(userAccountDTO));
        return new ResponseDTO<>(userAccountDTO);
    }

    @PostMapping(value = "/search-ad-user")
    public ResponseDTO<SearchDTO> searchAdByUsername(@RequestBody SearchUserAccountVM searchVM) throws ErrorException {
        log.debug("********* Start search user ad *********");
        log.info("Search user ad request body {}", ObjectMapperUtils.writeValueAsString(searchVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(searchVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }
        ValidatorUtils.validateSortFields(searchVM.pageable().sort(), UserAccountSearchAdByUsernameEnums.class);

        SearchDTO searchDTO = userAccountBusiness.searchAdByUsername(searchVM);
        log.info("Response user ad {}", ObjectMapperUtils.writeValueAsString(searchDTO));
        return new ResponseDTO<>(searchDTO);
    }

    @PostMapping(value = "/list")
    public ResponseDTO<List<UserAccountDTO>> getAllUsers() {
        log.debug("********* Start get user account all *********");
        List<UserAccountDTO> userAccountDTOList = userAccountBusiness.listAllUserAccount();
        log.debug("Response user account all {}", ObjectMapperUtils.writeValueAsString(userAccountDTOList));
        return new ResponseDTO<>(userAccountDTOList);
    }

    @PostMapping(value = "/create")
    public ResponseDTO<UserAccountDTO> createUser(@RequestBody CreateUserAccountVM createUserAccountVM) throws ErrorException {
        log.debug("********* Start create user account *********");
        log.info("Create user account request body {}", ObjectMapperUtils.writeValueAsString(createUserAccountVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(createUserAccountVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        UserAccountDTO userAccountDTO = userAccountBusiness.addUser(createUserAccountVM);
        log.info("Response create user account {}", ObjectMapperUtils.writeValueAsString(userAccountDTO));
        return new ResponseDTO<>(userAccountDTO);
    }

    @PostMapping(value = "/update")
    public ResponseDTO<UserAccountDTO> updateUser(@RequestBody UpdateUserAccountVM updateUserAccountVM) throws ErrorException {
        log.debug("********* Start update user account *********");
        log.info("Update user account request body {}", ObjectMapperUtils.writeValueAsString(updateUserAccountVM));

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(updateUserAccountVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        UserAccountDTO userAccountDTO = userAccountBusiness.updateUser(updateUserAccountVM);
        log.info("Response update user account {}", ObjectMapperUtils.writeValueAsString(userAccountDTO));
        return new ResponseDTO<>(userAccountDTO);
    }

    @PostMapping(value = "/delete")
    public ResponseDTO<String> deleteUser(@RequestBody UserAccountParamVM userAccountRequestVM) throws ErrorException {
        log.debug("********* Start delete user account *********");
        log.info("Delete user account with role id {}", userAccountRequestVM.userId());

        //validate request
        Optional<Error> error = requestValidator.validateRequestBody(userAccountRequestVM);
        if (error.isPresent()) {
            throw new ErrorException(error.get(), EC8004);
        }

        userAccountBusiness.removeUser(userAccountRequestVM.userId());
        return new ResponseDTO<>("Delete user success");
    }

}
