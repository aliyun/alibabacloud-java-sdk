// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>a5197a2c-3b8e-41d6-9f2c-6a907f34b528</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the enable operation was successful. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The ID of the subscription and notification policy enabled in this request, which is the same as the <code>uuid</code> in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>4f9c63bd08da4ec4b6ee1df0a9b7c152</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static EnableSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableSubscriptionAndNotifyStrategyResponseBody self = new EnableSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EnableSubscriptionAndNotifyStrategyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public EnableSubscriptionAndNotifyStrategyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
