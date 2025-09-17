package krungthai.gm.rcm.adm.manage.service.config;

import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;

@Configuration
@RequiredArgsConstructor
public class LdapConfig {

    private final GMRConfigProperties gmGMRConfigProperties;

    private final JasyptService jasyptService;

    @Bean
    public LdapContextSource contextSourceADKtb() throws ErrorException {
        LdapContextSource contextSource = new LdapContextSource();
        contextSource.setUrls(gmGMRConfigProperties.getAdKtb().getUrls());
        contextSource.setBase(gmGMRConfigProperties.getAdKtb().getBase());
        contextSource.setUserDn(jasyptService.decrypt(gmGMRConfigProperties.getAdKtb().getUsername()));
        contextSource.setPassword(jasyptService.decrypt(gmGMRConfigProperties.getAdKtb().getPassword()));
        return contextSource;
    }

    @Bean("ldapTemplateAD")
    public LdapTemplate ldapTemplateAD() throws ErrorException {
        LdapTemplate ldapTemplate = new LdapTemplate(contextSourceADKtb());
        ldapTemplate.setIgnorePartialResultException(true);
        return ldapTemplate;
    }


}
