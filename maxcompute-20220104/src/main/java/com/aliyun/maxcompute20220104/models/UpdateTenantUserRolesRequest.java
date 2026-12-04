// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateTenantUserRolesRequest extends TeaModel {
    /**
     * <p>The user account ID in the MaxCompute tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>100931896542****</p>
     */
    @NameInMap("accountId")
    public String accountId;

    /**
     * <p>The list of tenant role names to be granted to the user.</p>
     */
    @NameInMap("grant")
    public java.util.List<String> grant;

    /**
     * <p>The list of tenant role names to be revoked from the user.</p>
     */
    @NameInMap("revoke")
    public java.util.List<String> revoke;

    public static UpdateTenantUserRolesRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTenantUserRolesRequest self = new UpdateTenantUserRolesRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTenantUserRolesRequest setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }
    public String getAccountId() {
        return this.accountId;
    }

    public UpdateTenantUserRolesRequest setGrant(java.util.List<String> grant) {
        this.grant = grant;
        return this;
    }
    public java.util.List<String> getGrant() {
        return this.grant;
    }

    public UpdateTenantUserRolesRequest setRevoke(java.util.List<String> revoke) {
        this.revoke = revoke;
        return this;
    }
    public java.util.List<String> getRevoke() {
        return this.revoke;
    }

}
