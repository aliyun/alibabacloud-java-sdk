// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetOpaClusterBaseLineListRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetOpaClusterBaseLineListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOpaClusterBaseLineListRequest self = new GetOpaClusterBaseLineListRequest();
        return TeaModel.build(map, self);
    }

    public GetOpaClusterBaseLineListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
