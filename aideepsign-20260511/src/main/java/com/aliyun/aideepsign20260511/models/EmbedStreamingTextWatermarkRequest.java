// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedStreamingTextWatermarkRequest extends TeaModel {
    /**
     * <p>The cumulative original body text up to the current point, Base64-encoded. At least one of this parameter and <code>ReasoningContent</code> must be non-empty. The total size of all decoded text must be less than or equal to 256 KiB.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The body text cursor from the previous frame response. Set this parameter to 0 for the first frame.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("ContentCommittedBytes")
    public Long contentCommittedBytes;

    /**
     * <p>Specifies whether the current frame is the final frame. This parameter must be set to true for the final frame. The algorithm will finalize and flush all buffered content.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsFinal")
    public Boolean isFinal;

    /**
     * <p>The prompt, Base64-encoded, up to 64 KiB. The value must be identical to that of the first frame in every subsequent frame.</p>
     * 
     * <strong>example:</strong>
     * <p>6K+35L2c...</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <p>The reasoning finalization flag from the previous frame response. Pass this value back exactly as received in every frame. Set this parameter to false for the first frame.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReasoningClosed")
    public Boolean reasoningClosed;

    /**
     * <p>The reasoning cursor from the previous frame response. Set this parameter to 0 for the first frame.</p>
     * 
     * <strong>example:</strong>
     * <p>4096</p>
     */
    @NameInMap("ReasoningCommittedBytes")
    public Long reasoningCommittedBytes;

    /**
     * <p>The cumulative original reasoning text up to the current point, Base64-encoded.</p>
     * 
     * <strong>example:</strong>
     * <p>5oCn6YeP...</p>
     */
    @NameInMap("ReasoningContent")
    public String reasoningContent;

    /**
     * <p>The cumulative watermarked body text from the previous frame response. Pass this value back exactly as received. Leave it empty for the first frame. The maximum size is 260 KiB.</p>
     * 
     * <strong>example:</strong>
     * <p>...</p>
     */
    @NameInMap("WatermarkedContent")
    public String watermarkedContent;

    /**
     * <p>The cumulative watermarked reasoning text from the previous frame response. Pass this value back exactly as received. Leave it empty for the first frame.</p>
     * 
     * <strong>example:</strong>
     * <p>...</p>
     */
    @NameInMap("WatermarkedReasoningContent")
    public String watermarkedReasoningContent;

    public static EmbedStreamingTextWatermarkRequest build(java.util.Map<String, ?> map) throws Exception {
        EmbedStreamingTextWatermarkRequest self = new EmbedStreamingTextWatermarkRequest();
        return TeaModel.build(map, self);
    }

    public EmbedStreamingTextWatermarkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedStreamingTextWatermarkRequest setContentCommittedBytes(Long contentCommittedBytes) {
        this.contentCommittedBytes = contentCommittedBytes;
        return this;
    }
    public Long getContentCommittedBytes() {
        return this.contentCommittedBytes;
    }

    public EmbedStreamingTextWatermarkRequest setIsFinal(Boolean isFinal) {
        this.isFinal = isFinal;
        return this;
    }
    public Boolean getIsFinal() {
        return this.isFinal;
    }

    public EmbedStreamingTextWatermarkRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public EmbedStreamingTextWatermarkRequest setReasoningClosed(Boolean reasoningClosed) {
        this.reasoningClosed = reasoningClosed;
        return this;
    }
    public Boolean getReasoningClosed() {
        return this.reasoningClosed;
    }

    public EmbedStreamingTextWatermarkRequest setReasoningCommittedBytes(Long reasoningCommittedBytes) {
        this.reasoningCommittedBytes = reasoningCommittedBytes;
        return this;
    }
    public Long getReasoningCommittedBytes() {
        return this.reasoningCommittedBytes;
    }

    public EmbedStreamingTextWatermarkRequest setReasoningContent(String reasoningContent) {
        this.reasoningContent = reasoningContent;
        return this;
    }
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    public EmbedStreamingTextWatermarkRequest setWatermarkedContent(String watermarkedContent) {
        this.watermarkedContent = watermarkedContent;
        return this;
    }
    public String getWatermarkedContent() {
        return this.watermarkedContent;
    }

    public EmbedStreamingTextWatermarkRequest setWatermarkedReasoningContent(String watermarkedReasoningContent) {
        this.watermarkedReasoningContent = watermarkedReasoningContent;
        return this;
    }
    public String getWatermarkedReasoningContent() {
        return this.watermarkedReasoningContent;
    }

}
