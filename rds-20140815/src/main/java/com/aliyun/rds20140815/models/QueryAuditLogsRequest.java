// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class QueryAuditLogsRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ra-supabase-7kox9010itfcn1</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>Specifies whether to only perform validation and scan volume estimation without actual execution.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The end time of the query in ISO 8601 format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-21T00:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The list of fields to return.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;account&quot;,&quot;db_name&quot;,&quot;sql_command_type&quot;]</p>
     */
    @NameInMap("Fields")
    public java.util.List<String> fields;

    /**
     * <p>The filter conditions. Single conditions support all operators. AND, OR, and NOT support one-level scalar sub-conditions. For complex expressions, split them into multiple structured QueryAuditLogs or AggregateAuditLogs requests.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}</p>
     */
    @NameInMap("Filter")
    public QueryAuditLogsRequestFilter filter;

    /**
     * <p>The maximum number of records to return for a single query. Valid values: 1 to 10000. Default value: 100. The actual number of records that can be returned is limited by the response size.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor returned by the previous request.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The customer-facing node of the MySQL cluster, such as rn-xxx. Filters events within filtered query time window by the current node host and port, without tracing historical node ownership. If omitted, filtered query remains at the instance level.</p>
     * 
     * <strong>example:</strong>
     * <p>rn-example</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The list of sorting rules.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Field&quot;:&quot;account&quot;,&quot;Direction&quot;:&quot;DESC&quot;}]</p>
     */
    @NameInMap("OrderBy")
    public java.util.List<QueryAuditLogsRequestOrderBy> orderBy;

    /**
     * <p>The ID of the region where the instance resides. The request uses the RDS endpoint of this region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time of the query in ISO 8601 format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-20T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static QueryAuditLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryAuditLogsRequest self = new QueryAuditLogsRequest();
        return TeaModel.build(map, self);
    }

    public QueryAuditLogsRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public QueryAuditLogsRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public QueryAuditLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public QueryAuditLogsRequest setFields(java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }
    public java.util.List<String> getFields() {
        return this.fields;
    }

    public QueryAuditLogsRequest setFilter(QueryAuditLogsRequestFilter filter) {
        this.filter = filter;
        return this;
    }
    public QueryAuditLogsRequestFilter getFilter() {
        return this.filter;
    }

    public QueryAuditLogsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public QueryAuditLogsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public QueryAuditLogsRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public QueryAuditLogsRequest setOrderBy(java.util.List<QueryAuditLogsRequestOrderBy> orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public java.util.List<QueryAuditLogsRequestOrderBy> getOrderBy() {
        return this.orderBy;
    }

    public QueryAuditLogsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryAuditLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public static class QueryAuditLogsRequestFilterFilters extends TeaModel {
        /**
         * <p>The field name allowed by the current schema. This field is not used for logical filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter operator. Use the SupportedOperators of the field in the current schema. Logical conditions only support one-level scalar sub-conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value used for single-value filtering, encoded as a string according to the field type. This is not used for IN, NOT_IN, or BETWEEN.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        public static QueryAuditLogsRequestFilterFilters build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsRequestFilterFilters self = new QueryAuditLogsRequestFilterFilters();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsRequestFilterFilters setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public QueryAuditLogsRequestFilterFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public QueryAuditLogsRequestFilterFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class QueryAuditLogsRequestFilter extends TeaModel {
        /**
         * <p>The name of the filter field. This field is not used for logical operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The list of sub-filter conditions used for AND, OR, and NOT operators. Sub-conditions support scalar operators and do not nest Values or Filters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
         */
        @NameInMap("Filters")
        public java.util.List<QueryAuditLogsRequestFilterFilters> filters;

        /**
         * <p>The operator. Supported values include EQ, NE, GT, GTE, LT, LTE, IN, NOT_IN, LIKE, PREFIX, IS_NULL, IS_NOT_NULL, BETWEEN, AND, OR, and NOT.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The filter value used for single-value operators.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The list of filter values used for IN, NOT_IN, and BETWEEN operators.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example_user&quot;]</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static QueryAuditLogsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsRequestFilter self = new QueryAuditLogsRequestFilter();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsRequestFilter setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public QueryAuditLogsRequestFilter setFilters(java.util.List<QueryAuditLogsRequestFilterFilters> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<QueryAuditLogsRequestFilterFilters> getFilters() {
            return this.filters;
        }

        public QueryAuditLogsRequestFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public QueryAuditLogsRequestFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public QueryAuditLogsRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class QueryAuditLogsRequestOrderBy extends TeaModel {
        /**
         * <p>The sort direction. Valid values: asc and desc.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        @NameInMap("Direction")
        public String direction;

        /**
         * <p>The field to sort by.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        public static QueryAuditLogsRequestOrderBy build(java.util.Map<String, ?> map) throws Exception {
            QueryAuditLogsRequestOrderBy self = new QueryAuditLogsRequestOrderBy();
            return TeaModel.build(map, self);
        }

        public QueryAuditLogsRequestOrderBy setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public QueryAuditLogsRequestOrderBy setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

    }

}
