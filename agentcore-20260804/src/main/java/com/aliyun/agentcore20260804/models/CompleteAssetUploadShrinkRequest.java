// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteAssetUploadShrinkRequest extends TeaModel {
    /**
     * <p>Explicitly specifies the upload session returned by BeginAssetUpload to prevent delayed confirmations from affecting subsequent uploads.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static CompleteAssetUploadShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CompleteAssetUploadShrinkRequest self = new CompleteAssetUploadShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CompleteAssetUploadShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
