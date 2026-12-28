// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteSubscriptionAndNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The UUID of the subscription and notification policy to be deleted. The policy must belong to the workspace specified by <code>workspace</code>. The value cannot be empty, can be up to 64 characters in length, and can contain only letters, digits, underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e7a1c9b26d3f4e859ab137cdf60e4d22</p>
     */
    @NameInMap("uuid")
    public String uuid;

    /**
     * <p>The identifier of the workspace to which the policy to be deleted belongs. The value can be up to 64 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DeleteSubscriptionAndNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSubscriptionAndNotifyStrategyRequest self = new DeleteSubscriptionAndNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSubscriptionAndNotifyStrategyRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public DeleteSubscriptionAndNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
