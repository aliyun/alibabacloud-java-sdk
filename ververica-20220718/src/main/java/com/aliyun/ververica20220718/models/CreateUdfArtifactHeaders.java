// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CreateUdfArtifactHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The workspace ID. You can view the ID by choosing More &gt; Workspace Details for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the projects on which you have edit permissions (the returned WorkspaceId).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bd5d90a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateUdfArtifactHeaders build(java.util.Map<String, ?> map) throws Exception {
        CreateUdfArtifactHeaders self = new CreateUdfArtifactHeaders();
        return TeaModel.build(map, self);
    }

    public CreateUdfArtifactHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public CreateUdfArtifactHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
