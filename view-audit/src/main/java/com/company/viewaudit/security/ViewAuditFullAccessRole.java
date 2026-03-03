package com.company.viewaudit.security;

import com.company.viewaudit.entity.ViewAuditRecord;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "ViewAuditFullAccess", code = ViewAuditFullAccessRole.CODE, scope = "UI")
public interface ViewAuditFullAccessRole {
    String CODE = "view-audit-full-access";

    @MenuPolicy(menuIds = "va_ViewAuditRecord.list")
    @ViewPolicy(viewIds = {"va_ViewAuditRecord.detail", "va_ViewAuditRecord.list"})
    void screens();

    @EntityAttributePolicy(entityClass = ViewAuditRecord.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = ViewAuditRecord.class, actions = EntityPolicyAction.ALL)
    void viewAuditRecord();
}