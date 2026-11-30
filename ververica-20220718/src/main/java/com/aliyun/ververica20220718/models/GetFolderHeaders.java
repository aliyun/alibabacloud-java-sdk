// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetFolderHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The workspace ID. You can view the ID by clicking <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute console, or call the ListEditableNamespace operation to query project workspaces where you have edit permissions. The returned parameter is WorkspaceId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bda1c4a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetFolderHeaders build(java.util.Map<String, ?> map) throws Exception {
        GetFolderHeaders self = new GetFolderHeaders();
        return TeaModel.build(map, self);
    }

    public GetFolderHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public GetFolderHeaders setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
