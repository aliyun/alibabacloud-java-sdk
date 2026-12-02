// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetInspectionReportRequest extends TeaModel {
    /**
     * <p>The ID of the inspected instance. If this parameter is not specified, the entire report is returned. If this parameter is specified, only the content for this instance is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2zep6e5u6l2yu****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The report type. A value of mysql indicates the standard inspection compatibility type, and a value of rds_custom_report indicates the extended report type. This parameter is used to select the report query path.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql</p>
     */
    @NameInMap("ReportType")
    public String reportType;

    /**
     * <p>The inspection report ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9d246af2-a0cd-4f69-857d-3785048f****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetInspectionReportRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInspectionReportRequest self = new GetInspectionReportRequest();
        return TeaModel.build(map, self);
    }

    public GetInspectionReportRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetInspectionReportRequest setReportType(String reportType) {
        this.reportType = reportType;
        return this;
    }
    public String getReportType() {
        return this.reportType;
    }

    public GetInspectionReportRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
