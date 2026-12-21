// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateDataAssetResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the API request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-12AB-34CD-56EF-7890ABCDEF12</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDataAssetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAssetResponseBody self = new CreateDataAssetResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDataAssetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
