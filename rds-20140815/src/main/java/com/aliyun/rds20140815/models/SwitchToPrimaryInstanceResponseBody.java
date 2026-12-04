// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class SwitchToPrimaryInstanceResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>7A41C147-C8D0-4DAE-A1A2-17EBCD60DFA1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SwitchToPrimaryInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SwitchToPrimaryInstanceResponseBody self = new SwitchToPrimaryInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public SwitchToPrimaryInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
