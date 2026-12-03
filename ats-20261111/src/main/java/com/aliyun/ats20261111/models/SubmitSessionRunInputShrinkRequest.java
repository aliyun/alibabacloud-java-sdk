// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class SubmitSessionRunInputShrinkRequest extends TeaModel {
    /**
     * <p>每条新补充使用新的不透明字符串，1–160 字符，首尾无空白。同一次补充重试时沿用原值，支持 msg-UUID。含 U+0000–U+001F、U+007F 控制字符或会触发脱敏的凭证内容时返回 InvalidParameter。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-9f151528-79cc-48d6-9ea3-004fb2437235</p>
     */
    @NameInMap("InputId")
    public String inputId;

    /**
     * <p>最多 10 项。每项传 KnowledgeBaseId，另从 FileId 或 DirectoryPath 中恰选一项。</p>
     */
    @NameInMap("KnowledgeRefs")
    public String knowledgeRefsShrink;

    /**
     * <p>本次补充消息，只传用户输入的 Text。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Message")
    public String messageShrink;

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

    public static SubmitSessionRunInputShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitSessionRunInputShrinkRequest self = new SubmitSessionRunInputShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SubmitSessionRunInputShrinkRequest setInputId(String inputId) {
        this.inputId = inputId;
        return this;
    }
    public String getInputId() {
        return this.inputId;
    }

    public SubmitSessionRunInputShrinkRequest setKnowledgeRefsShrink(String knowledgeRefsShrink) {
        this.knowledgeRefsShrink = knowledgeRefsShrink;
        return this;
    }
    public String getKnowledgeRefsShrink() {
        return this.knowledgeRefsShrink;
    }

    public SubmitSessionRunInputShrinkRequest setMessageShrink(String messageShrink) {
        this.messageShrink = messageShrink;
        return this;
    }
    public String getMessageShrink() {
        return this.messageShrink;
    }

    public SubmitSessionRunInputShrinkRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public SubmitSessionRunInputShrinkRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public SubmitSessionRunInputShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
