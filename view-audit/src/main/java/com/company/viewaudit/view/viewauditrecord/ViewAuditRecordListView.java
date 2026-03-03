package com.company.viewaudit.view.viewauditrecord;

import com.company.viewaudit.entity.ViewAuditRecord;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "view-audit-records", layout = DefaultMainViewParent.class)
@ViewController(id = "va_ViewAuditRecord.list")
@ViewDescriptor(path = "view-audit-record-list-view.xml")
@LookupComponent("viewAuditRecordsDataGrid")
@DialogMode(width = "64em")
public class ViewAuditRecordListView extends StandardListView<ViewAuditRecord> {
}