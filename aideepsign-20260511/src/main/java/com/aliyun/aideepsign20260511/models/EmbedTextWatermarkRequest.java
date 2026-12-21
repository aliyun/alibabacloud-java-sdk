// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedTextWatermarkRequest extends TeaModel {
    /**
     * <p>The Base64-encoded UTF-8 text. The maximum size of the decoded raw UTF-8 bytes is 64 KiB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The optional custom key, which must be 4 to 128 characters in length and can contain only letters, digits, and hyphens. Underscores are not allowed. If this parameter is not specified, the server automatically assigns a key based on the tenant. The same key must be used for embedding and extraction to ensure successful detection.</p>
     * 
     * <strong>example:</strong>
     * <p>my-team-key-01</p>
     */
    @NameInMap("Subkey")
    public String subkey;

    public static EmbedTextWatermarkRequest build(java.util.Map<String, ?> map) throws Exception {
        EmbedTextWatermarkRequest self = new EmbedTextWatermarkRequest();
        return TeaModel.build(map, self);
    }

    public EmbedTextWatermarkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedTextWatermarkRequest setSubkey(String subkey) {
        this.subkey = subkey;
        return this;
    }
    public String getSubkey() {
        return this.subkey;
    }

}
