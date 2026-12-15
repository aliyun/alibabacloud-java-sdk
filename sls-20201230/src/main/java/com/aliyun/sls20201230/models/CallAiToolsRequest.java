// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CallAiToolsRequest extends TeaModel {
    /**
     * <p>The tool parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;durationMs&quot;: 386.5,
     *     &quot;modelCalls&quot;: 2,
     *     &quot;relevanceValidation&quot;: &quot;semantic&quot;,
     *     &quot;candidateCount&quot;: 1,
     *     &quot;filtering&quot;: {
     *         &quot;model_not_relevant&quot;: 0
     *     }
     * }</p>
     */
    @NameInMap("params")
    public java.util.Map<String, String> params;

    /**
     * <p>The target region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The name of the tool. This parameter is required. It is used to identify and reference the tool and must be unique within the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>elevator-timeline-tools</p>
     */
    @NameInMap("toolName")
    public String toolName;

    public static CallAiToolsRequest build(java.util.Map<String, ?> map) throws Exception {
        CallAiToolsRequest self = new CallAiToolsRequest();
        return TeaModel.build(map, self);
    }

    public CallAiToolsRequest setParams(java.util.Map<String, String> params) {
        this.params = params;
        return this;
    }
    public java.util.Map<String, String> getParams() {
        return this.params;
    }

    public CallAiToolsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CallAiToolsRequest setToolName(String toolName) {
        this.toolName = toolName;
        return this;
    }
    public String getToolName() {
        return this.toolName;
    }

}
