// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class GetDwsEventSubscriptionRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>asub_7c8b6e4f574c40acb1be73580cb29041</p>
     */
    @NameInMap("subscriptionId")
    public String subscriptionId;

    public static GetDwsEventSubscriptionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDwsEventSubscriptionRequest self = new GetDwsEventSubscriptionRequest();
        return TeaModel.build(map, self);
    }

    public GetDwsEventSubscriptionRequest setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

}
