// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetNotifyStrategyRequest extends TeaModel {
    /**
     * <p>The name of the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetNotifyStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNotifyStrategyRequest self = new GetNotifyStrategyRequest();
        return TeaModel.build(map, self);
    }

    public GetNotifyStrategyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
