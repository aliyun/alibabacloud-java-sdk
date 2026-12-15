// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomCollaboratorSpec extends TeaModel {
    /**
     * <p>The unique alias of the invited participant in the Clean Room. The alias must match the regular expression [a-z][a-z0-9_]{0,63}, cannot be the same as the alias of the creator or other participants, and cannot be modified after creation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>partner_b</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>The ID of the Alibaba Cloud account of the invited collaborator. The value must be a positive integer and cannot be the same as the ID of the creator or other invited participants.</p>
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
