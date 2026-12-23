// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class OCRContents extends TeaModel {
    /**
     * <p>The boundary.</p>
     */
    @NameInMap("Boundary")
    public Boundary boundary;

    /**
     * <p>The confidence level of the text. Valid values range from 0 (lowest confidence) to 1 (highest confidence).</p>
     * 
     * <strong>example:</strong>
     * <p>0.8254936695098877</p>
     */
    @NameInMap("Confidence")
    public Float confidence;

    /**
     * <p>The text content.</p>
     * 
     * <strong>example:</strong>
     * <p>Welcome to Intelligent Media Management</p>
     */
    @NameInMap("Contents")
    public String contents;

    /**
     * <p>The language in BCP 47 format. This parameter is not supported in the current version.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-hans</p>
     */
    @NameInMap("Language")
    public String language;

    public static OCRContents build(java.util.Map<String, ?> map) throws Exception {
        OCRContents self = new OCRContents();
        return TeaModel.build(map, self);
    }

    public OCRContents setBoundary(Boundary boundary) {
        this.boundary = boundary;
        return this;
    }
    public Boundary getBoundary() {
        return this.boundary;
    }

    public OCRContents setConfidence(Float confidence) {
        this.confidence = confidence;
        return this;
    }
    public Float getConfidence() {
        return this.confidence;
    }

    public OCRContents setContents(String contents) {
        this.contents = contents;
        return this;
    }
    public String getContents() {
        return this.contents;
    }

    public OCRContents setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

}
