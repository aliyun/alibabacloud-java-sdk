// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>The UUID of the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>12312-31-23-123-1-23123</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0CEC5375-C554-562B-A65F-*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DisableNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableNotifyStrategyResponseBody self = new DisableNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableNotifyStrategyResponseBody setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public DisableNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
