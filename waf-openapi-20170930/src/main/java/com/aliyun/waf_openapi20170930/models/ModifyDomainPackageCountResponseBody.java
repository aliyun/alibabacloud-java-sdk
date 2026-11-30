// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyDomainPackageCountResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyDomainPackageCountResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainPackageCountResponseBody self = new ModifyDomainPackageCountResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyDomainPackageCountResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
