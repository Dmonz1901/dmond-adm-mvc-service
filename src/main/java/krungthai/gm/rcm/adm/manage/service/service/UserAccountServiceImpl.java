package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.UserAccountDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import krungthai.gm.rcm.adm.manage.service.mapper.UserAccountMapper;
import krungthai.gm.rcm.adm.manage.service.repository.UserAccountRepository;
import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcUserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.USER_ID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepository userAccountRepository;

    private final JdbcUserAccountRepository jdbcUserAccountRepository;

    private final UserAccountMapper userAccountMapper;

    @Override
    public boolean existsById(Long userId) {
        return userAccountRepository.existsById(userId);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userAccountRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByUsernameAndUserIdNot(String username, Long userId) {
        return userAccountRepository.existsByUsernameAndUserIdNot(username, userId);
    }

    @Override
    public UserAccountDTO findUserAccountByUserId(Long userId) throws ErrorException {
        return userAccountMapper.userAccountToUserAccountDto(userAccountRepository.findById(userId)
                .orElseThrow(() -> // User id {} is not found
                        new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                                , USER_ID + " " + userId)
                                , ErrorCode.EC8003)));
    }

    @Override
    public UserAccountDTO findUserAccountByUsername(String username) {
        return jdbcUserAccountRepository.findByUsername(username);
    }

    @Override
    public List<UserAccountDTO> listAllUserAccount() {
        return userAccountMapper.userAccountToUserAccountDto(userAccountRepository.findAll());
    }

    @Override
    public SearchDTO searchUserAccount(SearchUserAccountVM searchUserAccountVM) {
        return jdbcUserAccountRepository.searchUserAccount(searchUserAccountVM);
    }

    @Override
    public UserAccountDTO save(UserAccountDTO userAccountDTO) {
        return jdbcUserAccountRepository.saveUserAccount(userAccountDTO);
    }

    @Async
    @Override
    public void saveAsync(UserAccountDTO userAccountDTO) {
        jdbcUserAccountRepository.saveUserAccount(userAccountDTO);
    }

    @Override
    public void deleteById(Long userId) {
        userAccountRepository.deleteById(userId);
    }

}
