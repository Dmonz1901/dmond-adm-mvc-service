package krungthai.gm.rcm.adm.manage.service.config;

import lombok.RequiredArgsConstructor;
import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class JasyptConfig {

    private final JasyptProperties jasyptProperties;

    @Bean
    public StringEncryptor stringEncryptor() {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(jasyptProperties.getPassword()); // Your secret key here
        encryptor.setAlgorithm(jasyptProperties.getAlgorithm()); // Algorithm
        return encryptor;
    }

}