// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class StartIdcProbeScanRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static StartIdcProbeScanRequest build(java.util.Map<String, ?> map) throws Exception {
        StartIdcProbeScanRequest self = new StartIdcProbeScanRequest();
        return TeaModel.build(map, self);
    }

    public StartIdcProbeScanRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
