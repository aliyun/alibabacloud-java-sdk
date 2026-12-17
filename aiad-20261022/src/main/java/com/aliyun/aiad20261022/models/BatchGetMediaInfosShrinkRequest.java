// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class BatchGetMediaInfosShrinkRequest extends TeaModel {
    /**
     * <p>The array of media asset IDs to query. A maximum of 100 items are allowed, and duplicate items count towards the limit. If an empty array is passed, both result lists are empty.</p>
     */
    @NameInMap("MediaIds")
    public String mediaIdsShrink;

    public static BatchGetMediaInfosShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetMediaInfosShrinkRequest self = new BatchGetMediaInfosShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetMediaInfosShrinkRequest setMediaIdsShrink(String mediaIdsShrink) {
        this.mediaIdsShrink = mediaIdsShrink;
        return this;
    }
    public String getMediaIdsShrink() {
        return this.mediaIdsShrink;
    }

}
