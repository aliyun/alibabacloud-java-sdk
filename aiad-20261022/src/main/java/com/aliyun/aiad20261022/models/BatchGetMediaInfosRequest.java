// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class BatchGetMediaInfosRequest extends TeaModel {
    /**
     * <p>媒资 ID 数组。</p>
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
