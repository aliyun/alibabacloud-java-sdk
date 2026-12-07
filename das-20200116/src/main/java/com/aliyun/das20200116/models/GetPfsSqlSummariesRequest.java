// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetPfsSqlSummariesRequest extends TeaModel {
    /**
     * <p>Specifies whether to sort the results in ascending order. Default value: <strong>false</strong>.</p>
     * <ul>
     * <li><strong>true</strong>: yes</li>
     * <li><strong>false</strong>: no</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Asc")
    public Boolean asc;

    /**
     * <p>The end time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * <blockquote>
     * <p>The end time must be later than the start time. You can query data for a maximum of seven days within the last month.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1679297005999</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf61swc4cru0b****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The keywords in the SQL text. Separate multiple keywords with spaces.</p>
     * 
     * <strong>example:</strong>
     * <p>select update</p>
     */
    @NameInMap("Keywords")
    public String keywords;

    /**
     * <p>The node ID.</p>
     * <blockquote>
     * <p>For an ApsaraDB RDS for MySQL Cluster Edition instance or a PolarDB for MySQL cluster, you must specify the node ID.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>r-****-db-0</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The field by which to sort the results. Default value: <strong>count</strong>.</p>
     * <ul>
     * <li><p><strong>count</strong>: the number of executions.</p>
     * </li>
     * <li><p><strong>avgLatency</strong>: the average execution time.</p>
     * </li>
     * <li><p><strong>rowsExamined</strong>: the total number of scanned rows.</p>
     * </li>
     * <li><p><strong>rowsExaminedAvg</strong>: the average number of scanned rows.</p>
     * </li>
     * <li><p><strong>rowsSentAvg</strong>: the average number of returned rows.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>count</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The page number for the paging query. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The maximum number of records per page for the paging query. Default value: 10. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The SQL ID.</p>
     * <blockquote>
     * <p>If you specify an SQL ID, the operation queries the full request data for the specified SQL ID. If you leave this parameter empty, the operation queries the full request data for the entire database instance.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>651b56fe9418d48edb8fdf0980ec****</p>
     */
    @NameInMap("SqlId")
    public String sqlId;

    /**
     * <p>The start time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1675833788056</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static GetPfsSqlSummariesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPfsSqlSummariesRequest self = new GetPfsSqlSummariesRequest();
        return TeaModel.build(map, self);
    }

    public GetPfsSqlSummariesRequest setAsc(Boolean asc) {
        this.asc = asc;
        return this;
    }
    public Boolean getAsc() {
        return this.asc;
    }

    public GetPfsSqlSummariesRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetPfsSqlSummariesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetPfsSqlSummariesRequest setKeywords(String keywords) {
        this.keywords = keywords;
        return this;
    }
    public String getKeywords() {
        return this.keywords;
    }

    public GetPfsSqlSummariesRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public GetPfsSqlSummariesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public GetPfsSqlSummariesRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public GetPfsSqlSummariesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetPfsSqlSummariesRequest setSqlId(String sqlId) {
        this.sqlId = sqlId;
        return this;
    }
    public String getSqlId() {
        return this.sqlId;
    }

    public GetPfsSqlSummariesRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
