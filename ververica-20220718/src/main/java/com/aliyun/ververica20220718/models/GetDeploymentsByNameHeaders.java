// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetDeploymentsByNameHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The workspace ID. You can view the ID by choosing <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the projects on which you have edit permissions. The returned parameter is WorkspaceId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bd5d90a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetDeploymentsByNameHeaders build(java.util.Map<String, ?> map) throws Exception {
        GetDeploymentsByNameHeaders self = new GetDeploymentsByNameHeaders();
        return TeaModel.build(map, self);
    }

    public GetDeploymentsByNameHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public GetDeploymentsByNameHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
