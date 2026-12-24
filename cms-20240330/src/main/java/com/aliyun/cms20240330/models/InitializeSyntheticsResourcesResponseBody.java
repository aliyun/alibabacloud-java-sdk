// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitializeSyntheticsResourcesResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7C3A016E-2C2D-4A15-8539-18CDE7634A5B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static InitializeSyntheticsResourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InitializeSyntheticsResourcesResponseBody self = new InitializeSyntheticsResourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public InitializeSyntheticsResourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
