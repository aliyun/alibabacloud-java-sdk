// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.acc20240402.models;

import com.aliyun.tea.*;

public class MatchImageCacheResponseBody extends TeaModel {
    /**
     * <p>The name of the container image in the matched image cache.</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>The ID of the matched image cache.</p>
     * 
     * <strong>example:</strong>
     * <p>imc-bp1dj*****</p>
     */
    @NameInMap("ImageCacheId")
    public String imageCacheId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0E234675-3465-4CC3-9D0F-9A864BC*****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The size of the matched image cache. Unit: GiB.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("Size")
    public Integer size;

    public static MatchImageCacheResponseBody build(java.util.Map<String, ?> map) throws Exception {
        MatchImageCacheResponseBody self = new MatchImageCacheResponseBody();
        return TeaModel.build(map, self);
    }

    public MatchImageCacheResponseBody setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public MatchImageCacheResponseBody setImageCacheId(String imageCacheId) {
        this.imageCacheId = imageCacheId;
        return this;
    }
    public String getImageCacheId() {
        return this.imageCacheId;
    }

    public MatchImageCacheResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public MatchImageCacheResponseBody setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

}
