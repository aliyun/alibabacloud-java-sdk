// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class BatchGetDataSourceTablesResponseBody extends TeaModel {
    /**
     * <p>The list of tables in the data source.</p>
     */
    @NameInMap("DataSourceTables")
    public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTables> dataSourceTables;

    /**
     * <p>The ID of the request. You can use the ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>E6F0DBDD-5AD****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static BatchGetDataSourceTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchGetDataSourceTablesResponseBody self = new BatchGetDataSourceTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchGetDataSourceTablesResponseBody setDataSourceTables(java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTables> dataSourceTables) {
        this.dataSourceTables = dataSourceTables;
        return this;
    }
    public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTables> getDataSourceTables() {
        return this.dataSourceTables;
    }

    public BatchGetDataSourceTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns extends TeaModel {
        /**
         * <p>The comment of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>unique id</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The data type of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>bigint</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Indicates whether the column is nullable.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Nullable")
        public Boolean nullable;

        /**
         * <p>Indicates whether the column is a partition key column. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("PartitionKey")
        public Boolean partitionKey;

        /**
         * <p>Indicates whether the column is a primary key column. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PrimaryKey")
        public Boolean primaryKey;

        public static BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns build(java.util.Map<String, ?> map) throws Exception {
            BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns self = new BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns();
            return TeaModel.build(map, self);
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setNullable(Boolean nullable) {
            this.nullable = nullable;
            return this;
        }
        public Boolean getNullable() {
            return this.nullable;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setPartitionKey(Boolean partitionKey) {
            this.partitionKey = partitionKey;
            return this;
        }
        public Boolean getPartitionKey() {
            return this.partitionKey;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns setPrimaryKey(Boolean primaryKey) {
            this.primaryKey = primaryKey;
            return this;
        }
        public Boolean getPrimaryKey() {
            return this.primaryKey;
        }

    }

    public static class BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties extends TeaModel {
        /**
         * <p>The name of the property.</p>
         * 
         * <strong>example:</strong>
         * <p>key1</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the property.</p>
         * 
         * <strong>example:</strong>
         * <p>value1</p>
         */
        @NameInMap("Value")
        public String value;

        public static BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties build(java.util.Map<String, ?> map) throws Exception {
            BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties self = new BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties();
            return TeaModel.build(map, self);
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class BatchGetDataSourceTablesResponseBodyDataSourceTables extends TeaModel {
        /**
         * <p>The column information.</p>
         */
        @NameInMap("Columns")
        public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns> columns;

        /**
         * <p>The comment of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>table for testing</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test_db_1</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <p>Indicates whether the table exists. Valid values:</p>
         * <ul>
         * <li>true: The table exists.</li>
         * <li>false: The table does not exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Exist")
        public String exist;

        /**
         * <p>The properties of the table.</p>
         */
        @NameInMap("Properties")
        public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties> properties;

        /**
         * <p>The name of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>test_schema_1</p>
         */
        @NameInMap("Schema")
        public String schema;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>test_table_1</p>
         */
        @NameInMap("Table")
        public String table;

        public static BatchGetDataSourceTablesResponseBodyDataSourceTables build(java.util.Map<String, ?> map) throws Exception {
            BatchGetDataSourceTablesResponseBodyDataSourceTables self = new BatchGetDataSourceTablesResponseBodyDataSourceTables();
            return TeaModel.build(map, self);
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setColumns(java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns> columns) {
            this.columns = columns;
            return this;
        }
        public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesColumns> getColumns() {
            return this.columns;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setDatabase(String database) {
            this.database = database;
            return this;
        }
        public String getDatabase() {
            return this.database;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setExist(String exist) {
            this.exist = exist;
            return this;
        }
        public String getExist() {
            return this.exist;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setProperties(java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.List<BatchGetDataSourceTablesResponseBodyDataSourceTablesProperties> getProperties() {
            return this.properties;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public BatchGetDataSourceTablesResponseBodyDataSourceTables setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

}
