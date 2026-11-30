// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ModifyCloudDriveServiceResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A09E3A5F-2EEF-5FEA-ADFD-E166933653F1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ModifyCloudDriveServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyCloudDriveServiceResponseBody self = new ModifyCloudDriveServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyCloudDriveServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
