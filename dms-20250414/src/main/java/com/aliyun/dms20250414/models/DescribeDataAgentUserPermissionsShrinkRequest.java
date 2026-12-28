// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class DescribeDataAgentUserPermissionsShrinkRequest extends TeaModel {
    /**
     * <p>The query scope specified by database and table pairs. If not specified, the entire workspace is queried. You can specify up to 1,000 database and table pairs, and the total number of table names across all pairs cannot exceed 1,000.</p>
     */
    @NameInMap("DatabaseScopes")
    public String databaseScopesShrink;

    /**
     * <p>The UID of the account to query or the principal identifier of the role, up to 128 characters in length. Example account identifier: <code>209074723538726xxx</code>. Example role identifier: <code>209074723538726xxx:rolexxx</code>. Full name rules override role wildcard rules.</p>
     * 
     * <strong>example:</strong>
     * <p>209074723538726xxx:rolexxx</p>
     */
    @NameInMap("UserKey")
    public String userKey;

    /**
     * <p>The public workspace ID. The maximum length is 64 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>b5pvepooxfvcowb9gnpwfxxx</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DescribeDataAgentUserPermissionsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataAgentUserPermissionsShrinkRequest self = new DescribeDataAgentUserPermissionsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDataAgentUserPermissionsShrinkRequest setDatabaseScopesShrink(String databaseScopesShrink) {
        this.databaseScopesShrink = databaseScopesShrink;
        return this;
    }
    public String getDatabaseScopesShrink() {
        return this.databaseScopesShrink;
    }

    public DescribeDataAgentUserPermissionsShrinkRequest setUserKey(String userKey) {
        this.userKey = userKey;
        return this;
    }
    public String getUserKey() {
        return this.userKey;
    }

    public DescribeDataAgentUserPermissionsShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
