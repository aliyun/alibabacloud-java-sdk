// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class BatchGetMediaInfosRequest extends TeaModel {
    /**
     * <p>The array of media asset IDs to query. A maximum of 100 items are allowed, and duplicate items count towards the limit. If an empty array is passed, both result lists are empty.</p>
     */
    @NameInMap("MediaIds")
    public java.util.List<String> mediaIds;

    public static BatchGetMediaInfosRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetMediaInfosRequest self = new BatchGetMediaInfosRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetMediaInfosRequest setMediaIds(java.util.List<String> mediaIds) {
        this.mediaIds = mediaIds;
        return this;
    }
    public java.util.List<String> getMediaIds() {
        return this.mediaIds;
    }

}
