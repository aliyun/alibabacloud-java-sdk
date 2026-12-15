// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class Permission extends TeaModel {
    /**
     * <p>The access type.</p>
     * 
     * <strong>example:</strong>
     * <p>DROP</p>
     */
    @NameInMap("access")
    public String access;

    /**
     * <p>The column masking transformation rules mapped by column name. The key is the column name, and the value is the corresponding masking transformation configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;phone&quot;: {
     *     &quot;expression&quot;: &quot;CONCAT(&quot;<em><strong>-</strong>-</em>***&quot;)&quot;
     *   }
     * }</p>
     */
    @NameInMap("columnMasking")
    public java.util.Map<String, ColumnMask> columnMasking;

    /**
     * <p>The custom columns.</p>
     */
    @NameInMap("columns")
    public PermissionColumns columns;

    /**
     * <p>The database name.</p>
     * 
     * <strong>example:</strong>
     * <p>database_name</p>
     */
    @NameInMap("database")
    public String database;

    /**
     * <p>The expiration time.</p>
     * 
     * <strong>example:</strong>
     * <p>1762398431157</p>
     */
    @NameInMap("expireTime")
    public String expireTime;

    /**
     * <p>The function name.</p>
     * 
     * <strong>example:</strong>
     * <p>function_name</p>
     */
    @NameInMap("function")
    public String function;

    /**
     * <p>The user resource descriptor.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:user/user_name</p>
     */
    @NameInMap("principal")
    public String principal;

    /**
     * <p>The permission resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>CATALOG</p>
     */
    @NameInMap("resourceType")
    public String resourceType;

    /**
     * <p>The row filter.</p>
     */
    @NameInMap("rowFilter")
    public RowFilter rowFilter;

    /**
     * <p>The table name.</p>
     * 
     * <strong>example:</strong>
     * <p>table_name</p>
     */
    @NameInMap("table")
    public String table;

    /**
     * <p>The view name.</p>
     * 
     * <strong>example:</strong>
     * <p>view_name</p>
     */
    @NameInMap("view")
    public String view;

    public static Permission build(java.util.Map<String, ?> map) throws Exception {
        Permission self = new Permission();
        return TeaModel.build(map, self);
    }

    public Permission setAccess(String access) {
        this.access = access;
        return this;
    }
    public String getAccess() {
        return this.access;
    }

    public Permission setColumnMasking(java.util.Map<String, ColumnMask> columnMasking) {
        this.columnMasking = columnMasking;
        return this;
    }
    public java.util.Map<String, ColumnMask> getColumnMasking() {
        return this.columnMasking;
    }

    public Permission setColumns(PermissionColumns columns) {
        this.columns = columns;
        return this;
    }
    public PermissionColumns getColumns() {
        return this.columns;
    }

    public Permission setDatabase(String database) {
        this.database = database;
        return this;
    }
    public String getDatabase() {
        return this.database;
    }

    public Permission setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public String getExpireTime() {
        return this.expireTime;
    }

    public Permission setFunction(String function) {
        this.function = function;
        return this;
    }
    public String getFunction() {
        return this.function;
    }

    public Permission setPrincipal(String principal) {
        this.principal = principal;
        return this;
    }
    public String getPrincipal() {
        return this.principal;
    }

    public Permission setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public Permission setRowFilter(RowFilter rowFilter) {
        this.rowFilter = rowFilter;
        return this;
    }
    public RowFilter getRowFilter() {
        return this.rowFilter;
    }

    public Permission setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

    public Permission setView(String view) {
        this.view = view;
        return this;
    }
    public String getView() {
        return this.view;
    }

    public static class PermissionColumns extends TeaModel {
        /**
         * <p>The list of included column names.</p>
         */
        @NameInMap("columnNames")
        public java.util.List<String> columnNames;

        /**
         * <p>The list of excluded column names.</p>
         */
        @NameInMap("excludedColumnNames")
        public java.util.List<String> excludedColumnNames;

        public static PermissionColumns build(java.util.Map<String, ?> map) throws Exception {
            PermissionColumns self = new PermissionColumns();
            return TeaModel.build(map, self);
        }

        public PermissionColumns setColumnNames(java.util.List<String> columnNames) {
            this.columnNames = columnNames;
            return this;
        }
        public java.util.List<String> getColumnNames() {
            return this.columnNames;
        }

        public PermissionColumns setExcludedColumnNames(java.util.List<String> excludedColumnNames) {
            this.excludedColumnNames = excludedColumnNames;
            return this;
        }
        public java.util.List<String> getExcludedColumnNames() {
            return this.excludedColumnNames;
        }

    }

}
