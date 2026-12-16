// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class UpdateStoryboardShotResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1804C-1325-5722-A8BE-0E44218B2719</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateStoryboardShotResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateStoryboardShotResponseBody self = new UpdateStoryboardShotResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateStoryboardShotResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
