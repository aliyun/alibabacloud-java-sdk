// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetSubscriptionAndNotifyStrategyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>1A2B3C4D-5E6F-4A7B-8C9D-0E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The details of the subscription and notification policy, including the basic information of the policy and the associated subscription and notification configurations.</p>
     */
    @NameInMap("subscriptionAndNotifyStrategy")
    public SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy;

    public static GetSubscriptionAndNotifyStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSubscriptionAndNotifyStrategyResponseBody self = new GetSubscriptionAndNotifyStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSubscriptionAndNotifyStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSubscriptionAndNotifyStrategyResponseBody setSubscriptionAndNotifyStrategy(SubscriptionAndNotifyStrategyForView subscriptionAndNotifyStrategy) {
        this.subscriptionAndNotifyStrategy = subscriptionAndNotifyStrategy;
        return this;
    }
    public SubscriptionAndNotifyStrategyForView getSubscriptionAndNotifyStrategy() {
        return this.subscriptionAndNotifyStrategy;
    }

}
