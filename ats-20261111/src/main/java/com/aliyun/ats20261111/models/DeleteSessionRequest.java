// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class DeleteSessionRequest extends TeaModel {
    /**
     * <p>GetSession、ListSessions 或最近一次写入返回的 LifecycleETag（含双引号）。删除时必填。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;lifecycle-1&quot;</p>
     */
    @NameInMap("ExpectedLifecycleETag")
    public String expectedLifecycleETag;

    /**
     * <p>CreateSession 返回的 Data.SessionId。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>65b027f1-b896-4ca8-aabb-0c97be3592df</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    /**
     * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DeleteSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSessionRequest self = new DeleteSessionRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSessionRequest setExpectedLifecycleETag(String expectedLifecycleETag) {
        this.expectedLifecycleETag = expectedLifecycleETag;
        return this;
    }
    public String getExpectedLifecycleETag() {
        return this.expectedLifecycleETag;
    }

    public DeleteSessionRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public DeleteSessionRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
