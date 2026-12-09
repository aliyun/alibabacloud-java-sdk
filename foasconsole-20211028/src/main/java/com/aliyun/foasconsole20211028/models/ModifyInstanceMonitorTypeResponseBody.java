// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyInstanceMonitorTypeResponseBody extends TeaModel {
    /**
     * <p>The request ID for updating the monitoring type.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-4718-9012-1234567890AB</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-4718-9012-1234567890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static ModifyInstanceMonitorTypeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceMonitorTypeResponseBody self = new ModifyInstanceMonitorTypeResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceMonitorTypeResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public ModifyInstanceMonitorTypeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ModifyInstanceMonitorTypeResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

}
