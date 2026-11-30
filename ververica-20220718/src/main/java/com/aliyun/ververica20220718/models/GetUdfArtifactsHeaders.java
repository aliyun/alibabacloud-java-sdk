// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetUdfArtifactsHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The workspace ID. You can view the ID by choosing <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the project workspaces on which you have edit permissions (the returned WorkspaceId).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>710d6a64d8c34d</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetUdfArtifactsHeaders build(java.util.Map<String, ?> map) throws Exception {
        GetUdfArtifactsHeaders self = new GetUdfArtifactsHeaders();
        return TeaModel.build(map, self);
    }

    public GetUdfArtifactsHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public GetUdfArtifactsHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
