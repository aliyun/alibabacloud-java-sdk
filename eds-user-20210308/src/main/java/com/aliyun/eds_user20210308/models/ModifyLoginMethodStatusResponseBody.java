// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyLoginMethodStatusResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyLoginMethodStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyLoginMethodStatusResponseBody self = new ModifyLoginMethodStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyLoginMethodStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
