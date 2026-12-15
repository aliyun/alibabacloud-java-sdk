// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadShrinkRequest extends TeaModel {
    /**
     * <p>使用上传分片时相同的资产 ID、文件大小和校验值。</p>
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
