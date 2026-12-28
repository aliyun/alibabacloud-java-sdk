// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The identifier of the workspace to which the notification policy to be deleted belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>test-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DeleteNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteNotifyStrategyRequest self = new DeleteNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
