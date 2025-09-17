package krungthai.gm.rcm.adm.manage.service.repository.jdbc;

import org.springframework.stereotype.Repository;

@Repository
public interface JdbcMessageRepository {

    String findMessageDescByCode(String messageCode);

}
