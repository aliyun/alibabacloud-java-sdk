// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDataSourceTablesResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PagingInfo")
    public ListDataSourceTablesResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID. You can use the ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0000-ABCD-EFG****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDataSourceTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataSourceTablesResponseBody self = new ListDataSourceTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataSourceTablesResponseBody setPagingInfo(ListDataSourceTablesResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListDataSourceTablesResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListDataSourceTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDataSourceTablesResponseBodyPagingInfoDataSourceTables extends TeaModel {
        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_database_1</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <p>The schema name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_schema_1</p>
         */
        @NameInMap("Schema")
        public String schema;

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_table_1</p>
         */
        @NameInMap("Table")
        public String table;

        public static ListDataSourceTablesResponseBodyPagingInfoDataSourceTables build(java.util.Map<String, ?> map) throws Exception {
            ListDataSourceTablesResponseBodyPagingInfoDataSourceTables self = new ListDataSourceTablesResponseBodyPagingInfoDataSourceTables();
            return TeaModel.build(map, self);
        }

        public ListDataSourceTablesResponseBodyPagingInfoDataSourceTables setDatabase(String database) {
            this.database = database;
            return this;
        }
        public String getDatabase() {
            return this.database;
        }

        public ListDataSourceTablesResponseBodyPagingInfoDataSourceTables setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public ListDataSourceTablesResponseBodyPagingInfoDataSourceTables setTable(String table) {
            this.table = table;
            return this;
        }
        public String getTable() {
            return this.table;
        }

    }

    public static class ListDataSourceTablesResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The list of tables in the data source.</p>
         */
        @NameInMap("DataSourceTables")
        public java.util.List<ListDataSourceTablesResponseBodyPagingInfoDataSourceTables> dataSourceTables;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries. Some data source types do not return the total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListDataSourceTablesResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDataSourceTablesResponseBodyPagingInfo self = new ListDataSourceTablesResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListDataSourceTablesResponseBodyPagingInfo setDataSourceTables(java.util.List<ListDataSourceTablesResponseBodyPagingInfoDataSourceTables> dataSourceTables) {
            this.dataSourceTables = dataSourceTables;
            return this;
        }
        public java.util.List<ListDataSourceTablesResponseBodyPagingInfoDataSourceTables> getDataSourceTables() {
            return this.dataSourceTables;
        }

        public ListDataSourceTablesResponseBodyPagingInfo setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListDataSourceTablesResponseBodyPagingInfo setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListDataSourceTablesResponseBodyPagingInfo setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
