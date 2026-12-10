// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class AggregateAuditLogsShrinkRequest extends TeaModel {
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
    public String filterShrink;

    /**
     * <p>The list of dimensions for aggregation grouping.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;account&quot;]</p>
     */
    @NameInMap("GroupBy")
    public String groupByShrink;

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
    public String measuresShrink;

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
    public String orderByShrink;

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
    public String timeBucketShrink;

    public static AggregateAuditLogsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        AggregateAuditLogsShrinkRequest self = new AggregateAuditLogsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public AggregateAuditLogsShrinkRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public AggregateAuditLogsShrinkRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AggregateAuditLogsShrinkRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public AggregateAuditLogsShrinkRequest setFilterShrink(String filterShrink) {
        this.filterShrink = filterShrink;
        return this;
    }
    public String getFilterShrink() {
        return this.filterShrink;
    }

    public AggregateAuditLogsShrinkRequest setGroupByShrink(String groupByShrink) {
        this.groupByShrink = groupByShrink;
        return this;
    }
    public String getGroupByShrink() {
        return this.groupByShrink;
    }

    public AggregateAuditLogsShrinkRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public AggregateAuditLogsShrinkRequest setMeasuresShrink(String measuresShrink) {
        this.measuresShrink = measuresShrink;
        return this;
    }
    public String getMeasuresShrink() {
        return this.measuresShrink;
    }

    public AggregateAuditLogsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public AggregateAuditLogsShrinkRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public AggregateAuditLogsShrinkRequest setOrderByShrink(String orderByShrink) {
        this.orderByShrink = orderByShrink;
        return this;
    }
    public String getOrderByShrink() {
        return this.orderByShrink;
    }

    public AggregateAuditLogsShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public AggregateAuditLogsShrinkRequest setRequireCommitted(Boolean requireCommitted) {
        this.requireCommitted = requireCommitted;
        return this;
    }
    public Boolean getRequireCommitted() {
        return this.requireCommitted;
    }

    public AggregateAuditLogsShrinkRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public AggregateAuditLogsShrinkRequest setTimeBucketShrink(String timeBucketShrink) {
        this.timeBucketShrink = timeBucketShrink;
        return this;
    }
    public String getTimeBucketShrink() {
        return this.timeBucketShrink;
    }

}
