// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateWorkspaceCrossAccountAcrConfigShrinkRequest extends TeaModel {
    /**
     * <p>Specify the new RAM pull role ARN and pass the impactToken obtained when the user confirms the list of associated agents. This credential must be provided even if the list is empty.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static UpdateWorkspaceCrossAccountAcrConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkspaceCrossAccountAcrConfigShrinkRequest self = new UpdateWorkspaceCrossAccountAcrConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateWorkspaceCrossAccountAcrConfigShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
