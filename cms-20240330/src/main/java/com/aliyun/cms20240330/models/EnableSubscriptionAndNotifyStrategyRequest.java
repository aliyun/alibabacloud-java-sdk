// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The name of the workspace where the policies to be enabled reside. The name can contain only letters, digits, underscores (<code>_</code>), and hyphens (<code>-</code>), and can be up to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static EnableSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableSubscriptionAndNotifyStrategyRequest self = new EnableSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public EnableSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
