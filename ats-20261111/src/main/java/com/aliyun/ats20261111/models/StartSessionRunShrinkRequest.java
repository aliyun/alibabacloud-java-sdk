// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class StartSessionRunShrinkRequest extends TeaModel {
    /**
     * <p>与 Resume 恰选一项，携带用户本轮的新问题。</p>
     */
    @NameInMap("Message")
    public String messageShrink;

    /**
     * <p>本轮使用的工作空间资源引用，可省略。已解析的文档或图片使用 KnowledgeRefs。</p>
     */
    @NameInMap("Resources")
    public String resourcesShrink;

    /**
     * <p>与 Message 恰选一项，依据 GetSession 或 STATE_SNAPSHOT 的 PendingInterrupt 回复，使用新的 RunId。</p>
     */
    @NameInMap("Resume")
    public String resumeShrink;

    /**
     * <p>调用方为一轮生成并保存的 UUID。按该轮查询、取消或重试时复用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>51c15571-98e4-432f-879a-b9a6dd7af590</p>
     */
    @NameInMap("RunId")
    public String runId;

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

    public static StartSessionRunShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        StartSessionRunShrinkRequest self = new StartSessionRunShrinkRequest();
        return TeaModel.build(map, self);
    }

    public StartSessionRunShrinkRequest setMessageShrink(String messageShrink) {
        this.messageShrink = messageShrink;
        return this;
    }
    public String getMessageShrink() {
        return this.messageShrink;
    }

    public StartSessionRunShrinkRequest setResourcesShrink(String resourcesShrink) {
        this.resourcesShrink = resourcesShrink;
        return this;
    }
    public String getResourcesShrink() {
        return this.resourcesShrink;
    }

    public StartSessionRunShrinkRequest setResumeShrink(String resumeShrink) {
        this.resumeShrink = resumeShrink;
        return this;
    }
    public String getResumeShrink() {
        return this.resumeShrink;
    }

    public StartSessionRunShrinkRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public StartSessionRunShrinkRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public StartSessionRunShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
