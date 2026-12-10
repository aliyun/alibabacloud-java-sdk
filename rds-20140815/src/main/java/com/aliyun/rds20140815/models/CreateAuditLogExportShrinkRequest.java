// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class CreateAuditLogExportShrinkRequest extends TeaModel {
    /**
     * <p>The idempotency token. The same token for the same instance returns the same export task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-export-request-1</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The end time of the export task. The time must be in RFC 3339 format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The export format. Valid values: CSV, JSONL, and PARQUET. Default value: CSV.</p>
     * 
     * <strong>example:</strong>
     * <p>CSV</p>
     */
    @NameInMap("ExportFormat")
    public String exportFormat;

    /**
     * <p>The list of fields to export.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;account&quot;,&quot;db_name&quot;,&quot;sql_command_type&quot;]</p>
     */
    @NameInMap("Fields")
    public String fieldsShrink;

    /**
     * <p>The filter conditions. The conditions must be consistent with those in QueryAuditLogs.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Values&quot;:[&quot;example_user&quot;],&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]}</p>
     */
    @NameInMap("Filter")
    public String filterShrink;

    /**
     * <p>The list of sorting rules.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Field&quot;:&quot;account&quot;,&quot;Direction&quot;:&quot;DESC&quot;}]</p>
     */
    @NameInMap("OrderBy")
    public String orderByShrink;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time of the export task. The time must be in RFC 3339 format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static CreateAuditLogExportShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditLogExportShrinkRequest self = new CreateAuditLogExportShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateAuditLogExportShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAuditLogExportShrinkRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateAuditLogExportShrinkRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public CreateAuditLogExportShrinkRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }
    public String getExportFormat() {
        return this.exportFormat;
    }

    public CreateAuditLogExportShrinkRequest setFieldsShrink(String fieldsShrink) {
        this.fieldsShrink = fieldsShrink;
        return this;
    }
    public String getFieldsShrink() {
        return this.fieldsShrink;
    }

    public CreateAuditLogExportShrinkRequest setFilterShrink(String filterShrink) {
        this.filterShrink = filterShrink;
        return this;
    }
    public String getFilterShrink() {
        return this.filterShrink;
    }

    public CreateAuditLogExportShrinkRequest setOrderByShrink(String orderByShrink) {
        this.orderByShrink = orderByShrink;
        return this;
    }
    public String getOrderByShrink() {
        return this.orderByShrink;
    }

    public CreateAuditLogExportShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateAuditLogExportShrinkRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
