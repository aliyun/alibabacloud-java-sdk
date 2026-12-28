// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.acc20240402.models;

import com.aliyun.tea.*;

public class MatchImageCacheRequest extends TeaModel {
    /**
     * <p>The name of the container image to be matched.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>The image platform used to match image caches. Default value: <code>linux/amd64</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>windows/amd64</p>
     */
    @NameInMap("Platform")
    public String platform;

    /**
     * <p>The region ID of the image caches to be matched.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static MatchImageCacheRequest build(java.util.Map<String, ?> map) throws Exception {
        MatchImageCacheRequest self = new MatchImageCacheRequest();
        return TeaModel.build(map, self);
    }

    public MatchImageCacheRequest setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public MatchImageCacheRequest setPlatform(String platform) {
        this.platform = platform;
        return this;
    }
    public String getPlatform() {
        return this.platform;
    }

    public MatchImageCacheRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
