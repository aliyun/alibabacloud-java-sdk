// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class ExtractTextWatermarkRequest extends TeaModel {
    /**
     * <p>Specifies whether to start scanning from the beginning of the text.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("FromStart")
    public Boolean fromStart;

    /**
     * <p>Specifies whether to return the hit point details in PointsDetailJson.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludePoints")
    public Boolean includePoints;

    /**
     * <p>The Base64-encoded UTF-8 text to be detected. The size limit is 260 KiB based on the decoded raw UTF-8 byte count.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Text")
    public String text;

    public static ExtractTextWatermarkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExtractTextWatermarkRequest self = new ExtractTextWatermarkRequest();
        return TeaModel.build(map, self);
    }

    public ExtractTextWatermarkRequest setFromStart(Boolean fromStart) {
        this.fromStart = fromStart;
        return this;
    }
    public Boolean getFromStart() {
        return this.fromStart;
    }

    public ExtractTextWatermarkRequest setIncludePoints(Boolean includePoints) {
        this.includePoints = includePoints;
        return this;
    }
    public Boolean getIncludePoints() {
        return this.includePoints;
    }

    public ExtractTextWatermarkRequest setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

}
