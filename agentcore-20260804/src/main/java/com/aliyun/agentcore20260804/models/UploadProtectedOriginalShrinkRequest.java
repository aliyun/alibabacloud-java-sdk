// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalShrinkRequest extends TeaModel {
    /**
     * <p>传输使用 Base64，解码后的原始文件为 1 字节至 50 MiB。</p>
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
