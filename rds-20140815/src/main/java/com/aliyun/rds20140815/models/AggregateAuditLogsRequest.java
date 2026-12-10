// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class AggregateAuditLogsRequest extends TeaModel {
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
     * <p>Specifies whether to perform only validation and scan volume estimation without actual execution.</p>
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
     * <p>The filter conditions. A single condition supports all operators. AND, OR, and NOT support one level of scalar subconditions. Split complex expressions into multiple structured QueryAuditLogs or AggregateAuditLogs requests.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}</p>
     */
    @NameInMap("Filter")
    public AggregateAuditLogsRequestFilter filter;

    /**
     * <p>The list of dimensions for aggregation grouping.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;account&quot;]</p>
     */
    @NameInMap("GroupBy")
    public java.util.List<String> groupBy;

    /**
     * <p>The maximum number of aggregation results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Limit")
    public Integer limit;

    /**
     * <p>The list of measure definitions for aggregation.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Function&quot;:&quot;COUNT&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Alias&quot;:&quot;execution_count&quot;,&quot;Percentile&quot;:95,&quot;Filter&quot;:{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}}]</p>
     */
    @NameInMap("Measures")
    public java.util.List<AggregateAuditLogsRequestMeasures> measures;

    /**
     * <p>The cursor for the next page. This token is bound to the fixed snapshot selected in the initial request, along with its filter, group by, measure, and order by conditions. These conditions must remain unchanged during pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The client-facing node of the MySQL cluster, such as rn-xxx. Filters events within filtered query time window based on the host and port of the current node, without tracing historical node ownership. If omitted, filtered query remains at the instance level.</p>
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
    public java.util.List<AggregateAuditLogsRequestOrderBy> orderBy;

    /**
     * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Specifies whether to read only committed and stable data. Set this parameter to true for tasks that require complete pagination, such as directory building.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RequireCommitted")
    public Boolean requireCommitted;

    /**
     * <p>The start time of the query in ISO 8601 format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-20T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The configuration for time bucket aggregation.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Field&quot;:&quot;account&quot;,&quot;Interval&quot;:&quot;1h&quot;,&quot;Alias&quot;:&quot;execution_count&quot;}</p>
     */
    @NameInMap("TimeBucket")
    public AggregateAuditLogsRequestTimeBucket timeBucket;

    public static AggregateAuditLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        AggregateAuditLogsRequest self = new AggregateAuditLogsRequest();
        return TeaModel.build(map, self);
    }

    public AggregateAuditLogsRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public AggregateAuditLogsRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AggregateAuditLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public AggregateAuditLogsRequest setFilter(AggregateAuditLogsRequestFilter filter) {
        this.filter = filter;
        return this;
    }
    public AggregateAuditLogsRequestFilter getFilter() {
        return this.filter;
    }

    public AggregateAuditLogsRequest setGroupBy(java.util.List<String> groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    public AggregateAuditLogsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public AggregateAuditLogsRequest setMeasures(java.util.List<AggregateAuditLogsRequestMeasures> measures) {
        this.measures = measures;
        return this;
    }
    public java.util.List<AggregateAuditLogsRequestMeasures> getMeasures() {
        return this.measures;
    }

    public AggregateAuditLogsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public AggregateAuditLogsRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public AggregateAuditLogsRequest setOrderBy(java.util.List<AggregateAuditLogsRequestOrderBy> orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public java.util.List<AggregateAuditLogsRequestOrderBy> getOrderBy() {
        return this.orderBy;
    }

    public AggregateAuditLogsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AggregateAuditLogsRequest setRequireCommitted(Boolean requireCommitted) {
        this.requireCommitted = requireCommitted;
        return this;
    }
    public Boolean getRequireCommitted() {
        return this.requireCommitted;
    }

    public AggregateAuditLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public AggregateAuditLogsRequest setTimeBucket(AggregateAuditLogsRequestTimeBucket timeBucket) {
        this.timeBucket = timeBucket;
        return this;
    }
    public AggregateAuditLogsRequestTimeBucket getTimeBucket() {
        return this.timeBucket;
    }

    public static class AggregateAuditLogsRequestFilterFilters extends TeaModel {
        /**
         * <p>The field name allowed by the current schema. This field is not used for logical Filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter operator. Use the SupportedOperators of the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value used for single-value filtering, encoded as a string based on the field type. This is not used for IN, NOT_IN, or BETWEEN.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        public static AggregateAuditLogsRequestFilterFilters build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestFilterFilters self = new AggregateAuditLogsRequestFilterFilters();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestFilterFilters setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestFilterFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public AggregateAuditLogsRequestFilterFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class AggregateAuditLogsRequestFilter extends TeaModel {
        /**
         * <p>The name of the filter field. This field is not used for logical operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The list of sub-filter conditions used for AND, OR, and NOT operators. Subconditions support scalar operators and do not nest Values or Filters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
         */
        @NameInMap("Filters")
        public java.util.List<AggregateAuditLogsRequestFilterFilters> filters;

        /**
         * <p>The operator. Valid values: EQ, NE, GT, GTE, LT, LTE, IN, NOT_IN, LIKE, PREFIX, IS_NULL, IS_NOT_NULL, BETWEEN, AND, OR, and NOT.</p>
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

        public static AggregateAuditLogsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestFilter self = new AggregateAuditLogsRequestFilter();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestFilter setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestFilter setFilters(java.util.List<AggregateAuditLogsRequestFilterFilters> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<AggregateAuditLogsRequestFilterFilters> getFilters() {
            return this.filters;
        }

        public AggregateAuditLogsRequestFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public AggregateAuditLogsRequestFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public AggregateAuditLogsRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class AggregateAuditLogsRequestMeasuresFilterFilters extends TeaModel {
        /**
         * <p>The field name allowed by the current schema. This field is not used for logical Filter operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter operator. Use the SupportedOperators of the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value used for single-value filtering, encoded as a string based on the field type. This is not used for IN, NOT_IN, or BETWEEN.</p>
         * 
         * <strong>example:</strong>
         * <p>example_user</p>
         */
        @NameInMap("Value")
        public String value;

        public static AggregateAuditLogsRequestMeasuresFilterFilters build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestMeasuresFilterFilters self = new AggregateAuditLogsRequestMeasuresFilterFilters();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestMeasuresFilterFilters setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestMeasuresFilterFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public AggregateAuditLogsRequestMeasuresFilterFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class AggregateAuditLogsRequestMeasuresFilter extends TeaModel {
        /**
         * <p>The name of the filter field. This field is not used for logical operators.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The list of sub-filter conditions used for AND, OR, and NOT operators. Subconditions support scalar operators and do not nest Values or Filters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
         */
        @NameInMap("Filters")
        public java.util.List<AggregateAuditLogsRequestMeasuresFilterFilters> filters;

        /**
         * <p>The operator. Valid values: EQ, NE, GT, GTE, LT, LTE, IN, NOT_IN, LIKE, PREFIX, IS_NULL, IS_NOT_NULL, BETWEEN, AND, OR, and NOT.</p>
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

        public static AggregateAuditLogsRequestMeasuresFilter build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestMeasuresFilter self = new AggregateAuditLogsRequestMeasuresFilter();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestMeasuresFilter setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestMeasuresFilter setFilters(java.util.List<AggregateAuditLogsRequestMeasuresFilterFilters> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<AggregateAuditLogsRequestMeasuresFilterFilters> getFilters() {
            return this.filters;
        }

        public AggregateAuditLogsRequestMeasuresFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public AggregateAuditLogsRequestMeasuresFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public AggregateAuditLogsRequestMeasuresFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class AggregateAuditLogsRequestMeasures extends TeaModel {
        /**
         * <p>The alias for the result.</p>
         * 
         * <strong>example:</strong>
         * <p>execution_count</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The field to aggregate.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter condition for the current measure. In the first phase, only COUNT is supported, which is used to calculate the total number of executions and the number of errors simultaneously within the same group.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}</p>
         */
        @NameInMap("Filter")
        public AggregateAuditLogsRequestMeasuresFilter filter;

        /**
         * <p>The aggregation functions, such as count, sum, avg, max, min, and percentile.</p>
         * 
         * <strong>example:</strong>
         * <p>COUNT</p>
         */
        @NameInMap("Function")
        public String function;

        /**
         * <p>The percentile value used for the percentile function. The value must be greater than 0 and less than 100. For example, 95 indicates P95.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percentile")
        public Double percentile;

        public static AggregateAuditLogsRequestMeasures build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestMeasures self = new AggregateAuditLogsRequestMeasures();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestMeasures setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public AggregateAuditLogsRequestMeasures setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestMeasures setFilter(AggregateAuditLogsRequestMeasuresFilter filter) {
            this.filter = filter;
            return this;
        }
        public AggregateAuditLogsRequestMeasuresFilter getFilter() {
            return this.filter;
        }

        public AggregateAuditLogsRequestMeasures setFunction(String function) {
            this.function = function;
            return this;
        }
        public String getFunction() {
            return this.function;
        }

        public AggregateAuditLogsRequestMeasures setPercentile(Double percentile) {
            this.percentile = percentile;
            return this;
        }
        public Double getPercentile() {
            return this.percentile;
        }

    }

    public static class AggregateAuditLogsRequestOrderBy extends TeaModel {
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

        public static AggregateAuditLogsRequestOrderBy build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestOrderBy self = new AggregateAuditLogsRequestOrderBy();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestOrderBy setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public AggregateAuditLogsRequestOrderBy setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

    }

    public static class AggregateAuditLogsRequestTimeBucket extends TeaModel {
        /**
         * <p>The alias for the time bucket result. Default value: time_bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>execution_count</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The time bucket field. Default value: event_time.</p>
         * 
         * <strong>example:</strong>
         * <p>account</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The time bucket interval. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d.</p>
         * 
         * <strong>example:</strong>
         * <p>1h</p>
         */
        @NameInMap("Interval")
        public String interval;

        public static AggregateAuditLogsRequestTimeBucket build(java.util.Map<String, ?> map) throws Exception {
            AggregateAuditLogsRequestTimeBucket self = new AggregateAuditLogsRequestTimeBucket();
            return TeaModel.build(map, self);
        }

        public AggregateAuditLogsRequestTimeBucket setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public AggregateAuditLogsRequestTimeBucket setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public AggregateAuditLogsRequestTimeBucket setInterval(String interval) {
            this.interval = interval;
            return this;
        }
        public String getInterval() {
            return this.interval;
        }

    }

}
