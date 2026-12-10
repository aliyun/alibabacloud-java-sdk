// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetWorkspaceRequest extends TeaModel {
    /**
     * <p>是否向云端重新核验运行环境状态。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RefreshRuntime")
    public Boolean refreshRuntime;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetWorkspaceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceRequest self = new GetWorkspaceRequest();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceRequest setRefreshRuntime(Boolean refreshRuntime) {
        this.refreshRuntime = refreshRuntime;
        return this;
    }
    public Boolean getRefreshRuntime() {
        return this.refreshRuntime;
    }

    public GetWorkspaceRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
