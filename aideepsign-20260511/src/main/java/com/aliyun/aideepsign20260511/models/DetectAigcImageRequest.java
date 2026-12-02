// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class DetectAigcImageRequest extends TeaModel {
    /**
     * <p>The URL of the image to be detected. Only the HTTP and HTTPS protocols are supported. Specify at least one of ImageUrl and ObjectKey.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/photo.jpg">https://example.com/photo.jpg</a></p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    public static DetectAigcImageRequest build(java.util.Map<String, ?> map) throws Exception {
        DetectAigcImageRequest self = new DetectAigcImageRequest();
        return TeaModel.build(map, self);
    }

    public DetectAigcImageRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

}
