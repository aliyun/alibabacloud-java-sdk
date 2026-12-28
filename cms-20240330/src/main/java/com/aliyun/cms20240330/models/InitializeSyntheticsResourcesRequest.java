// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitializeSyntheticsResourcesRequest extends TeaModel {
    /**
     * <p>The name of the CloudMonitor 2.0 workspace where you want to initialize the synthetic monitoring resources.</p>
     * 
     * <strong>example:</strong>
     * <p>synthetics-demo-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    /**
     * <p>The ID of the Alibaba Cloud region where the destination workspace resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("workspaceRegion")
    public String workspaceRegion;

    public static InitializeSyntheticsResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        InitializeSyntheticsResourcesRequest self = new InitializeSyntheticsResourcesRequest();
        return TeaModel.build(map, self);
    }

    public InitializeSyntheticsResourcesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public InitializeSyntheticsResourcesRequest setWorkspaceRegion(String workspaceRegion) {
        this.workspaceRegion = workspaceRegion;
        return this;
    }
    public String getWorkspaceRegion() {
        return this.workspaceRegion;
    }

}
