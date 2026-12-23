// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Codes extends TeaModel {
    /**
     * <p>The boundary information of the code.</p>
     */
    @NameInMap("Boundary")
    public Boundary boundary;

    /**
     * <p>The confidence level of the code. A higher confidence level indicates higher reliability. A value greater than 0.8 is considered reliable.</p>
     * 
     * <strong>example:</strong>
     * <p>0.9</p>
     */
    @NameInMap("Confidence")
    public Float confidence;

    /**
     * <p>The code content.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.example.com">https://www.example.com</a></p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The code type.</p>
     * 
     * <strong>example:</strong>
     * <p>qrcode</p>
     */
    @NameInMap("Type")
    public String type;

    public static Codes build(java.util.Map<String, ?> map) throws Exception {
        Codes self = new Codes();
        return TeaModel.build(map, self);
    }

    public Codes setBoundary(Boundary boundary) {
        this.boundary = boundary;
        return this;
    }
    public Boundary getBoundary() {
        return this.boundary;
    }

    public Codes setConfidence(Float confidence) {
        this.confidence = confidence;
        return this;
    }
    public Float getConfidence() {
        return this.confidence;
    }

    public Codes setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public Codes setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
