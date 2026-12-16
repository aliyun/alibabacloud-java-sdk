// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadShrinkRequest extends TeaModel {
    /**
     * <p>The original document information. You must use the same asset ID, file size, and checksum as those used when uploading the chunks.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static CompleteProtectedOriginalUploadShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CompleteProtectedOriginalUploadShrinkRequest self = new CompleteProtectedOriginalUploadShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CompleteProtectedOriginalUploadShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
