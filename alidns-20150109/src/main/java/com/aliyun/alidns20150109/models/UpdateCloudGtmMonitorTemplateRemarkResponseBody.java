// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateCloudGtmMonitorTemplateRemarkResponseBody extends TeaModel {
    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6856BCF6-11D6-4D7E-AC53-FD579933522B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation to modify the remark of the health check template was successful. Valid values:</p>
     * <ul>
     * <li><p>true: The operation succeeded.</p>
     * </li>
     * <li><p>false: The operation failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateCloudGtmMonitorTemplateRemarkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateCloudGtmMonitorTemplateRemarkResponseBody self = new UpdateCloudGtmMonitorTemplateRemarkResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateCloudGtmMonitorTemplateRemarkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateCloudGtmMonitorTemplateRemarkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
