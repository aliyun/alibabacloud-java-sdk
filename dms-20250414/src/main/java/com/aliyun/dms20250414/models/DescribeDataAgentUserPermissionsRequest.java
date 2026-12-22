// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DescribeDataAgentUserPermissionsRequest extends TeaModel {
    /**
     * <p>The query scopes specified by database and table pairs. If this parameter is not specified, the entire workspace is queried. You can specify up to 1,000 database and table scopes, and the total number of table names across all scopes cannot exceed 1,000.</p>
     */
    @NameInMap("DatabaseScopes")
    public java.util.List<DescribeDataAgentUserPermissionsRequestDatabaseScopes> databaseScopes;

    /**
     * <p>The UID of the account to be queried or the principal identifier of the role. The maximum length is 128 characters. Account identifier example: <code>209074723538726xxx</code>. Role identifier example: <code>209074723538726xxx:rolexxx</code>. Full name rules override role wildcard rules.</p>
     * 
     * <strong>example:</strong>
     * <p>209074723538726xxx:rolexxx</p>
     */
    @NameInMap("UserKey")
    public String userKey;

    /**
     * <p>The ID of the public workspace. The maximum length is 64 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>b5pvepooxfvcowb9gnpwfxxx</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DescribeDataAgentUserPermissionsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataAgentUserPermissionsRequest self = new DescribeDataAgentUserPermissionsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDataAgentUserPermissionsRequest setDatabaseScopes(java.util.List<DescribeDataAgentUserPermissionsRequestDatabaseScopes> databaseScopes) {
        this.databaseScopes = databaseScopes;
        return this;
    }
    public java.util.List<DescribeDataAgentUserPermissionsRequestDatabaseScopes> getDatabaseScopes() {
        return this.databaseScopes;
    }

    public DescribeDataAgentUserPermissionsRequest setUserKey(String userKey) {
        this.userKey = userKey;
        return this;
    }
    public String getUserKey() {
        return this.userKey;
    }

    public DescribeDataAgentUserPermissionsRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class DescribeDataAgentUserPermissionsRequestDatabaseScopes extends TeaModel {
        /**
         * <p>The database identifier for this query scope. Wildcard <code>*</code> is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("DatabaseKey")
        public String databaseKey;

        /**
         * <p>The list of table names to query permissions for in this database. Wildcard <code>*</code> is supported. If this parameter is empty, tables are not filtered by name.</p>
         */
        @NameInMap("TableNames")
        public java.util.List<String> tableNames;

        public static DescribeDataAgentUserPermissionsRequestDatabaseScopes build(java.util.Map<String, ?> map) throws Exception {
            DescribeDataAgentUserPermissionsRequestDatabaseScopes self = new DescribeDataAgentUserPermissionsRequestDatabaseScopes();
            return TeaModel.build(map, self);
        }

        public DescribeDataAgentUserPermissionsRequestDatabaseScopes setDatabaseKey(String databaseKey) {
            this.databaseKey = databaseKey;
            return this;
        }
        public String getDatabaseKey() {
            return this.databaseKey;
        }

        public DescribeDataAgentUserPermissionsRequestDatabaseScopes setTableNames(java.util.List<String> tableNames) {
            this.tableNames = tableNames;
            return this;
        }
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

    }

}
