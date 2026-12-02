// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksShrinkRequest extends TeaModel {
    /**
     * <p>同一资产内最多 100 条。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static UpdateChunksShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunksShrinkRequest self = new UpdateChunksShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateChunksShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
