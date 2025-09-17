package krungthai.gm.rcm.adm.manage.service.redis.service;

import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;

public interface MessageRedisService {

    String getMessageDescByCode(String messageCode) throws ErrorException;

}
