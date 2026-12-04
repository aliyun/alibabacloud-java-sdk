// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTenantUserRequest extends TeaModel {
    /**
     * <p>The ID of the user account in the MaxCompute tenant.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100931896542****</p>
     */
    @NameInMap("accountId")
    public String accountId;

    public static GetTenantUserRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTenantUserRequest self = new GetTenantUserRequest();
        return TeaModel.build(map, self);
    }

    public GetTenantUserRequest setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }
    public String getAccountId() {
        return this.accountId;
    }

}
