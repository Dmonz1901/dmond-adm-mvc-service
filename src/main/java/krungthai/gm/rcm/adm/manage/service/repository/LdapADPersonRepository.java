package krungthai.gm.rcm.adm.manage.service.repository;

import krungthai.gm.rcm.adm.manage.service.common.enums.OrderDirection;
import krungthai.gm.rcm.adm.manage.service.controller.vm.SearchUserAccountVM;
import krungthai.gm.rcm.adm.manage.service.dto.LdapPersonDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SearchDTO;
import krungthai.gm.rcm.adm.manage.service.dto.SortDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.AbstractContextMapper;
import org.springframework.ldap.filter.EqualsFilter;
import org.springframework.ldap.query.LdapQuery;
import org.springframework.ldap.support.LdapUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static org.springframework.ldap.query.LdapQueryBuilder.query;

@Slf4j
@Service
public class LdapADPersonRepository {

    private final LdapTemplate ldapTemplate;

    public static final String OBJECT_CLASS = "objectclass";
    public static final String PERSON = "person";

    @Value("${app.adm.iam.system}")
    private String system;

    @Autowired
    public LdapADPersonRepository(@Qualifier("ldapTemplateAD") LdapTemplate ldapTemplate) {
        this.ldapTemplate = ldapTemplate;
    }

    public List<LdapPersonDTO> findAll() {
        EqualsFilter filter = new EqualsFilter(OBJECT_CLASS, PERSON);
        return ldapTemplate.search(LdapUtils.emptyLdapName(), filter.encode(), new PersonContextMapper());
    }

    public List<LdapPersonDTO> findAllInBranch() {
        LdapQuery q = query()
                .base("ou=Branch")
                .where(OBJECT_CLASS).is(PERSON);
        return ldapTemplate.search(q, new PersonContextMapper());
    }

    public SearchDTO findADByUsername(SearchUserAccountVM searchVM) {
        // Extract pagination and sorting information
        int page = Optional.of(searchVM.pageable().currentPage()).orElse(0);
        int size = Optional.of(searchVM.pageable().rowPerPage()).orElse(10);
        List<SortDTO> sortList = searchVM.pageable().sort();

        String username = searchVM.condition().username();

        log.info("Query username like {}", username);

        // Create LDAP query
        LdapQuery q = query()
                .where("objectclass").is(PERSON)
                .and("cn").like("*" + username + "*");

        // Execute LDAP search
        List<LdapPersonDTO> results = ldapTemplate.search(q, new PersonContextMapper());
        log.debug("End query");

        // Sort results
        if (sortList != null && !sortList.isEmpty()) {
            results.sort(getComparatorSort(sortList));
        }

        // Implement manual pagination
        int total = results.size();
        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, total);

        List<LdapPersonDTO> paginatedContent;
        if (fromIndex >= total) {
            paginatedContent = results;
        } else {
            paginatedContent = results.subList(fromIndex, toIndex);
        }

        return new SearchDTO(paginatedContent, total, searchVM.pageable());
    }

    public LdapPersonDTO findOne(String name) {
        LdapPersonDTO person = null;
        LdapQuery q = query()
                .where(OBJECT_CLASS).is(PERSON)
                .and("cn").is(name);
        List<LdapPersonDTO> persons;
        persons = ldapTemplate.search(q, new PersonContextMapper());
        if (!persons.isEmpty()) {
            person = persons.getFirst();
        }
        return person;
    }

    private Comparator<LdapPersonDTO> getComparatorSort(List<SortDTO> sortList) {
        Comparator<LdapPersonDTO> comparator = null;

        for (SortDTO sort : sortList) {
            Comparator<LdapPersonDTO> currentComparator = switch (sort.orderBy()) {
                case "username" -> Comparator.comparing(LdapPersonDTO::getUsername);
                case "email" -> Comparator.comparing(LdapPersonDTO::getEmail);
                // Add more fields as necessary
                default -> throw new IllegalArgumentException("Invalid sort field: " + sort.orderBy());
            };

            if (OrderDirection.DESC.getValue().equals(sort.orderDirection())) {
                currentComparator = currentComparator.reversed();
            }

            comparator = (comparator == null) ? currentComparator : comparator.thenComparing(currentComparator);
        }

        return comparator;
    }

    private class PersonContextMapper extends AbstractContextMapper<LdapPersonDTO> {
        private String getTopRole(String[] memberOfArray) {
            if (memberOfArray == null) {
                return null;
            }

            for (String dn : memberOfArray) {
                for (String part : dn.split(",")) {
                    if (part.trim().startsWith("CN=")) {
                        String cn = part.trim().substring(3);
                        if (cn.startsWith(system)) {
                            return cn;
                        }
                    }
                }
            }

            return null;
        }

        public LdapPersonDTO doMapFromContext(DirContextOperations context) {

            LdapPersonDTO person = new LdapPersonDTO();
            person.setLastNameEn(context.getStringAttribute("sn"));
            person.setUsername(context.getStringAttribute("cn"));
            if (context.getObjectAttribute("userpassword") != null)
                person.setPassword(new String((byte[]) context.getObjectAttribute("userpassword"), StandardCharsets.UTF_8));
            person.setTitleNameEn(context.getStringAttribute("initials"));
            person.setFirstNameEn(context.getStringAttribute("givenName"));
            person.setTitleNameTh(context.getStringAttribute("ThaiPersonalTitle"));
            person.setFirstNameTh(context.getStringAttribute("ThaiFirstname"));
            person.setLastNameTh(context.getStringAttribute("ThaiLastname"));
            person.setPosition(context.getStringAttribute("Rank"));
            person.setEmail(context.getStringAttribute("mail"));
            person.setDepartmentCode(context.getStringAttribute("kcsBranchCode"));
            String[] memberOfArray = context.getStringAttributes("memberOf");
            person.setRole(getTopRole(memberOfArray));

            return person;
        }
    }


}
