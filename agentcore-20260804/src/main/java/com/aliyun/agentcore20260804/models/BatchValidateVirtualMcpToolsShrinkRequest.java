// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchValidateVirtualMcpToolsShrinkRequest extends TeaModel {
    /**
     * <p>The batch validation request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static BatchValidateVirtualMcpToolsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchValidateVirtualMcpToolsShrinkRequest self = new BatchValidateVirtualMcpToolsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchValidateVirtualMcpToolsShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
