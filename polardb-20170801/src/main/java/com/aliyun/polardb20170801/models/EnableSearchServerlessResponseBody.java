// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class EnableSearchServerlessResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. This identifier is used to locate the request and is not a background task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5E71541A-6007-4DCC-A38A-F872C31FEB45</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static EnableSearchServerlessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableSearchServerlessResponseBody self = new EnableSearchServerlessResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableSearchServerlessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
