// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The JSON configuration for creating the subscription and notification policy. <code>notifyStrategy</code> is used to configure the notification policy, and <code>subscription</code> is used to configure the associated primary subscription.</p>
     */
    @NameInMap("body")
    public SubscriptionAndNotifyStrategyForModify body;

    /**
     * <p>The identifier of the workspace where the subscription and notification policy is to be created. Only letters, digits, underscores (<code>_</code>), and hyphens (<code>-</code>) are supported. The maximum length is 64 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSubscriptionAndNotifyStrategyRequest self = new CreateSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public CreateSubscriptionAndNotifyStrategyRequest setBody(SubscriptionAndNotifyStrategyForModify body) {
        this.body = body;
        return this;
    }
    public SubscriptionAndNotifyStrategyForModify getBody() {
        return this.body;
    }

    public CreateSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
