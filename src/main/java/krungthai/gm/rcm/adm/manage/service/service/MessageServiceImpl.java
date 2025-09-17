package krungthai.gm.rcm.adm.manage.service.service;

import krungthai.gm.rcm.adm.manage.service.repository.jdbc.JdbcMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final JdbcMessageRepository jdbcMessageRepository;

    @Override
    public String findMessageByCode(String messageCode) {
        return jdbcMessageRepository.findMessageDescByCode(messageCode);
    }

}
