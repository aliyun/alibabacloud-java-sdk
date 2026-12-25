// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListCategoryMountedTablesResponseBody extends TeaModel {
    /**
     * <p>The list of mounted tables under the directory, including the current mount path.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListCategoryMountedTablesResponseBodyData> data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of tables that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListCategoryMountedTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCategoryMountedTablesResponseBody self = new ListCategoryMountedTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCategoryMountedTablesResponseBody setData(java.util.List<ListCategoryMountedTablesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListCategoryMountedTablesResponseBodyData> getData() {
        return this.data;
    }

    public ListCategoryMountedTablesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListCategoryMountedTablesResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListCategoryMountedTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCategoryMountedTablesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListCategoryMountedTablesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListCategoryMountedTablesResponseBodyData extends TeaModel {
        /**
         * <p>The depth of the current mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CategoryDepth")
        public Integer categoryDepth;

        /**
         * <p>The ID of the current mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>FC-0F46B2A2E4FA22AF</p>
         */
        @NameInMap("CategoryId")
        public Long categoryId;

        /**
         * <p>The name of the current mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample category</p>
         */
        @NameInMap("CategoryName")
        public String categoryName;

        /**
         * <p>The full path from the root of the directory tree to the current mount directory, such as CTO Line/Supply Chain/Inventory Management.</p>
         * 
         * <strong>example:</strong>
         * <p>CTO/Data</p>
         */
        @NameInMap("CategoryPath")
        public String categoryPath;

        /**
         * <p>The database ID.</p>
         * 
         * <strong>example:</strong>
         * <p>29697XXX</p>
         */
        @NameInMap("DbId")
        public Integer dbId;

        /**
         * <p>The database name.</p>
         * 
         * <strong>example:</strong>
         * <p>fruit_shop</p>
         */
        @NameInMap("DbName")
        public String dbName;

        /**
         * <p>The table description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>291XXX</p>
         */
        @NameInMap("InstanceId")
        public Integer instanceId;

        /**
         * <p>The instance alias.</p>
         * 
         * <strong>example:</strong>
         * <p>ros-fvt-pre-821ce</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The schema name.</p>
         * 
         * <strong>example:</strong>
         * <p>as_task_engine</p>
         */
        @NameInMap("SchemaName")
        public String schemaName;

        /**
         * <p>The table ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1760934XXX</p>
         */
        @NameInMap("TableId")
        public Long tableId;

        /**
         * <p>The table name.</p>
         * 
         * <strong>example:</strong>
         * <p>tab_add_teacher_record</p>
         */
        @NameInMap("TableName")
        public String tableName;

        public static ListCategoryMountedTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCategoryMountedTablesResponseBodyData self = new ListCategoryMountedTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCategoryMountedTablesResponseBodyData setCategoryDepth(Integer categoryDepth) {
            this.categoryDepth = categoryDepth;
            return this;
        }
        public Integer getCategoryDepth() {
            return this.categoryDepth;
        }

        public ListCategoryMountedTablesResponseBodyData setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }
        public Long getCategoryId() {
            return this.categoryId;
        }

        public ListCategoryMountedTablesResponseBodyData setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

        public ListCategoryMountedTablesResponseBodyData setCategoryPath(String categoryPath) {
            this.categoryPath = categoryPath;
            return this;
        }
        public String getCategoryPath() {
            return this.categoryPath;
        }

        public ListCategoryMountedTablesResponseBodyData setDbId(Integer dbId) {
            this.dbId = dbId;
            return this;
        }
        public Integer getDbId() {
            return this.dbId;
        }

        public ListCategoryMountedTablesResponseBodyData setDbName(String dbName) {
            this.dbName = dbName;
            return this;
        }
        public String getDbName() {
            return this.dbName;
        }

        public ListCategoryMountedTablesResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListCategoryMountedTablesResponseBodyData setInstanceId(Integer instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public Integer getInstanceId() {
            return this.instanceId;
        }

        public ListCategoryMountedTablesResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListCategoryMountedTablesResponseBodyData setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public ListCategoryMountedTablesResponseBodyData setTableId(Long tableId) {
            this.tableId = tableId;
            return this;
        }
        public Long getTableId() {
            return this.tableId;
        }

        public ListCategoryMountedTablesResponseBodyData setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

}
