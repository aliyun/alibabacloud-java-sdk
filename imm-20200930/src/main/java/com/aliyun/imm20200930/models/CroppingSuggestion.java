// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CroppingSuggestion extends TeaModel {
    /**
     * <p>AspectRatio</p>
     * 
     * <strong>example:</strong>
     * <p>2:3</p>
     */
    @NameInMap("AspectRatio")
    public String aspectRatio;

    /**
     * <p>Boundary</p>
     */
    @NameInMap("Boundary")
    public Boundary boundary;

    /**
     * <p>Confidence</p>
     * 
     * <strong>example:</strong>
     * <p>0.742</p>
     */
    @NameInMap("Confidence")
    public Float confidence;

    public static CroppingSuggestion build(java.util.Map<String, ?> map) throws Exception {
        CroppingSuggestion self = new CroppingSuggestion();
        return TeaModel.build(map, self);
    }

    public CroppingSuggestion setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return this;
    }
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    public CroppingSuggestion setBoundary(Boundary boundary) {
        this.boundary = boundary;
        return this;
    }
    public Boundary getBoundary() {
        return this.boundary;
    }

    public CroppingSuggestion setConfidence(Float confidence) {
        this.confidence = confidence;
        return this;
    }
    public Float getConfidence() {
        return this.confidence;
    }

}
