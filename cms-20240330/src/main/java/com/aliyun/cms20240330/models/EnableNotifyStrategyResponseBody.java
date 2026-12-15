// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>The UUID of the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>12312-31-23-123-1-23123</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0CEC5375-C554-562B-A65F-***</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static EnableNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableNotifyStrategyResponseBody self = new EnableNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableNotifyStrategyResponseBody setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public EnableNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
