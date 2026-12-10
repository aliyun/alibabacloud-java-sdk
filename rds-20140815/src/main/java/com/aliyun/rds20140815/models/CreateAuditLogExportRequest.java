// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class CreateAuditLogExportRequest extends TeaModel {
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
    public java.util.List<String> fields;

    /**
     * <p>The filter conditions. The conditions must be consistent with those in QueryAuditLogs.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Values&quot;:[&quot;example_user&quot;],&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]}</p>
     */
    @NameInMap("Filter")
    public CreateAuditLogExportRequestFilter filter;

    /**
     * <p>The list of sorting rules.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Field&quot;:&quot;account&quot;,&quot;Direction&quot;:&quot;DESC&quot;}]</p>
     */
    @NameInMap("OrderBy")
    public java.util.List<CreateAuditLogExportRequestOrderBy> orderBy;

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

    public static CreateAuditLogExportRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAuditLogExportRequest self = new CreateAuditLogExportRequest();
        return TeaModel.build(map, self);
    }

    public CreateAuditLogExportRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAuditLogExportRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateAuditLogExportRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public CreateAuditLogExportRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }
    public String getExportFormat() {
        return this.exportFormat;
    }

    public CreateAuditLogExportRequest setFields(java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }
    public java.util.List<String> getFields() {
        return this.fields;
    }

    public CreateAuditLogExportRequest setFilter(CreateAuditLogExportRequestFilter filter) {
        this.filter = filter;
        return this;
    }
    public CreateAuditLogExportRequestFilter getFilter() {
        return this.filter;
    }

    public CreateAuditLogExportRequest setOrderBy(java.util.List<CreateAuditLogExportRequestOrderBy> orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public java.util.List<CreateAuditLogExportRequestOrderBy> getOrderBy() {
        return this.orderBy;
    }

    public CreateAuditLogExportRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateAuditLogExportRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public static class CreateAuditLogExportRequestFilterFilters extends TeaModel {
        /**
         * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter operator. Use the SupportedOperators for the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value used for single-value filtering, encoded as a string based on the field type. This parameter is not used for IN, NOT_IN, or BETWEEN.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateAuditLogExportRequestFilterFilters build(java.util.Map<String, ?> map) throws Exception {
            CreateAuditLogExportRequestFilterFilters self = new CreateAuditLogExportRequestFilterFilters();
            return TeaModel.build(map, self);
        }

        public CreateAuditLogExportRequestFilterFilters setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public CreateAuditLogExportRequestFilterFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public CreateAuditLogExportRequestFilterFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateAuditLogExportRequestFilter extends TeaModel {
        /**
         * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The one-level scalar subconditions for AND, OR, and NOT.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
         */
        @NameInMap("Filters")
        public java.util.List<CreateAuditLogExportRequestFilterFilters> filters;

        /**
         * <p>The filter operator. Use the SupportedOperators for the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value used for single-value filtering, encoded as a string based on the field type. This parameter is not used for IN, NOT_IN, or BETWEEN.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The list of values for IN, NOT_IN, or BETWEEN. For BETWEEN, two boundary values are used.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example_user&quot;]</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static CreateAuditLogExportRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            CreateAuditLogExportRequestFilter self = new CreateAuditLogExportRequestFilter();
            return TeaModel.build(map, self);
        }

        public CreateAuditLogExportRequestFilter setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public CreateAuditLogExportRequestFilter setFilters(java.util.List<CreateAuditLogExportRequestFilterFilters> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<CreateAuditLogExportRequestFilterFilters> getFilters() {
            return this.filters;
        }

        public CreateAuditLogExportRequestFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public CreateAuditLogExportRequestFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public CreateAuditLogExportRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class CreateAuditLogExportRequestOrderBy extends TeaModel {
        /**
         * <p>The sort direction. Valid values: ASC and DESC. The value must be consistent with the sort fields allowed by the current operation.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        @NameInMap("Direction")
        public String direction;

        /**
         * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        public static CreateAuditLogExportRequestOrderBy build(java.util.Map<String, ?> map) throws Exception {
            CreateAuditLogExportRequestOrderBy self = new CreateAuditLogExportRequestOrderBy();
            return TeaModel.build(map, self);
        }

        public CreateAuditLogExportRequestOrderBy setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public CreateAuditLogExportRequestOrderBy setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

    }

}
