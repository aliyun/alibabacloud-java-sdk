// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateMissionResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the update request. You can use this ID to track and troubleshoot the call.</p>
     * 
     * <strong>example:</strong>
     * <p>1A2B3C4D-5E6F-4A7B-8C9D-0A1B2C3D4E5F</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateMissionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateMissionResponseBody self = new UpdateMissionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateMissionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
