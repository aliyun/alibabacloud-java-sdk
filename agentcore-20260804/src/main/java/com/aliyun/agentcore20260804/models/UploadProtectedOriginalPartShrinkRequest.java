// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartShrinkRequest extends TeaModel {
    /**
     * <p>Each part is 4 MiB in size, except for the last part, which can be smaller than 4 MiB. Parts with the same asset ID and file checksum can be uploaded out of order and retried.</p>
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
