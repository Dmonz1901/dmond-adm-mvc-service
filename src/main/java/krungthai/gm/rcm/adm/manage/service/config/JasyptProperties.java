package krungthai.gm.rcm.adm.manage.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "jasypt.encryptor")
public class JasyptProperties {
    private String password;
    private String algorithm;
}
