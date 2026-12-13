// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class QueryShowRequest extends TeaModel {
    /**
     * <p>The ID of the PolarDB-X instance to query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pxc-bp1xxxxxxxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The database name. This parameter is required when Key is set to CREATE_DATABASE, CREATE_TABLE, TABLES, BROADCASTS, TABLEGROUP, TOPOLOGY, TABLE_INFO, TRANS, COLUMNAR_TRANS, METADATA_LOCK, DDL, DDL_RESULT, DDL_STATUS, or SEQUENCES. The name must be 1 to 64 characters in length and can contain letters, digits, underscores, and hyphens.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>Specifies whether to request extended results. Default value: <code>false</code>. For example, when querying <code>PROCESSLIST</code>, you can pass <code>true</code> to obtain the complete SQL text. This option requires support from the target kernel.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Full")
    public Boolean full;

    /**
     * <p>The query type. For the required conditions of the database name and table name, see the parameter descriptions of DatabaseName and TableName. For the SQL statements corresponding to each query type, see the QueryShow operation description.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLES</p>
     */
    @NameInMap("Key")
    public String key;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of rows to return per page. Valid values: 1 to 100. Default value: 20. When using Alibaba Cloud CLI to automatically obtain all paginated results, pass <code>--pager path=Data TotalCount=TotalNumber</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The table name. When Key is set to CREATE_TABLE, TOPOLOGY, TABLE_INFO, or METADATA_LOCK, both TableName and DatabaseName are required. Pass the original table name, which must be 1 to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("TableName")
    public String tableName;

    /**
     * <p>The global variable name, used only for <code>VARIABLES</code>. Pass the complete variable name of 1 to 64 characters for exact match. If omitted, all global variables are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>max_connections</p>
     */
    @NameInMap("VariableName")
    public String variableName;

    public static QueryShowRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryShowRequest self = new QueryShowRequest();
        return TeaModel.build(map, self);
    }

    public QueryShowRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public QueryShowRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public QueryShowRequest setFull(Boolean full) {
        this.full = full;
        return this;
    }
    public Boolean getFull() {
        return this.full;
    }

    public QueryShowRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public QueryShowRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public QueryShowRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryShowRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryShowRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public QueryShowRequest setVariableName(String variableName) {
        this.variableName = variableName;
        return this;
    }
    public String getVariableName() {
        return this.variableName;
    }

}
