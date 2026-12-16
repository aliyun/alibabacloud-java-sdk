// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OpenTrialPackageResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OpenTrialPackageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OpenTrialPackageResponseBody self = new OpenTrialPackageResponseBody();
        return TeaModel.build(map, self);
    }

    public OpenTrialPackageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
