// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAuthVersionStatisticRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetAuthVersionStatisticRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAuthVersionStatisticRequest self = new GetAuthVersionStatisticRequest();
        return TeaModel.build(map, self);
    }

    public GetAuthVersionStatisticRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
