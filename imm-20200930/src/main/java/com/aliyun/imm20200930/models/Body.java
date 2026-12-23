// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Body extends TeaModel {
    /**
     * <p>The human body boundary object.</p>
     */
    @NameInMap("Boundary")
    public Boundary boundary;

    /**
     * <p>The confidence level of the human body. A higher confidence level indicates greater reliability. A value greater than 0.8 is considered reliable.</p>
     * 
     * <strong>example:</strong>
     * <p>0.82</p>
     */
    @NameInMap("Confidence")
    public Float confidence;

    public static Body build(java.util.Map<String, ?> map) throws Exception {
        Body self = new Body();
        return TeaModel.build(map, self);
    }

    public Body setBoundary(Boundary boundary) {
        this.boundary = boundary;
        return this;
    }
    public Boundary getBoundary() {
        return this.boundary;
    }

    public Body setConfidence(Float confidence) {
        this.confidence = confidence;
        return this;
    }
    public Float getConfidence() {
        return this.confidence;
    }

}
