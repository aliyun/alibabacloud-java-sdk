// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardMaterialResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-1234-1234-123456789abc</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateStoryboardMaterialResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardMaterialResponseBody self = new UpdateStoryboardMaterialResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardMaterialResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
