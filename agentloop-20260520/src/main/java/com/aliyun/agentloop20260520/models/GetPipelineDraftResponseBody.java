// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetPipelineDraftResponseBody extends TeaModel {
    /**
     * <p>The creation time of the draft in UTC RFC 3339 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-10T02:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The unique identifier of the draft. For published snapshots, use published:<pipelineName>.</p>
     * 
     * <strong>example:</strong>
     * <p>published:my-pipeline</p>
     */
    @NameInMap("draftId")
    public String draftId;

    /**
     * <p>The draft type. DRAFT indicates an unpublished draft, and PUBLISHED indicates a published snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("draftType")
    public String draftType;

    /**
     * <p>The full JSON content of the draft, which is used to restore the editing state.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;version&quot;:1,&quot;taskId&quot;:&quot;task-uuid-1&quot;,&quot;scope&quot;:{&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;agentSpaceName&quot;:&quot;my-agent-space&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;},&quot;rowModel&quot;:&quot;trace&quot;,&quot;fieldRecords&quot;:{},&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
     */
    @NameInMap("payload")
    public Object payload;

    /**
     * <p>The name of the associated pipeline. An empty string is returned for newly created drafts.</p>
     * 
     * <strong>example:</strong>
     * <p>my-pipeline</p>
     */
    @NameInMap("pipelineName")
    public String pipelineName;

    /**
     * <p>The request ID used to trace the call.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F60-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The lightweight JSON summary used to display the draft, which includes information such as the source, number of fields, and time.</p>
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

    public static GetPipelineDraftResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPipelineDraftResponseBody self = new GetPipelineDraftResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPipelineDraftResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetPipelineDraftResponseBody setDraftId(String draftId) {
        this.draftId = draftId;
        return this;
    }
    public String getDraftId() {
        return this.draftId;
    }

    public GetPipelineDraftResponseBody setDraftType(String draftType) {
        this.draftType = draftType;
        return this;
    }
    public String getDraftType() {
        return this.draftType;
    }

    public GetPipelineDraftResponseBody setPayload(Object payload) {
        this.payload = payload;
        return this;
    }
    public Object getPayload() {
        return this.payload;
    }

    public GetPipelineDraftResponseBody setPipelineName(String pipelineName) {
        this.pipelineName = pipelineName;
        return this;
    }
    public String getPipelineName() {
        return this.pipelineName;
    }

    public GetPipelineDraftResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPipelineDraftResponseBody setSummary(Object summary) {
        this.summary = summary;
        return this;
    }
    public Object getSummary() {
        return this.summary;
    }

    public GetPipelineDraftResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
