// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class TestModelProviderConnectionResponseBody extends TeaModel {
    /**
     * <p>The request ID for this connection test.</p>
     * 
     * <strong>example:</strong>
     * <p>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static TestModelProviderConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TestModelProviderConnectionResponseBody self = new TestModelProviderConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public TestModelProviderConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
