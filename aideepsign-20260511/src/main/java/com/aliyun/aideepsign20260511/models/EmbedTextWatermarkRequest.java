// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedTextWatermarkRequest extends TeaModel {
    /**
     * <p>The Base64-encoded UTF-8 text. The maximum size is 64 KiB based on the decoded raw UTF-8 bytes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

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

}
