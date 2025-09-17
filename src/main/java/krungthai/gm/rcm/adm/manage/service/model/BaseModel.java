package krungthai.gm.rcm.adm.manage.service.model;

import jakarta.persistence.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;
import java.util.Objects;

import static jakarta.persistence.TemporalType.TIMESTAMP;

@Slf4j
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseModel {

    @CreatedBy
    @Column(name = "created_by", nullable = false, updatable = false)
    private String createdBy;

    @CreatedDate
    @Temporal(TIMESTAMP)
    @Column(name = "created_date", nullable = false, updatable = false)
    private Date createdDate;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;

    @LastModifiedDate
    @Temporal(TIMESTAMP)
    @Column(name = "updated_date")
    private Date updatedDate;

    @PrePersist
    public void prePersist() {
        String username = getUsername();
        if (StringUtils.isNotBlank(username) && StringUtils.isBlank(this.createdBy)) {
            this.createdBy = username;
        }
        if (createdDate == null) {
            this.createdDate = new Date();
        }
    }

    @PreUpdate
    public void preUpdate() {
        String username = getUsername();
        if (StringUtils.isNotBlank(username)) {
            this.updatedBy = username;
        }
        this.updatedDate = new Date();
    }

    private String getUsername() {
        String username = null;
        try {
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
            username = request.getHeader("username");
        } catch (Exception e) {
            log.error("can not get username from a requestContextHolder");
        }
        return username;
    }

}
