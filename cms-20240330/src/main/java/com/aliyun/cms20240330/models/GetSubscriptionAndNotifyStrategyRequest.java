// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The ID of the subscription and notification policy to be queried, which corresponds to the <code>uuid</code> field of the policy object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b13a24657c2e4f30a9c85a60d2e4f173</p>
     */
    @NameInMap("uuid")
    public String uuid;

    /**
     * <p>The identifier of the workspace where the policy resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-1</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSubscriptionAndNotifyStrategyRequest self = new GetSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public GetSubscriptionAndNotifyStrategyRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public GetSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
