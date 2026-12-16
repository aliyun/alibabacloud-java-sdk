// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyModuleConfigResponseBody extends TeaModel {
    @NameInMap("FailedCount")
    public Integer failedCount;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("SuccessCount")
    public Integer successCount;

    public static ModifyModuleConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyModuleConfigResponseBody self = new ModifyModuleConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyModuleConfigResponseBody setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }
    public Integer getFailedCount() {
        return this.failedCount;
    }

    public ModifyModuleConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ModifyModuleConfigResponseBody setSuccessCount(Integer successCount) {
        this.successCount = successCount;
        return this;
    }
    public Integer getSuccessCount() {
        return this.successCount;
    }

}
