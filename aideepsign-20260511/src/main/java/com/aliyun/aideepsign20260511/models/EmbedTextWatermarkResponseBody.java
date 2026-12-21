// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class EmbedTextWatermarkResponseBody extends TeaModel {
    /**
     * <p>The business error code. &quot;OK&quot; is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The number of input bytes confirmed as committed by the algorithm.</p>
     * 
     * <strong>example:</strong>
     * <p>2048</p>
     */
    @NameInMap("CommittedBytes")
    public Long committedBytes;

    /**
     * <p>The text with the embedded watermark, encoded in Base64 UTF-8. This can be directly passed as the Text parameter to ExtractTextWatermark. You must decode it before publishing.</p>
     * 
     * <strong>example:</strong>
     * <p>5paH5q2j...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The HTTP status code. A value of 200 is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public String httpStatusCode;

    /**
     * <p>The request-level description or error cause. For extraction operations, this provides the determination description upon success.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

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

    /**
     * <p>Indicates whether the watermark was actually embedded. A value of false indicates that the text was returned as-is because it was too short to provide sufficient embedding positions. This is not a failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Watermarked")
    public Boolean watermarked;

    public static EmbedTextWatermarkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EmbedTextWatermarkResponseBody self = new EmbedTextWatermarkResponseBody();
        return TeaModel.build(map, self);
    }

    public EmbedTextWatermarkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public EmbedTextWatermarkResponseBody setCommittedBytes(Long committedBytes) {
        this.committedBytes = committedBytes;
        return this;
    }
    public Long getCommittedBytes() {
        return this.committedBytes;
    }

    public EmbedTextWatermarkResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public EmbedTextWatermarkResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public EmbedTextWatermarkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public EmbedTextWatermarkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EmbedTextWatermarkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public EmbedTextWatermarkResponseBody setWatermarked(Boolean watermarked) {
        this.watermarked = watermarked;
        return this;
    }
    public Boolean getWatermarked() {
        return this.watermarked;
    }

}
