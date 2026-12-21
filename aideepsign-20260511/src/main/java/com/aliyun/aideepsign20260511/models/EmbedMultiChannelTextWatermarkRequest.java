// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedMultiChannelTextWatermarkRequest extends TeaModel {
    /**
     * <p>The <strong>Base64-encoded content channel</strong>. At least one of the three channels must be non-empty.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The <strong>Base64-encoded prompt channel</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>6K+35L2c...</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <p>The <strong>Base64-encoded reasoning channel</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>5oCn6YeP...</p>
     */
    @NameInMap("ReasoningContent")
    public String reasoningContent;

    /**
     * <p>The optional custom key, which must be 4 to 128 characters in length and can contain letters, digits, and hyphens (-). Underscores are not allowed. If this parameter is not specified, the server automatically assigns a key based on the tenant. The same key must be used for embedding and extraction to successfully detect the watermark.</p>
     * 
     * <strong>example:</strong>
     * <p>my-team-key-01</p>
     */
    @NameInMap("Subkey")
    public String subkey;

    public static EmbedMultiChannelTextWatermarkRequest build(java.util.Map<String, ?> map) throws Exception {
        EmbedMultiChannelTextWatermarkRequest self = new EmbedMultiChannelTextWatermarkRequest();
        return TeaModel.build(map, self);
    }

    public EmbedMultiChannelTextWatermarkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedMultiChannelTextWatermarkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public EmbedMultiChannelTextWatermarkRequest setReasoningContent(String reasoningContent) {
        this.reasoningContent = reasoningContent;
        return this;
    }
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    public EmbedMultiChannelTextWatermarkRequest setSubkey(String subkey) {
        this.subkey = subkey;
        return this;
    }
    public String getSubkey() {
        return this.subkey;
    }

}
