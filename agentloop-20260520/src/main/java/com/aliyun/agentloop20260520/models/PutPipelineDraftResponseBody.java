// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class PutPipelineDraftResponseBody extends TeaModel {
    /**
     * <p>The creation time of the draft in UTC RFC 3339 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-10T02:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The draft ID after saving. For published snapshots, the value is published:<pipelineName>.</p>
     * 
     * <strong>example:</strong>
     * <p>published:my-pipeline</p>
     */
    @NameInMap("draftId")
    public String draftId;

    /**
     * <p>The draft type after saving. DRAFT indicates an unpublished draft, and PUBLISHED indicates a published snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("draftType")
    public String draftType;

    /**
     * <p>The full JSON content of the draft after saving, used to restore the editing state.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;version&quot;:1,&quot;taskId&quot;:&quot;task-uuid-1&quot;,&quot;scope&quot;:{&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;agentSpaceName&quot;:&quot;my-agent-space&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;},&quot;rowModel&quot;:&quot;trace&quot;,&quot;fieldRecords&quot;:{},&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
     */
    @NameInMap("payload")
    public Object payload;

    /**
     * <p>The associated pipeline name. An empty string is returned for newly created drafts.</p>
     * 
     * <strong>example:</strong>
     * <p>my-pipeline</p>
     */
    @NameInMap("pipelineName")
    public String pipelineName;

    /**
     * <p>The request ID used to trace this call.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F60-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The lightweight JSON summary after saving, used for list display.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
     */
    @NameInMap("summary")
    public Object summary;

    /**
     * <p>The time when the draft was last saved in UTC RFC 3339 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-10T02:05:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static PutPipelineDraftResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PutPipelineDraftResponseBody self = new PutPipelineDraftResponseBody();
        return TeaModel.build(map, self);
    }

    public PutPipelineDraftResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public PutPipelineDraftResponseBody setDraftId(String draftId) {
        this.draftId = draftId;
        return this;
    }
    public String getDraftId() {
        return this.draftId;
    }

    public PutPipelineDraftResponseBody setDraftType(String draftType) {
        this.draftType = draftType;
        return this;
    }
    public String getDraftType() {
        return this.draftType;
    }

    public PutPipelineDraftResponseBody setPayload(Object payload) {
        this.payload = payload;
        return this;
    }
    public Object getPayload() {
        return this.payload;
    }

    public PutPipelineDraftResponseBody setPipelineName(String pipelineName) {
        this.pipelineName = pipelineName;
        return this;
    }
    public String getPipelineName() {
        return this.pipelineName;
    }

    public PutPipelineDraftResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PutPipelineDraftResponseBody setSummary(Object summary) {
        this.summary = summary;
        return this;
    }
    public Object getSummary() {
        return this.summary;
    }

    public PutPipelineDraftResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
