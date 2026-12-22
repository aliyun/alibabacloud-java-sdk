// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DescribeDataAgentUserPermissionsResponseBody extends TeaModel {
    /**
     * <p>The computed data permissions of the user, including the default data access policy, table permissions, and row and column permissions.</p>
     */
    @NameInMap("Data")
    public DescribeDataAgentUserPermissionsResponseBodyData data;

    /**
     * <p>The returned status code. A value of Success indicates success, and other values indicate errors.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Specified parameter is not valid.</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>E0D2-*****-A63B6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values: true and false.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeDataAgentUserPermissionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataAgentUserPermissionsResponseBody self = new DescribeDataAgentUserPermissionsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDataAgentUserPermissionsResponseBody setData(DescribeDataAgentUserPermissionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeDataAgentUserPermissionsResponseBodyData getData() {
        return this.data;
    }

    public DescribeDataAgentUserPermissionsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeDataAgentUserPermissionsResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public DescribeDataAgentUserPermissionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDataAgentUserPermissionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions extends TeaModel {
        /**
         * <p>The list of column names that are allowed to be accessed in this row and column permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
         */
        @NameInMap("AllowedColumns")
        public java.util.List<String> allowedColumns;

        /**
         * <p>The database identifier for this row and column permission. Wildcard <code>*</code> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DatabaseKey")
        public String databaseKey;

        /**
         * <p>The list of column names that are denied access in this row and column permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
         */
        @NameInMap("DeniedColumns")
        public java.util.List<String> deniedColumns;

        /**
         * <p>The row filter condition for this row and column permission. For example, <code>month=\&quot;b\&quot;</code> indicates filtering by the month field. An empty value indicates that no row filtering is performed.</p>
         * 
         * <strong>example:</strong>
         * <p>month=&quot;b&quot;</p>
         */
        @NameInMap("RowFilter")
        public String rowFilter;

        /**
         * <p>The table name for this row and column permission. Wildcard <code>*</code> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("TableName")
        public String tableName;

        public static DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions build(java.util.Map<String, ?> map) throws Exception {
            DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions self = new DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions();
            return TeaModel.build(map, self);
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions setAllowedColumns(java.util.List<String> allowedColumns) {
            this.allowedColumns = allowedColumns;
            return this;
        }
        public java.util.List<String> getAllowedColumns() {
            return this.allowedColumns;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions setDatabaseKey(String databaseKey) {
            this.databaseKey = databaseKey;
            return this;
        }
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions setDeniedColumns(java.util.List<String> deniedColumns) {
            this.deniedColumns = deniedColumns;
            return this;
        }
        public java.util.List<String> getDeniedColumns() {
            return this.deniedColumns;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions setRowFilter(String rowFilter) {
            this.rowFilter = rowFilter;
            return this;
        }
        public String getRowFilter() {
            return this.rowFilter;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions extends TeaModel {
        /**
         * <p>The list of table names that are allowed to be accessed in this database permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
         */
        @NameInMap("AllowedTables")
        public java.util.List<String> allowedTables;

        /**
         * <p>The database identifier for this table permission. Wildcard <code>*</code> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DatabaseKey")
        public String databaseKey;

        /**
         * <p>The list of table names that are denied access in this database permission record. Wildcard <code>*</code> is supported. An empty value indicates that this list is not configured.</p>
         */
        @NameInMap("DeniedTables")
        public java.util.List<String> deniedTables;

        public static DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions build(java.util.Map<String, ?> map) throws Exception {
            DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions self = new DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions();
            return TeaModel.build(map, self);
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions setAllowedTables(java.util.List<String> allowedTables) {
            this.allowedTables = allowedTables;
            return this;
        }
        public java.util.List<String> getAllowedTables() {
            return this.allowedTables;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions setDatabaseKey(String databaseKey) {
            this.databaseKey = databaseKey;
            return this;
        }
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        public DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions setDeniedTables(java.util.List<String> deniedTables) {
            this.deniedTables = deniedTables;
            return this;
        }
        public java.util.List<String> getDeniedTables() {
            return this.deniedTables;
        }

    }

    public static class DescribeDataAgentUserPermissionsResponseBodyData extends TeaModel {
        /**
         * <p>The default data access policy. Valid values: DENY and ALLOW. This policy is used only when the database has no explicit table permission records.</p>
         * 
         * <strong>example:</strong>
         * <p>DENY</p>
         */
        @NameInMap("DataPermissionDefaultPolicy")
        public String dataPermissionDefaultPolicy;

        /**
         * <p>The list of row and column permissions organized by database and table. If a column matches both allow and deny rules, the deny rule takes precedence.</p>
         */
        @NameInMap("RowColumnPermissions")
        public java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions> rowColumnPermissions;

        /**
         * <p>The list of table permissions organized by database. If a table matches both allow and deny rules, the deny rule takes precedence.</p>
         */
        @NameInMap("TablePermissions")
        public java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions> tablePermissions;

        public static DescribeDataAgentUserPermissionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeDataAgentUserPermissionsResponseBodyData self = new DescribeDataAgentUserPermissionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeDataAgentUserPermissionsResponseBodyData setDataPermissionDefaultPolicy(String dataPermissionDefaultPolicy) {
            this.dataPermissionDefaultPolicy = dataPermissionDefaultPolicy;
            return this;
        }
        public String getDataPermissionDefaultPolicy() {
            return this.dataPermissionDefaultPolicy;
        }

        public DescribeDataAgentUserPermissionsResponseBodyData setRowColumnPermissions(java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions> rowColumnPermissions) {
            this.rowColumnPermissions = rowColumnPermissions;
            return this;
        }
        public java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataRowColumnPermissions> getRowColumnPermissions() {
            return this.rowColumnPermissions;
        }

        public DescribeDataAgentUserPermissionsResponseBodyData setTablePermissions(java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions> tablePermissions) {
            this.tablePermissions = tablePermissions;
            return this;
        }
        public java.util.List<DescribeDataAgentUserPermissionsResponseBodyDataTablePermissions> getTablePermissions() {
            return this.tablePermissions;
        }

    }

}
