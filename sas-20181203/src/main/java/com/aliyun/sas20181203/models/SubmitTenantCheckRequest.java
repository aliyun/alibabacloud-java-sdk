// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitTenantCheckRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static SubmitTenantCheckRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitTenantCheckRequest self = new SubmitTenantCheckRequest();
        return TeaModel.build(map, self);
    }

    public SubmitTenantCheckRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
