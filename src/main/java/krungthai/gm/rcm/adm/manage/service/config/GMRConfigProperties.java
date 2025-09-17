package krungthai.gm.rcm.adm.manage.service.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.autoconfigure.ldap.LdapProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "app")
public class GMRConfigProperties {

	private LdapProperties adKtb;
	
}
