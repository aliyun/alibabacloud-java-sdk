// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class PutPipelineDraftRequest extends TeaModel {
    /**
     * <p>The draft type. DRAFT indicates an unpublished draft, and PUBLISHED indicates a published snapshot. If omitted, the default value is DRAFT.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("draftType")
    public String draftType;

    /**
     * <p>The full JSON content of the draft used to restore the editing state. Maximum size: 2 MiB.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;version&quot;:1,&quot;taskId&quot;:&quot;task-uuid-1&quot;,&quot;scope&quot;:{&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;agentSpaceName&quot;:&quot;my-agent-space&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;},&quot;rowModel&quot;:&quot;trace&quot;,&quot;fieldRecords&quot;:{},&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
     */
    @NameInMap("payload")
    public Object payload;

    /**
     * <p>The associated pipeline name. This parameter is required for PUBLISHED and must be omitted or left as an empty string for DRAFT.</p>
     * 
     * <strong>example:</strong>
     * <p>my-pipeline</p>
     */
    @NameInMap("pipelineName")
    public String pipelineName;

    /**
     * <p>The optional JSON summary used to display information such as the source and field count. Maximum size: 16 KiB. If omitted, the server extracts it from the full content.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
     */
    @NameInMap("summary")
    public Object summary;

    public static PutPipelineDraftRequest build(java.util.Map<String, ?> map) throws Exception {
        PutPipelineDraftRequest self = new PutPipelineDraftRequest();
        return TeaModel.build(map, self);
    }

    public PutPipelineDraftRequest setDraftType(String draftType) {
        this.draftType = draftType;
        return this;
    }
    public String getDraftType() {
        return this.draftType;
    }

    public PutPipelineDraftRequest setPayload(Object payload) {
        this.payload = payload;
        return this;
    }
    public Object getPayload() {
        return this.payload;
    }

    public PutPipelineDraftRequest setPipelineName(String pipelineName) {
        this.pipelineName = pipelineName;
        return this;
    }
    public String getPipelineName() {
        return this.pipelineName;
    }

    public PutPipelineDraftRequest setSummary(Object summary) {
        this.summary = summary;
        return this;
    }
    public Object getSummary() {
        return this.summary;
    }

}
