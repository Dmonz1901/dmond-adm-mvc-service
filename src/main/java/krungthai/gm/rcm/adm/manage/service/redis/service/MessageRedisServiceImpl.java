package krungthai.gm.rcm.adm.manage.service.redis.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageRedisServiceImpl implements MessageRedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.message.prefix}")
    private String prefix;

    @Override
    public String getMessageDescByCode(String messageCode) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        return hashOps.get(prefix, messageCode);
    }

}

