// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomPermission extends TeaModel {
    /**
     * <p>The ARN of the RAM user or RAM role in the caller&quot;s account. The format is acs:ram::<accountId>:user/<userName> or acs:ram::<accountId>:role/<roleName>.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:user/analyst</p>
     */
    @NameInMap("principal")
    public String principal;

    /**
     * <p>The workspace-level permissions granted to the principal. Valid values:</p>
     * <ul>
     * <li>BROWSE_CLEAN_ROOM: Grants read-only access to view the workspace, assets, analysis, and execution records.</li>
     * <li>EXECUTE_CLEAN_ROOM_TASK: Grants permission to initiate executions, which implicitly includes view permissions.</li>
     * <li>NONE: Revokes permissions. This value is used only when setting permissions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EXECUTE_CLEAN_ROOM_TASK</p>
     */
    @NameInMap("privilege")
    public String privilege;

    public static CleanRoomPermission build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomPermission self = new CleanRoomPermission();
        return TeaModel.build(map, self);
    }

    public CleanRoomPermission setPrincipal(String principal) {
        this.principal = principal;
        return this;
    }
    public String getPrincipal() {
        return this.principal;
    }

    public CleanRoomPermission setPrivilege(String privilege) {
        this.privilege = privilege;
        return this;
    }
    public String getPrivilege() {
        return this.privilege;
    }

}
