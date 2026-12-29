// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class ListAgenticSqlExecutionHistoriesResponseBody extends TeaModel {
    /**
     * <p>The list of SQL execution history.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyData> data;

    /**
     * <p>The error code. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>INVALID_PARAMETER</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid endTime format, expected yyyy-MM-dd HH:mm:ss</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>34E01EDD-6A16-4CF0-9541-C644D1BE01AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of entries that meet the conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListAgenticSqlExecutionHistoriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgenticSqlExecutionHistoriesResponseBody self = new ListAgenticSqlExecutionHistoriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setData(java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyData> getData() {
        return this.data;
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListAgenticSqlExecutionHistoriesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns extends TeaModel {
        /**
         * <p>The ID of the masking algorithm that took effect at that time. A value of sys_none indicates that plaintext was returned.</p>
         * 
         * <strong>example:</strong>
         * <p>sys_none</p>
         */
        @NameInMap("AppliedMaskAlgoId")
        public String appliedMaskAlgoId;

        /**
         * <p>The name of the masking algorithm that took effect at that time.</p>
         * 
         * <strong>example:</strong>
         * <p>Plaintext</p>
         */
        @NameInMap("AppliedMaskAlgoName")
        public String appliedMaskAlgoName;

        /**
         * <p>The parameters of the masking algorithm that took effect at that time. The algorithm name and parameters reflect the values at the time of execution. Subsequent changes to the dictionary do not affect the historical display.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;maskStr&quot;:&quot;******&quot;}</p>
         */
        @NameInMap("AppliedMaskFuncParams")
        public java.util.Map<String, ?> appliedMaskFuncParams;

        /**
         * <p>The masking timing that took effect at that time. Valid values:</p>
         * <ul>
         * <li>PRE_QUERY: The source did not return plaintext.</li>
         * <li>POST_QUERY: Masking was applied after the data was loaded into memory.</li>
         * <li>PLAINTEXT: Plaintext was returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PLAINTEXT</p>
         */
        @NameInMap("AppliedMode")
        public String appliedMode;

        /**
         * <p>The reason why the current masking algorithm took effect, such as UNAUTHORIZED_BASELINE or READ_GRANT_OVERRIDE. An empty value indicates that read permissions were not evaluated during the current execution, which does not mean that the principal has no permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>READ_GRANT_OVERRIDE</p>
         */
        @NameInMap("AppliedReason")
        public String appliedReason;

        /**
         * <p>The catalog UUID to which the sensitive column belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-HZ-OfjcNc2z***</p>
         */
        @NameInMap("CatalogUuid")
        public String catalogUuid;

        /**
         * <p>The name of the sensitive column.</p>
         * 
         * <strong>example:</strong>
         * <p>phone</p>
         */
        @NameInMap("ColumnName")
        public String columnName;

        /**
         * <p>The database UUID to which the sensitive column belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>md-HZ-fp9K7r***</p>
         */
        @NameInMap("DatabaseUuid")
        public String databaseUuid;

        /**
         * <p>Indicates whether the current principal has write permissions on the protected column. A value of true or false indicates that the permission was evaluated during the current execution. An empty value indicates that the permission was not evaluated, such as in SELECT statements where write permissions are not checked.</p>
         */
        @NameInMap("HasWritePermission")
        public Boolean hasWritePermission;

        /**
         * <p>The name of the table to which the sensitive column belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>users</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <p>The ID of the default masking algorithm applied when column read authorization is not granted. The configuration at that time is retained even if the authorization is overridden to plaintext.</p>
         * 
         * <strong>example:</strong>
         * <p>sys_full_mask</p>
         */
        @NameInMap("UnauthorizedMaskAlgoId")
        public String unauthorizedMaskAlgoId;

        /**
         * <p>The name of the default masking algorithm applied when column read authorization is not granted.</p>
         * 
         * <strong>example:</strong>
         * <p>Full masking</p>
         */
        @NameInMap("UnauthorizedMaskAlgoName")
        public String unauthorizedMaskAlgoName;

        public static ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns build(java.util.Map<String, ?> map) throws Exception {
            ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns self = new ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns();
            return TeaModel.build(map, self);
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setAppliedMaskAlgoId(String appliedMaskAlgoId) {
            this.appliedMaskAlgoId = appliedMaskAlgoId;
            return this;
        }
        public String getAppliedMaskAlgoId() {
            return this.appliedMaskAlgoId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setAppliedMaskAlgoName(String appliedMaskAlgoName) {
            this.appliedMaskAlgoName = appliedMaskAlgoName;
            return this;
        }
        public String getAppliedMaskAlgoName() {
            return this.appliedMaskAlgoName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setAppliedMaskFuncParams(java.util.Map<String, ?> appliedMaskFuncParams) {
            this.appliedMaskFuncParams = appliedMaskFuncParams;
            return this;
        }
        public java.util.Map<String, ?> getAppliedMaskFuncParams() {
            return this.appliedMaskFuncParams;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setAppliedMode(String appliedMode) {
            this.appliedMode = appliedMode;
            return this;
        }
        public String getAppliedMode() {
            return this.appliedMode;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setAppliedReason(String appliedReason) {
            this.appliedReason = appliedReason;
            return this;
        }
        public String getAppliedReason() {
            return this.appliedReason;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setCatalogUuid(String catalogUuid) {
            this.catalogUuid = catalogUuid;
            return this;
        }
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setColumnName(String columnName) {
            this.columnName = columnName;
            return this;
        }
        public String getColumnName() {
            return this.columnName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setDatabaseUuid(String databaseUuid) {
            this.databaseUuid = databaseUuid;
            return this;
        }
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setHasWritePermission(Boolean hasWritePermission) {
            this.hasWritePermission = hasWritePermission;
            return this;
        }
        public Boolean getHasWritePermission() {
            return this.hasWritePermission;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setUnauthorizedMaskAlgoId(String unauthorizedMaskAlgoId) {
            this.unauthorizedMaskAlgoId = unauthorizedMaskAlgoId;
            return this;
        }
        public String getUnauthorizedMaskAlgoId() {
            return this.unauthorizedMaskAlgoId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns setUnauthorizedMaskAlgoName(String unauthorizedMaskAlgoName) {
            this.unauthorizedMaskAlgoName = unauthorizedMaskAlgoName;
            return this;
        }
        public String getUnauthorizedMaskAlgoName() {
            return this.unauthorizedMaskAlgoName;
        }

    }

    public static class ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows extends TeaModel {
        /**
         * <p>The catalog UUID to which the protected row belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-HZ-OfjcNc2z***</p>
         */
        @NameInMap("CatalogUuid")
        public String catalogUuid;

        /**
         * <p>The name of the database to which the protected row belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>user_db</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <p>The database UUID to which the protected row belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>md-HZ-fp9K7r***</p>
         */
        @NameInMap("DatabaseUuid")
        public String databaseUuid;

        /**
         * <p>Indicates whether the filter condition of this rule was injected during the current execution. A value of false indicates that the row was under control but the visitor was fully granted access.</p>
         */
        @NameInMap("FilterApplied")
        public Boolean filterApplied;

        /**
         * <p>The filter predicate injected by this rule at that time. This field is empty when access is fully granted, denied, or obligations are not executed. It does not include standard row-level authorization predicates and does not use the final predicate after table-level merging.</p>
         * 
         * <strong>example:</strong>
         * <p>name &lt;&gt; &quot;demo&quot;</p>
         */
        @NameInMap("InjectedPredicate")
        public String injectedPredicate;

        /**
         * <p>The rule matching type, such as CONDITION or DIMENSION.</p>
         * 
         * <strong>example:</strong>
         * <p>CONDITION</p>
         */
        @NameInMap("MatchType")
        public String matchType;

        /**
         * <p>The row permission evaluation result of the current execution. For CONDITION, the value is FULL or NONE. For DIMENSION, the value is FULL, PARTIAL, or NONE. An empty value indicates that the permission was not evaluated.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("PermissionStatus")
        public String permissionStatus;

        /**
         * <p>The ID of the protected row rule.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-1</p>
         */
        @NameInMap("RowRuleId")
        public String rowRuleId;

        /**
         * <p>The name of the protected row rule.</p>
         * 
         * <strong>example:</strong>
         * <p>name-scope</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The name of the table to which the protected row belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>users</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <p>The original rule configuration at the time of authentication. For CONDITION, it is the protection condition. For DIMENSION, it is an array of dimension columns. This is independent of whether the filter was injected. Standard row-level authorization does not have this configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>name &lt;&gt; &quot;demo&quot;</p>
         */
        @NameInMap("UnAuthorizedPredicate")
        public String unAuthorizedPredicate;

        public static ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows build(java.util.Map<String, ?> map) throws Exception {
            ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows self = new ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows();
            return TeaModel.build(map, self);
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setCatalogUuid(String catalogUuid) {
            this.catalogUuid = catalogUuid;
            return this;
        }
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setDatabase(String database) {
            this.database = database;
            return this;
        }
        public String getDatabase() {
            return this.database;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setDatabaseUuid(String databaseUuid) {
            this.databaseUuid = databaseUuid;
            return this;
        }
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setFilterApplied(Boolean filterApplied) {
            this.filterApplied = filterApplied;
            return this;
        }
        public Boolean getFilterApplied() {
            return this.filterApplied;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setInjectedPredicate(String injectedPredicate) {
            this.injectedPredicate = injectedPredicate;
            return this;
        }
        public String getInjectedPredicate() {
            return this.injectedPredicate;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setPermissionStatus(String permissionStatus) {
            this.permissionStatus = permissionStatus;
            return this;
        }
        public String getPermissionStatus() {
            return this.permissionStatus;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setRowRuleId(String rowRuleId) {
            this.rowRuleId = rowRuleId;
            return this;
        }
        public String getRowRuleId() {
            return this.rowRuleId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows setUnAuthorizedPredicate(String unAuthorizedPredicate) {
            this.unAuthorizedPredicate = unAuthorizedPredicate;
            return this;
        }
        public String getUnAuthorizedPredicate() {
            return this.unAuthorizedPredicate;
        }

    }

    public static class ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects extends TeaModel {
        /**
         * <p>The snapshot of sensitive columns referenced by the current SQL statement. If AppliedMaskAlgoId is sys_none, it indicates that the statement involved sensitive data but was returned in plaintext based on the authorization at that time.</p>
         */
        @NameInMap("Columns")
        public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns> columns;

        /**
         * <p>The snapshot of protected rows hit by the current SQL statement. This list includes only protected rows with rule IDs. Standard row-level authorization is not included in this list.</p>
         */
        @NameInMap("Rows")
        public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows> rows;

        public static ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects build(java.util.Map<String, ?> map) throws Exception {
            ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects self = new ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects();
            return TeaModel.build(map, self);
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects setColumns(java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns> columns) {
            this.columns = columns;
            return this;
        }
        public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsColumns> getColumns() {
            return this.columns;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects setRows(java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows> rows) {
            this.rows = rows;
            return this;
        }
        public java.util.List<ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjectsRows> getRows() {
            return this.rows;
        }

    }

    public static class ListAgenticSqlExecutionHistoriesResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the executor. User IDs start with usr_, and agent IDs start with agt_.</p>
         * 
         * <strong>example:</strong>
         * <p>usr_10001</p>
         */
        @NameInMap("ActorId")
        public String actorId;

        /**
         * <p>The name of the executor.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-user</p>
         */
        @NameInMap("ActorName")
        public String actorName;

        /**
         * <p>The type of the executor. Valid values:</p>
         * <ul>
         * <li>HUMAN: User.</li>
         * <li>AGENT: Agent.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HUMAN</p>
         */
        @NameInMap("ActorType")
        public String actorType;

        /**
         * <p>The number of affected rows.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AffectedRows")
        public Long affectedRows;

        /**
         * <p>The ID of the user to which the agent belongs. The ID starts with usr_.</p>
         * 
         * <strong>example:</strong>
         * <p>usr_10001</p>
         */
        @NameInMap("AgentOwnerId")
        public String agentOwnerId;

        /**
         * <p>The API ID of the data service.</p>
         * 
         * <strong>example:</strong>
         * <p>api-hzkp1dtxxxxxx</p>
         */
        @NameInMap("ApiId")
        public String apiId;

        /**
         * <p>The name of the data service API.</p>
         * 
         * <strong>example:</strong>
         * <p>user_test_api</p>
         */
        @NameInMap("ApiName")
        public String apiName;

        /**
         * <p>The catalog UUID to which the current execution belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-HZ-OfjcNc2z***</p>
         */
        @NameInMap("CatalogUuid")
        public String catalogUuid;

        /**
         * <p>The IP address of the client that initiated the execution, excluding the port number. This field is empty in workflow scenarios or when the IP address is not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>203.0.113.10</p>
         */
        @NameInMap("ClientIp")
        public String clientIp;

        /**
         * <p>The execution duration of the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Cost")
        public Long cost;

        /**
         * <p>The search name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_db</p>
         */
        @NameInMap("DatabaseSearchName")
        public String databaseSearchName;

        /**
         * <p>The database UUID to which the current execution belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>md-HZ-fp9K7r***</p>
         */
        @NameInMap("DatabaseUuid")
        public String databaseUuid;

        /**
         * <p>The error message returned when the execution fails.</p>
         * 
         * <strong>example:</strong>
         * <p>syntax error</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>The actually executed SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT 1</p>
         */
        @NameInMap("ExecutedSql")
        public String executedSql;

        /**
         * <p>The execution status. Valid values:</p>
         * <ul>
         * <li>SUCCESS: The execution succeeded.</li>
         * <li>FAILED: The execution failed.</li>
         * <li>BLOCKED: The execution was blocked or not actually executed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("ExecutionStatus")
        public String executionStatus;

        /**
         * <p>The network type of the client for the current execution. Valid values: public, private, and internal. This field is empty when the network type is not recorded or cannot be identified. It is not inferred from the client IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The original SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT 1</p>
         */
        @NameInMap("OriginalSql")
        public String originalSql;

        /**
         * <p>Indicates whether the current SQL statement involves protected objects. Valid values:</p>
         * <ul>
         * <li>true: The statement involves sensitive data.</li>
         * <li>false: The statement explicitly does not involve sensitive data.
         * An empty value indicates that no authentication snapshot was available at the time or this field was not recorded in the history. Do not treat an empty value as not involving sensitive data. Standard row-level authorization is not considered as involving sensitive data.</li>
         * </ul>
         */
        @NameInMap("ProtectedObjectInvolved")
        public Boolean protectedObjectInvolved;

        /**
         * <p>The snapshot of protected objects at the time of the current execution, including sensitive columns and protected rows. This field is empty when the audit has no disposition list. If a list exists but there are no protected objects, the Columns and Rows fields are empty arrays.</p>
         */
        @NameInMap("ProtectedObjects")
        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects protectedObjects;

        /**
         * <p>The query ID of the current execution.</p>
         * 
         * <strong>example:</strong>
         * <p>trace-10001</p>
         */
        @NameInMap("QueryId")
        public String queryId;

        /**
         * <p>The number of returned rows.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ReturnedRows")
        public Long returnedRows;

        /**
         * <p>The execution scenario. Valid values:</p>
         * <ul>
         * <li>AGENT_QUERY: The agent directly executes the SQL statement.</li>
         * <li>WORKFLOW_QUERY: The SQL statement is asynchronously executed through a workflow.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AGENT_QUERY</p>
         */
        @NameInMap("Scenario")
        public String scenario;

        /**
         * <p>The SQL type.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT</p>
         */
        @NameInMap("SqlType")
        public String sqlType;

        /**
         * <p>The execution start time. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01 00:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The workflow ID. This field may be empty in non-workflow scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>wf-10001</p>
         */
        @NameInMap("WorkflowId")
        public String workflowId;

        public static ListAgenticSqlExecutionHistoriesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAgenticSqlExecutionHistoriesResponseBodyData self = new ListAgenticSqlExecutionHistoriesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setActorId(String actorId) {
            this.actorId = actorId;
            return this;
        }
        public String getActorId() {
            return this.actorId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setActorName(String actorName) {
            this.actorName = actorName;
            return this;
        }
        public String getActorName() {
            return this.actorName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setActorType(String actorType) {
            this.actorType = actorType;
            return this;
        }
        public String getActorType() {
            return this.actorType;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setAffectedRows(Long affectedRows) {
            this.affectedRows = affectedRows;
            return this;
        }
        public Long getAffectedRows() {
            return this.affectedRows;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setAgentOwnerId(String agentOwnerId) {
            this.agentOwnerId = agentOwnerId;
            return this;
        }
        public String getAgentOwnerId() {
            return this.agentOwnerId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setApiId(String apiId) {
            this.apiId = apiId;
            return this;
        }
        public String getApiId() {
            return this.apiId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setApiName(String apiName) {
            this.apiName = apiName;
            return this;
        }
        public String getApiName() {
            return this.apiName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setCatalogUuid(String catalogUuid) {
            this.catalogUuid = catalogUuid;
            return this;
        }
        public String getCatalogUuid() {
            return this.catalogUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setClientIp(String clientIp) {
            this.clientIp = clientIp;
            return this;
        }
        public String getClientIp() {
            return this.clientIp;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setCost(Long cost) {
            this.cost = cost;
            return this;
        }
        public Long getCost() {
            return this.cost;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setDatabaseSearchName(String databaseSearchName) {
            this.databaseSearchName = databaseSearchName;
            return this;
        }
        public String getDatabaseSearchName() {
            return this.databaseSearchName;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setDatabaseUuid(String databaseUuid) {
            this.databaseUuid = databaseUuid;
            return this;
        }
        public String getDatabaseUuid() {
            return this.databaseUuid;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setExecutedSql(String executedSql) {
            this.executedSql = executedSql;
            return this;
        }
        public String getExecutedSql() {
            return this.executedSql;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setExecutionStatus(String executionStatus) {
            this.executionStatus = executionStatus;
            return this;
        }
        public String getExecutionStatus() {
            return this.executionStatus;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setOriginalSql(String originalSql) {
            this.originalSql = originalSql;
            return this;
        }
        public String getOriginalSql() {
            return this.originalSql;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setProtectedObjectInvolved(Boolean protectedObjectInvolved) {
            this.protectedObjectInvolved = protectedObjectInvolved;
            return this;
        }
        public Boolean getProtectedObjectInvolved() {
            return this.protectedObjectInvolved;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setProtectedObjects(ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects protectedObjects) {
            this.protectedObjects = protectedObjects;
            return this;
        }
        public ListAgenticSqlExecutionHistoriesResponseBodyDataProtectedObjects getProtectedObjects() {
            return this.protectedObjects;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setQueryId(String queryId) {
            this.queryId = queryId;
            return this;
        }
        public String getQueryId() {
            return this.queryId;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setReturnedRows(Long returnedRows) {
            this.returnedRows = returnedRows;
            return this;
        }
        public Long getReturnedRows() {
            return this.returnedRows;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setSqlType(String sqlType) {
            this.sqlType = sqlType;
            return this;
        }
        public String getSqlType() {
            return this.sqlType;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListAgenticSqlExecutionHistoriesResponseBodyData setWorkflowId(String workflowId) {
            this.workflowId = workflowId;
            return this;
        }
        public String getWorkflowId() {
            return this.workflowId;
        }

    }

}
