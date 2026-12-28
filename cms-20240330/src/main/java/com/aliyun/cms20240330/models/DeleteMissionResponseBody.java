// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteMissionResponseBody extends TeaModel {
    /**
     * <p>The ID of the request. You can use this ID to troubleshoot API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>48B7D2CA-315F-4C2D-A786-9E3AB4CDE5F1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteMissionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteMissionResponseBody self = new DeleteMissionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteMissionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
