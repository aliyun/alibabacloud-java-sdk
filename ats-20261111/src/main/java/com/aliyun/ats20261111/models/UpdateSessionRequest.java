// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class UpdateSessionRequest extends TeaModel {
    /**
     * <p>true 归档，false 取消归档。与 Title 恰选一项，须携带 ExpectedLifecycleETag。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Archived")
    public Boolean archived;

    /**
     * <p>GetSession、ListSessions 或最近一次写入返回的 LifecycleETag（含双引号）。传 Archived 时必填，仅改 Title 时省略。</p>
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
     * <p>新标题，1–40 个可读字符，与 Archived 恰选一项。</p>
     * 
     * <strong>example:</strong>
     * <p>登录回归</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static UpdateSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionRequest self = new UpdateSessionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSessionRequest setArchived(Boolean archived) {
        this.archived = archived;
        return this;
    }
    public Boolean getArchived() {
        return this.archived;
    }

    public UpdateSessionRequest setExpectedLifecycleETag(String expectedLifecycleETag) {
        this.expectedLifecycleETag = expectedLifecycleETag;
        return this;
    }
    public String getExpectedLifecycleETag() {
        return this.expectedLifecycleETag;
    }

    public UpdateSessionRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public UpdateSessionRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public UpdateSessionRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
