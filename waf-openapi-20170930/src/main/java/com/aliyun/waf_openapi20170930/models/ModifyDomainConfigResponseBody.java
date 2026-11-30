// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyDomainConfigResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyDomainConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainConfigResponseBody self = new ModifyDomainConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyDomainConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
