// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class MerchandisePlacementDetectionProRequest extends TeaModel {
    /**
     * <p>The HTTPS URL of the display image to be detected.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/image.jpg">https://example.com/image.jpg</a></p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    /**
     * <strong>example:</strong>
     * <p>kb-202609120001</p>
     */
    @NameInMap("RagId")
    public String ragId;

    /**
     * <p>The detection rule. If this parameter is not empty, it takes precedence as the model prompt.</p>
     * 
     * <strong>example:</strong>
     * <p>Recognize all Genki Forest beverages on the shelf and draw bounding boxes around their positions</p>
     */
    @NameInMap("Rule")
    public String rule;

    /**
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("TopK")
    public Integer topK;

    /**
     * <p>The product type. If the Rule parameter is empty, you must set this parameter to Genki Forest.</p>
     * 
     * <strong>example:</strong>
     * <p>Genki Forest</p>
     */
    @NameInMap("Type")
    public String type;

    public static MerchandisePlacementDetectionProRequest build(java.util.Map<String, ?> map) throws Exception {
        MerchandisePlacementDetectionProRequest self = new MerchandisePlacementDetectionProRequest();
        return TeaModel.build(map, self);
    }

    public MerchandisePlacementDetectionProRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

    public MerchandisePlacementDetectionProRequest setRagId(String ragId) {
        this.ragId = ragId;
        return this;
    }
    public String getRagId() {
        return this.ragId;
    }

    public MerchandisePlacementDetectionProRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }
    public String getRule() {
        return this.rule;
    }

    public MerchandisePlacementDetectionProRequest setTopK(Integer topK) {
        this.topK = topK;
        return this;
    }
    public Integer getTopK() {
        return this.topK;
    }

    public MerchandisePlacementDetectionProRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
