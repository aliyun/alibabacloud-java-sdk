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
     * <p>The optional custom key. The key must be 4 to 128 characters in length and can contain letters, digits, and hyphens (-). Underscores are not allowed. If this parameter is not specified, the server automatically assigns a key based on the tenant. The same key must be used for embedding and extraction to detect the watermark.</p>
     * 
     * <strong>example:</strong>
     * <p>my-team-key-01</p>
     */
    @NameInMap("Subkey")
    public String subkey;

    /**
     * <p>The Base64-encoded UTF-8 text to check. The maximum size is 260 KiB based on the decoded raw UTF-8 byte count.</p>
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

    public ExtractTextWatermarkRequest setSubkey(String subkey) {
        this.subkey = subkey;
        return this;
    }
    public String getSubkey() {
        return this.subkey;
    }

    public ExtractTextWatermarkRequest setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

}
