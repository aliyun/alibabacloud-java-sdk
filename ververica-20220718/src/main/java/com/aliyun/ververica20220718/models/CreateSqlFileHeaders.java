// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CreateSqlFileHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The workspace ID. You can view the ID by choosing More &gt; Workspace Details for the target workspace in the Realtime Compute console, or call the ListEditableNamespace operation to query the workspaces on which you have edit permissions. The returned parameter is WorkspaceId.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bda1c4a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateSqlFileHeaders build(java.util.Map<String, ?> map) throws Exception {
        CreateSqlFileHeaders self = new CreateSqlFileHeaders();
        return TeaModel.build(map, self);
    }

    public CreateSqlFileHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public CreateSqlFileHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
