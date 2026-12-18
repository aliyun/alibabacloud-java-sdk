// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeConflict extends TeaModel {
    /**
     * <p>The statement in the first material.</p>
     */
    @NameInMap("A")
    public BrandKnowledgeClaim a;

    /**
     * <p>The statement in the second material.</p>
     */
    @NameInMap("B")
    public BrandKnowledgeClaim b;

    /**
     * <p>The conflicting item.</p>
     * 
     * <strong>example:</strong>
     * <p>Starting monthly price for the Standard Edition service</p>
     */
    @NameInMap("Topic")
    public String topic;

    public static BrandKnowledgeConflict build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeConflict self = new BrandKnowledgeConflict();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeConflict setA(BrandKnowledgeClaim a) {
        this.a = a;
        return this;
    }
    public BrandKnowledgeClaim getA() {
        return this.a;
    }

    public BrandKnowledgeConflict setB(BrandKnowledgeClaim b) {
        this.b = b;
        return this;
    }
    public BrandKnowledgeClaim getB() {
        return this.b;
    }

    public BrandKnowledgeConflict setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

}
