// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedStreamingTextWatermarkResponseBody extends TeaModel {
    /**
     * <p>The business error code. A value of &quot;OK&quot; is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The cumulative watermarked body text, encoded in Base64. Use this text to completely replace the published text.</p>
     * 
     * <strong>example:</strong>
     * <p>...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The new body text cursor. Pass this value back exactly as received in the next frame.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("ContentCommittedBytes")
    public Long contentCommittedBytes;

    /**
     * <p>The HTTP status code. A value of 200 is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public String httpStatusCode;

    /**
     * <p>The request-level description or error cause.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Indicates whether the reasoning channel is finalized. Pass this value back exactly as received in the next frame.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReasoningClosed")
    public Boolean reasoningClosed;

    /**
     * <p>The new reasoning cursor. Pass this value back exactly as received in the next frame.</p>
     * 
     * <strong>example:</strong>
     * <p>4096</p>
     */
    @NameInMap("ReasoningCommittedBytes")
    public Long reasoningCommittedBytes;

    /**
     * <p>The cumulative watermarked reasoning text, encoded in Base64.</p>
     * 
     * <strong>example:</strong>
     * <p>...</p>
     */
    @NameInMap("ReasoningContent")
    public String reasoningContent;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static EmbedStreamingTextWatermarkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EmbedStreamingTextWatermarkResponseBody self = new EmbedStreamingTextWatermarkResponseBody();
        return TeaModel.build(map, self);
    }

    public EmbedStreamingTextWatermarkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public EmbedStreamingTextWatermarkResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedStreamingTextWatermarkResponseBody setContentCommittedBytes(Long contentCommittedBytes) {
        this.contentCommittedBytes = contentCommittedBytes;
        return this;
    }
    public Long getContentCommittedBytes() {
        return this.contentCommittedBytes;
    }

    public EmbedStreamingTextWatermarkResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public EmbedStreamingTextWatermarkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public EmbedStreamingTextWatermarkResponseBody setReasoningClosed(Boolean reasoningClosed) {
        this.reasoningClosed = reasoningClosed;
        return this;
    }
    public Boolean getReasoningClosed() {
        return this.reasoningClosed;
    }

    public EmbedStreamingTextWatermarkResponseBody setReasoningCommittedBytes(Long reasoningCommittedBytes) {
        this.reasoningCommittedBytes = reasoningCommittedBytes;
        return this;
    }
    public Long getReasoningCommittedBytes() {
        return this.reasoningCommittedBytes;
    }

    public EmbedStreamingTextWatermarkResponseBody setReasoningContent(String reasoningContent) {
        this.reasoningContent = reasoningContent;
        return this;
    }
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    public EmbedStreamingTextWatermarkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EmbedStreamingTextWatermarkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
