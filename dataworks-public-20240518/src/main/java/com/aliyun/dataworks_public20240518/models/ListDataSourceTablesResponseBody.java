// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDataSourceTablesResponseBody extends TeaModel {
    @NameInMap("PagingInfo")
    public ListDataSourceTablesResponseBodyPagingInfo pagingInfo;

    /**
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
         * <strong>example:</strong>
         * <p>test_database_1</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <strong>example:</strong>
         * <p>test_schema_1</p>
         */
        @NameInMap("Schema")
        public String schema;

        /**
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
        @NameInMap("DataSourceTables")
        public java.util.List<ListDataSourceTablesResponseBodyPagingInfoDataSourceTables> dataSourceTables;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Long pageNumber;

        /**
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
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
