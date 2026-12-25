// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The update content of the subscription and notification policy. The uuid field specifies the target policy, and the version field is used to verify the policy version. You can specify the basic information, subscription configuration, or notification configuration to be modified.</p>
     */
    @NameInMap("body")
    public SubscriptionAndNotifyStrategyForModify body;

    /**
     * <p>The identifier of the workspace to which the subscription and notification policy to be updated belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSubscriptionAndNotifyStrategyRequest self = new UpdateSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSubscriptionAndNotifyStrategyRequest setBody(SubscriptionAndNotifyStrategyForModify body) {
        this.body = body;
        return this;
    }
    public SubscriptionAndNotifyStrategyForModify getBody() {
        return this.body;
    }

    public UpdateSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
