// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteAgentInstanceConfigShrinkRequest extends TeaModel {
    /**
     * <p>The ownership of the process-level configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;workspace&quot;: &quot;test-workspace&quot;,
     *     &quot;service&quot;: &quot;test-service&quot;
     * }</p>
     */
    @NameInMap("attributes")
    public String attributesShrink;

    public static DeleteAgentInstanceConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentInstanceConfigShrinkRequest self = new DeleteAgentInstanceConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAgentInstanceConfigShrinkRequest setAttributesShrink(String attributesShrink) {
        this.attributesShrink = attributesShrink;
        return this;
    }
    public String getAttributesShrink() {
        return this.attributesShrink;
    }

}
