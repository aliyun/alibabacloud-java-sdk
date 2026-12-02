// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class CreateInspectionTaskRequest extends TeaModel {
    /**
     * <p>The end time of the inspection range. Format: YYYY-MM-DDTHH:mm:ssZ (ISO 8601 standard UTC time format). Default value: the last 24 hours.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-01-30T02:10:48Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The inspection items. Separate multiple items with commas (,). If this parameter is empty or not provided, all inspection items are executed.</p>
     * <h3>Available inspection items:</h3>
     * <ul>
     * <li>instance_info (Instance information)</li>
     * <li>resource_usage (Resource usage)</li>
     * <li>connection_session_management (Connection and session management)</li>
     * <li>performance_metrics (Performance metrics)</li>
     * <li>slow_query_analysis (Slow query analysis)</li>
     * <li>error_log_analysis (Error log analysis)</li>
     * <li>lock_wait_deadlock_analysis (Lock wait and deadlock analysis)</li>
     * <li>backup_recovery_analysis (Backup and recovery analysis)</li>
     * <li>high_availability_disaster_recovery_analysis (High availability and disaster recovery inspection)</li>
     * <li>security_configuration_analysis (Security configuration inspection)</li>
     * <li>storage_engine_analysis (Storage engine inspection)</li>
     * <li>schema_object_analysis (Schema and object inspection)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>instance_info, resource_usage</p>
     */
    @NameInMap("InspectionItems")
    public String inspectionItems;

    /**
     * <p>The list of associated instance IDs. Separate multiple values with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze6mk259v322****,rm-2zef3b65430j0****</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The region ID of the OpenAPI request.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The language of the report. Default value: zh-CN. Valid values: zh-CN, zh-TW, ja-JP, and en-US.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("ReportLanguage")
    public String reportLanguage;

    /**
     * <p>The region ID to which the report business belongs. This parameter takes effect only when ReportType is set to rds_custom_report. It is not required for standard inspections.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("ReportRegionId")
    public String reportRegionId;

    /**
     * <p>The report type. A value of mysql indicates the standard inspection compatibility type. A value of rds_custom_report indicates the extended report type. If this parameter is not specified, the standard inspection pipeline is used.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql</p>
     */
    @NameInMap("ReportType")
    public String reportType;

    /**
     * <p>The start time of the inspection range. Format: YYYY-MM-DDTHH:mm:ssZ (ISO 8601 standard UTC time format). Default value: the last 24 hours.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-12-28T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The ID of the inspection template. You can call the ListInspectionConfigs operation with ConfigType set to template to query the templates accessible to the current user. If this parameter is not specified for a standard MySQL inspection, the system default template is used. For other database engines, specify a template that matches the target engine.</p>
     * 
     * <strong>example:</strong>
     * <p>system-default-mysql-template</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static CreateInspectionTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateInspectionTaskRequest self = new CreateInspectionTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateInspectionTaskRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public CreateInspectionTaskRequest setInspectionItems(String inspectionItems) {
        this.inspectionItems = inspectionItems;
        return this;
    }
    public String getInspectionItems() {
        return this.inspectionItems;
    }

    public CreateInspectionTaskRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public CreateInspectionTaskRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateInspectionTaskRequest setReportLanguage(String reportLanguage) {
        this.reportLanguage = reportLanguage;
        return this;
    }
    public String getReportLanguage() {
        return this.reportLanguage;
    }

    public CreateInspectionTaskRequest setReportRegionId(String reportRegionId) {
        this.reportRegionId = reportRegionId;
        return this;
    }
    public String getReportRegionId() {
        return this.reportRegionId;
    }

    public CreateInspectionTaskRequest setReportType(String reportType) {
        this.reportType = reportType;
        return this;
    }
    public String getReportType() {
        return this.reportType;
    }

    public CreateInspectionTaskRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public CreateInspectionTaskRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
