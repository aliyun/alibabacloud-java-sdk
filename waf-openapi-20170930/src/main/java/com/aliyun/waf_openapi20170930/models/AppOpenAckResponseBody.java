// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class AppOpenAckResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    public static AppOpenAckResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AppOpenAckResponseBody self = new AppOpenAckResponseBody();
        return TeaModel.build(map, self);
    }

    public AppOpenAckResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
