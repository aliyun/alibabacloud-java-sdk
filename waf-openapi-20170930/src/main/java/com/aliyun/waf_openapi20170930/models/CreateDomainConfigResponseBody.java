// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class CreateDomainConfigResponseBody extends TeaModel {
    @NameInMap("Cname")
    public String cname;

    @NameInMap("RequestId")
    public String requestId;

    public static CreateDomainConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDomainConfigResponseBody self = new CreateDomainConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDomainConfigResponseBody setCname(String cname) {
        this.cname = cname;
        return this;
    }
    public String getCname() {
        return this.cname;
    }

    public CreateDomainConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
