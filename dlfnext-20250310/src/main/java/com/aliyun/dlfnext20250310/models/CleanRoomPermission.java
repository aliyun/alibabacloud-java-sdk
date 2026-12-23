// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomPermission extends TeaModel {
    /**
     * <p>调用方所属账号内的 RAM 用户或 RAM 角色 ARN，格式为 acs:ram::<accountId>:user/<userName> 或 acs:ram::<accountId>:role/<roleName>。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:user/analyst</p>
     */
    @NameInMap("principal")
    public String principal;

    /**
     * <p>授予该主体的空间级权限，取值：BROWSE_CLEAN_ROOM（只读查看空间、资产、分析与运行记录）、EXECUTE_CLEAN_ROOM_TASK（可发起运行并隐含查看权限）、NONE（撤销权限，仅在设置权限时使用）。</p>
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
