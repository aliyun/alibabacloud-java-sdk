// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomCollaboratorSpec extends TeaModel {
    /**
     * <p>被邀请方在 Clean Room 中的唯一别名，匹配 [a-z][a-z0-9_]{0,63}，不能与创建者或其他参与方重复，创建后不可修改。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>partner_b</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>被邀请协作方的阿里云主账号 ID，须为正整数，不能与创建者或其他被邀请方重复。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9876543210987654</p>
     */
    @NameInMap("tenantId")
    public Long tenantId;

    public static CleanRoomCollaboratorSpec build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomCollaboratorSpec self = new CleanRoomCollaboratorSpec();
        return TeaModel.build(map, self);
    }

    public CleanRoomCollaboratorSpec setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public CleanRoomCollaboratorSpec setTenantId(Long tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public Long getTenantId() {
        return this.tenantId;
    }

}
