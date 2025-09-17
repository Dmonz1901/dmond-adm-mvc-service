package krungthai.gm.rcm.adm.manage.service;

import krungthai.gm.rcm.adm.manage.service.config.AdmUsersProperties;
import krungthai.gm.rcm.adm.manage.service.config.GMRConfigProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@EnableConfigurationProperties({GMRConfigProperties.class, AdmUsersProperties.class})
@SpringBootApplication
@ComponentScan(basePackages = "krungthai.gm.rcm")
public class GmRcmAdmManageServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GmRcmAdmManageServiceApplication.class, args);
	}

}
