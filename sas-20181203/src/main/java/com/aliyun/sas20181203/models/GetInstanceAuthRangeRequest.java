// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetInstanceAuthRangeRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetInstanceAuthRangeRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInstanceAuthRangeRequest self = new GetInstanceAuthRangeRequest();
        return TeaModel.build(map, self);
    }

    public GetInstanceAuthRangeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
