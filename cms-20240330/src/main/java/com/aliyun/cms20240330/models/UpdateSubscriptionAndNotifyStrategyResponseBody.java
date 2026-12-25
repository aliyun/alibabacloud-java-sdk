// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3F81A2C7-0D6E-5B24-8A93-71B6C20E419F</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The updated subscription and notification policy.</p>
     */
    @NameInMap("subscriptionAndNotifyStrategy")
    public SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy;

    public static UpdateSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSubscriptionAndNotifyStrategyResponseBody self = new UpdateSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateSubscriptionAndNotifyStrategyResponseBody setSubscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy) {
        this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
        return this;
    }
    public SubscriptionAndNotifyStrategyForView getSubscriptionAndNotifyStrategy() {
        return this.subscriptionAndNotifyStrategy;
    }

}
