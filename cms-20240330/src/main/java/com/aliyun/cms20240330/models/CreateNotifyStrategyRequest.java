// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public NotifyStrategyForModify body;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNotifyStrategyRequest self = new CreateNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public CreateNotifyStrategyRequest setBody(NotifyStrategyForModify body) {
        this.body = body;
        return this;
    }
    public NotifyStrategyForModify getBody() {
        return this.body;
    }

    public CreateNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
