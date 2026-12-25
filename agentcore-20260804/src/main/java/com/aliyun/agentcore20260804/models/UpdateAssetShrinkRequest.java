// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateAssetShrinkRequest extends TeaModel {
    /**
     * <p>At least one of the following fields must be provided: name, enabled, metadata, or chunkConfiguration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static UpdateAssetShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAssetShrinkRequest self = new UpdateAssetShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAssetShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
