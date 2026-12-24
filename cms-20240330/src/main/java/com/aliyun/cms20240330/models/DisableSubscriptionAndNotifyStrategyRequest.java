// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The identifier of the workspace to which the policies to be disabled belong. The identifier can be up to 64 characters in length and can contain letters, digits, underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DisableSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableSubscriptionAndNotifyStrategyRequest self = new DisableSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public DisableSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
