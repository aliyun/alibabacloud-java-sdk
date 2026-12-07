// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateWorkspaceCrossAccountAcrConfigShrinkRequest extends TeaModel {
    /**
     * <p>Specifies the ACR Enterprise instance ID and RAM pull role ARN of the account that owns the image for shared use in the current workspace.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static CreateWorkspaceCrossAccountAcrConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceCrossAccountAcrConfigShrinkRequest self = new CreateWorkspaceCrossAccountAcrConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceCrossAccountAcrConfigShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
