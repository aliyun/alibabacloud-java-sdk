// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyWafSwitchResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyWafSwitchResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyWafSwitchResponseBody self = new ModifyWafSwitchResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyWafSwitchResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
