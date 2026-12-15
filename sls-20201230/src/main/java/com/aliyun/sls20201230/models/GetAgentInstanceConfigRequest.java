// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetAgentInstanceConfigRequest extends TeaModel {
    /**
     * <p>The process-level configuration ownership.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;workspace&quot;: &quot;test-workspace&quot;,
     *     &quot;service&quot;: &quot;test-service&quot;
     * }</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    public static GetAgentInstanceConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentInstanceConfigRequest self = new GetAgentInstanceConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentInstanceConfigRequest setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

}
