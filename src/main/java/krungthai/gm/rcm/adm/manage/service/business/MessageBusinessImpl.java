package krungthai.gm.rcm.adm.manage.service.business;

import krungthai.gm.rcm.adm.manage.service.redis.service.MessageRedisService;
import krungthai.gm.rcm.adm.manage.service.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageBusinessImpl implements MessageBusiness {

    private final MessageRedisService messageRedisService;

    private final MessageService messageService;

    @Override
    public String getMessageDescByCode(String messageCode) {
        String messageDesc = null;
        try {
            messageDesc = messageRedisService.getMessageDescByCode(messageCode);
        } catch (Exception e) {
            log.warn("Redis error while getting message code {}: {}", messageCode, e.getMessage());
            messageDesc = messageService.findMessageByCode(messageCode);
        }
        if (messageDesc == null) {
            messageDesc = "Message code " + messageCode + " not found.";
            log.warn(messageDesc);
        }
        return messageDesc;
    }
}
