// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsGroupCreateResponseBody extends TeaModel {
    /**
     * <p>A common parameter. The ID of the request is unique for each request. Use this ID to troubleshoot and locate issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A07E3902-B92E-44A6-B6C5-6AA111111****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OnsGroupCreateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OnsGroupCreateResponseBody self = new OnsGroupCreateResponseBody();
        return TeaModel.build(map, self);
    }

    public OnsGroupCreateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
