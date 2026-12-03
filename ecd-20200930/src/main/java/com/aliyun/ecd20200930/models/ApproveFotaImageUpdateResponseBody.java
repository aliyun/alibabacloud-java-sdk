// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveFotaImageUpdateResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ApproveFotaImageUpdateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ApproveFotaImageUpdateResponseBody self = new ApproveFotaImageUpdateResponseBody();
        return TeaModel.build(map, self);
    }

    public ApproveFotaImageUpdateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
