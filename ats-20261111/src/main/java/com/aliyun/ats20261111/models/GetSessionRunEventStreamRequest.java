// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetSessionRunEventStreamRequest extends TeaModel {
    /**
     * <p>最后成功消费的数据帧 Sequence。省略或 &quot;-1&quot; 表示从本轮开头读。仅接受 &quot;-1&quot; 或无前导零的非负十进制整数字符串，最大 9007199254740991。序号属于会话，严格返回该轮中大于游标的公开帧。游标早于本轮时从本轮首帧读，超过 RequestedRun.LastSequence 时返回 InvalidParameter。请求的历史已超出保留范围时返回 EventCursorExpired，请用 GetSession 恢复。</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("AfterSequence")
    public String afterSequence;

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

    public static GetSessionRunEventStreamRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSessionRunEventStreamRequest self = new GetSessionRunEventStreamRequest();
        return TeaModel.build(map, self);
    }

    public GetSessionRunEventStreamRequest setAfterSequence(String afterSequence) {
        this.afterSequence = afterSequence;
        return this;
    }
    public String getAfterSequence() {
        return this.afterSequence;
    }

    public GetSessionRunEventStreamRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public GetSessionRunEventStreamRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public GetSessionRunEventStreamRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
