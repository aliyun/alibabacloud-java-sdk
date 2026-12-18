// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeMissing extends TeaModel {
    /**
     * <p>The content not covered in the materials.</p>
     * 
     * <strong>example:</strong>
     * <p>Missing the main feature differences between the Standard Edition and the Professional Edition</p>
     */
    @NameInMap("Missing")
    public String missing;

    /**
     * <p>The suggested supplementary materials.</p>
     * 
     * <strong>example:</strong>
     * <p>Supplement the existing service version comparison table</p>
     */
    @NameInMap("SuggestMaterial")
    public String suggestMaterial;

    public static BrandKnowledgeMissing build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeMissing self = new BrandKnowledgeMissing();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeMissing setMissing(String missing) {
        this.missing = missing;
        return this;
    }
    public String getMissing() {
        return this.missing;
    }

    public BrandKnowledgeMissing setSuggestMaterial(String suggestMaterial) {
        this.suggestMaterial = suggestMaterial;
        return this;
    }
    public String getSuggestMaterial() {
        return this.suggestMaterial;
    }

}
