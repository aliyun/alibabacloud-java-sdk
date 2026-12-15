// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartShrinkRequest extends TeaModel {
    /**
     * <p>每片 4 MiB，末片可小于 4 MiB。同一资产 ID 和文件校验值可以乱序上传和重试。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static UploadProtectedOriginalPartShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalPartShrinkRequest self = new UploadProtectedOriginalPartShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalPartShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}
