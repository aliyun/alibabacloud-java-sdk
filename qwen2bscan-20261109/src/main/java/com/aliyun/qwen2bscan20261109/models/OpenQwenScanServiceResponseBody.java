// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwen2bscan20261109.models;

import com.aliyun.tea.*;

public class OpenQwenScanServiceResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>b1e2c3d4-5f6a-4789-90ab-1234567890cd</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static OpenQwenScanServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OpenQwenScanServiceResponseBody self = new OpenQwenScanServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public OpenQwenScanServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
