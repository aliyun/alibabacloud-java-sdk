// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7d0c0a2e-3b41-4f86-9c12-5a67b8d290e3</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The created subscription and notification policy.</p>
     */
    @NameInMap("subscriptionAndNotifyStrategy")
    public SubscriptionAndNotifyStrategyForModify subscriptionAndNotifyStrategy;

    public static CreateSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSubscriptionAndNotifyStrategyResponseBody self = new CreateSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSubscriptionAndNotifyStrategyResponseBody setSubscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForModify subscriptionAndNotifyStrategy) {
        this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
        return this;
    }
    public SubscriptionAndNotifyStrategyForModify getSubscriptionAndNotifyStrategy() {
        return this.subscriptionAndNotifyStrategy;
    }

}
