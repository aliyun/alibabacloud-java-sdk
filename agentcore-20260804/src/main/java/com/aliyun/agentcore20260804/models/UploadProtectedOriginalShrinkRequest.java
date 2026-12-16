// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalShrinkRequest extends TeaModel {
    /**
     * <p>The content is transmitted in Base64 encoding. The decoded original file size ranges from 1 byte to 8 MiB.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static UploadProtectedOriginalShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalShrinkRequest self = new UploadProtectedOriginalShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
