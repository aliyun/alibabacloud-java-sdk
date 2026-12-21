// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedMultiChannelTextWatermarkResponseBody extends TeaModel {
    /**
     * <p>The business error code. &quot;OK&quot; is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The watermarked content channel. The value is Base64-encoded UTF-8 text and must be decoded before publishing.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The number of committed bytes in the content channel.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("ContentCommittedBytes")
    public Long contentCommittedBytes;

    /**
     * <p>Indicates whether the content channel was actually watermarked.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ContentWatermarked")
    public Boolean contentWatermarked;

    /**
     * <p>The HTTP status code. A value of 200 is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public String httpStatusCode;

    /**
     * <p>The request-level description or error cause. For extraction operations, this provides the determination description when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The number of committed bytes in the reasoning channel.</p>
     * 
     * <strong>example:</strong>
     * <p>4096</p>
     */
    @NameInMap("ReasoningCommittedBytes")
    public Long reasoningCommittedBytes;

    /**
     * <p>The watermarked reasoning channel. The value is Base64-encoded UTF-8 text.</p>
     * 
     * <strong>example:</strong>
     * <p>5oCn6YeP...</p>
     */
    @NameInMap("ReasoningContent")
    public String reasoningContent;

    /**
     * <p>Indicates whether the reasoning channel was actually watermarked.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReasoningWatermarked")
    public Boolean reasoningWatermarked;

    /**
     * <p>The <strong>request ID</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p><strong>Indicates whether the request is successful</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static EmbedMultiChannelTextWatermarkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EmbedMultiChannelTextWatermarkResponseBody self = new EmbedMultiChannelTextWatermarkResponseBody();
        return TeaModel.build(map, self);
    }

    public EmbedMultiChannelTextWatermarkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setContentCommittedBytes(Long contentCommittedBytes) {
        this.contentCommittedBytes = contentCommittedBytes;
        return this;
    }
    public Long getContentCommittedBytes() {
        return this.contentCommittedBytes;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setContentWatermarked(Boolean contentWatermarked) {
        this.contentWatermarked = contentWatermarked;
        return this;
    }
    public Boolean getContentWatermarked() {
        return this.contentWatermarked;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setReasoningCommittedBytes(Long reasoningCommittedBytes) {
        this.reasoningCommittedBytes = reasoningCommittedBytes;
        return this;
    }
    public Long getReasoningCommittedBytes() {
        return this.reasoningCommittedBytes;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setReasoningContent(String reasoningContent) {
        this.reasoningContent = reasoningContent;
        return this;
    }
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setReasoningWatermarked(Boolean reasoningWatermarked) {
        this.reasoningWatermarked = reasoningWatermarked;
        return this;
    }
    public Boolean getReasoningWatermarked() {
        return this.reasoningWatermarked;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EmbedMultiChannelTextWatermarkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
