// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class VacancyDetectionSyncRequest extends TeaModel {
    /**
     * <p>The image to be detected. Only HTTPS image URLs that are publicly accessible are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://img.alicdn.com/shelf.jpg">https://img.alicdn.com/shelf.jpg</a></p>
     */
    @NameInMap("Image")
    public String image;

    /**
     * <p>The image input type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>url</p>
     */
    @NameInMap("Type")
    public String type;

    public static VacancyDetectionSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        VacancyDetectionSyncRequest self = new VacancyDetectionSyncRequest();
        return TeaModel.build(map, self);
    }

    public VacancyDetectionSyncRequest setImage(String image) {
        this.image = image;
        return this;
    }
    public String getImage() {
        return this.image;
    }

    public VacancyDetectionSyncRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
