// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class BatchGetDataSourceTablesRequest extends TeaModel {
    /**
     * <p>The ID of the data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>144544</p>
     */
    @NameInMap("DataSourceId")
    public Long dataSourceId;

    /**
     * <p>The ID of the DataWorks workspace. You can click the wrench icon in the upper-right corner of the page to go to the workspace management page and view the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The unique identifier of the resource group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Serverless_res_group_123456789012345_9876543210****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The table query conditions. Some data source types such as MySQL, Hologres, and MaxCompute support batch queries, with a maximum of 100 tables per batch. Some data source types support only single-table queries.</p>
     */
    @NameInMap("Tables")
    public java.util.List<BatchGetDataSourceTablesRequestTables> tables;

    public static BatchGetDataSourceTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetDataSourceTablesRequest self = new BatchGetDataSourceTablesRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetDataSourceTablesRequest setDataSourceId(Long dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public Long getDataSourceId() {
        return this.dataSourceId;
    }

    public BatchGetDataSourceTablesRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public BatchGetDataSourceTablesRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public BatchGetDataSourceTablesRequest setTables(java.util.List<BatchGetDataSourceTablesRequestTables> tables) {
        this.tables = tables;
        return this;
    }
    public java.util.List<BatchGetDataSourceTablesRequestTables> getTables() {
        return this.tables;
    }

    public static class BatchGetDataSourceTablesRequestTables extends TeaModel {
        /**
         * <p>The name of the database. Exact match.</p>
         * 
         * <strong>example:</strong>
         * <p>test_db_1</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <p>The name of the schema. Exact match.</p>
         * 
         * <strong>example:</strong>
         * <p>test_schema_1</p>
         */
        @NameInMap("Schema")
        public String schema;

        /**
         * <p>The name of the table. Exact match.</p>
         * 
         * <strong>example:</strong>
         * <p>test_table_1</p>
         */
        @NameInMap("Table")
        public String table;

        public static BatchGetDataSourceTablesRequestTables build(java.util.Map<String, ?> map) throws Exception {
            BatchGetDataSourceTablesRequestTables self = new BatchGetDataSourceTablesRequestTables();
            return TeaModel.build(map, self);
        }

        public BatchGetDataSourceTablesRequestTables setDatabase(String database) {
            this.database = database;
            return this;
        }
        public String getDatabase() {
            return this.database;
        }

        public BatchGetDataSourceTablesRequestTables setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public BatchGetDataSourceTablesRequestTables setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

}
