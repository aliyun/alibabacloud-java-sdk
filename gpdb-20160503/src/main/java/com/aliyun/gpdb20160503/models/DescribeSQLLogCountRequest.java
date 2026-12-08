// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeSQLLogCountRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specified region, including instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The name of the database.</p>
     * 
     * <strong>example:</strong>
     * <p>testdb</p>
     */
    @NameInMap("Database")
    public String database;

    /**
     * <p>The end time of the query. The format is <i>yyyy-MM-dd</i>T<i>HH:mm</i>Z (UTC time).</p>
     * <blockquote>
     * <p>The end time must be later than the start time, and the time interval between the start time and the end time cannot exceed seven days.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-12-14T11:22Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The execution duration, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("ExecuteCost")
    public String executeCost;

    /**
     * <p>The execution status. Valid values:</p>
     * <ul>
     * <li>1: Success.</li>
     * <li>0: Failure.</li>
     * <li>0,1 or 1,0: All.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExecuteState")
    public String executeState;

    /**
     * <p>The maximum execution duration of slow SQL queries. The value must be greater than or equal to 0, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("MaxExecuteCost")
    public String maxExecuteCost;

    /**
     * <p>The minimum execution duration of slow SQL queries. The value must be greater than or equal to 0, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MinExecuteCost")
    public String minExecuteCost;

    /**
     * <p>The operation class. Valid values:</p>
     * <ul>
     * <li><strong>DQL</strong></li>
     * <li><strong>DML</strong></li>
     * <li><strong>DDL</strong></li>
     * <li><strong>DCL</strong></li>
     * <li><strong>TCL</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DQL</p>
     */
    @NameInMap("OperationClass")
    public String operationClass;

    /**
     * <p>The type of the executed SQL statement.</p>
     * <blockquote>
     * <ul>
     * <li>If the <strong>OperationClass</strong> parameter is specified, the value of <strong>OperationType</strong> must belong to the corresponding language type. For example, if the value of <strong>OperationClass</strong> is <strong>DQL</strong>, the value of <strong>OperationType</strong> must be a <strong>DQL</strong> SQL statement, such as <strong>SELECT</strong>.</li>
     * <li>If the <strong>OperationClass</strong> parameter is not specified, the value of <strong>OperationType</strong> can be any type of SQL statement.</li>
     * <li>If neither the <strong>OperationClass</strong> nor the <strong>OperationType</strong> parameter is specified, all types of SQL statements are returned.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SELECT</p>
     */
    @NameInMap("OperationType")
    public String operationType;

    /**
     * <p>The query keywords.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("QueryKeywords")
    public String queryKeywords;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>10.<strong>.</strong>.13</p>
     */
    @NameInMap("SourceIP")
    public String sourceIP;

    /**
     * <p>The start time of the query. The format is <i>yyyy-MM-dd</i>T<i>HH:mm</i>Z (UTC time).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-12-12T11:22Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The database username.</p>
     * 
     * <strong>example:</strong>
     * <p>adbpgadmin</p>
     */
    @NameInMap("User")
    public String user;

    public static DescribeSQLLogCountRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLLogCountRequest self = new DescribeSQLLogCountRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSQLLogCountRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeSQLLogCountRequest setDatabase(String database) {
        this.database = database;
        return this;
    }
    public String getDatabase() {
        return this.database;
    }

    public DescribeSQLLogCountRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeSQLLogCountRequest setExecuteCost(String executeCost) {
        this.executeCost = executeCost;
        return this;
    }
    public String getExecuteCost() {
        return this.executeCost;
    }

    public DescribeSQLLogCountRequest setExecuteState(String executeState) {
        this.executeState = executeState;
        return this;
    }
    public String getExecuteState() {
        return this.executeState;
    }

    public DescribeSQLLogCountRequest setMaxExecuteCost(String maxExecuteCost) {
        this.maxExecuteCost = maxExecuteCost;
        return this;
    }
    public String getMaxExecuteCost() {
        return this.maxExecuteCost;
    }

    public DescribeSQLLogCountRequest setMinExecuteCost(String minExecuteCost) {
        this.minExecuteCost = minExecuteCost;
        return this;
    }
    public String getMinExecuteCost() {
        return this.minExecuteCost;
    }

    public DescribeSQLLogCountRequest setOperationClass(String operationClass) {
        this.operationClass = operationClass;
        return this;
    }
    public String getOperationClass() {
        return this.operationClass;
    }

    public DescribeSQLLogCountRequest setOperationType(String operationType) {
        this.operationType = operationType;
        return this;
    }
    public String getOperationType() {
        return this.operationType;
    }

    public DescribeSQLLogCountRequest setQueryKeywords(String queryKeywords) {
        this.queryKeywords = queryKeywords;
        return this;
    }
    public String getQueryKeywords() {
        return this.queryKeywords;
    }

    public DescribeSQLLogCountRequest setSourceIP(String sourceIP) {
        this.sourceIP = sourceIP;
        return this;
    }
    public String getSourceIP() {
        return this.sourceIP;
    }

    public DescribeSQLLogCountRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public DescribeSQLLogCountRequest setUser(String user) {
        this.user = user;
        return this;
    }
    public String getUser() {
        return this.user;
    }

}
