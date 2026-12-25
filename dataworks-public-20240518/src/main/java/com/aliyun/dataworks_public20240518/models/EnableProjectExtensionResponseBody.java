// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class EnableProjectExtensionResponseBody extends TeaModel {
    /**
     * <p>The request ID of the operation. This operation does not return the extension list. You can call ListEnabledExtensionsForProject to verify the result.</p>
     * 
     * <strong>example:</strong>
     * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE823</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static EnableProjectExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableProjectExtensionResponseBody self = new EnableProjectExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableProjectExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
