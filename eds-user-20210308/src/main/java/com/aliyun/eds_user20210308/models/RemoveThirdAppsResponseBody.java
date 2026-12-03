// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveThirdAppsResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the third-party application is successfully deleted.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static RemoveThirdAppsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveThirdAppsResponseBody self = new RemoveThirdAppsResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveThirdAppsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RemoveThirdAppsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
