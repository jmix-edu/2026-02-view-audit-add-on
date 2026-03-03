package com.company.viewaudit.view.viewauditrecord;

import com.company.viewaudit.entity.ViewAuditRecord;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;

@Route(value = "view-audit-records/:id", layout = DefaultMainViewParent.class)
@ViewController(id = "va_ViewAuditRecord.detail")
@ViewDescriptor(path = "view-audit-record-detail-view.xml")
@EditedEntityContainer("viewAuditRecordDc")
public class ViewAuditRecordDetailView extends StandardDetailView<ViewAuditRecord> {
}