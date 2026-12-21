// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class ExtractTextWatermarkResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the request is successful. &quot;OK&quot; is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The decision code. A value of 100 indicates that a watermark with the specified key is detected. A value of 10 indicates insufficient evidence to draw a conclusion.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("DecisionCode")
    public Integer decisionCode;

    /**
     * <p>Indicates whether a watermark is detected.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Detected")
    public Boolean detected;

    /**
     * <p>The extraction algorithm version.</p>
     * 
     * <strong>example:</strong>
     * <p>0.12.0</p>
     */
    @NameInMap("ExtractionVersion")
    public String extractionVersion;

    /**
     * <p>The HTTP status code. A value of 200 is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public String httpStatusCode;

    /**
     * <p>The request-level description or error cause. For extraction operations, this is the decision description when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The probability of a possible watermark. This parameter is returned only when the decision code is 10.</p>
     * 
     * <strong>example:</strong>
     * <p>0.42</p>
     */
    @NameInMap("PossibleWatermarkProbability")
    public Double possibleWatermarkProbability;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The decision scope.</p>
     * 
     * <strong>example:</strong>
     * <p>whole</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The algorithm warnings.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Some content is inconsistent with the watermark and may have been modified.&quot;]</p>
     */
    @NameInMap("Warnings")
    public java.util.List<String> warnings;

    public static ExtractTextWatermarkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExtractTextWatermarkResponseBody self = new ExtractTextWatermarkResponseBody();
        return TeaModel.build(map, self);
    }

    public ExtractTextWatermarkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ExtractTextWatermarkResponseBody setDecisionCode(Integer decisionCode) {
        this.decisionCode = decisionCode;
        return this;
    }
    public Integer getDecisionCode() {
        return this.decisionCode;
    }

    public ExtractTextWatermarkResponseBody setDetected(Boolean detected) {
        this.detected = detected;
        return this;
    }
    public Boolean getDetected() {
        return this.detected;
    }

    public ExtractTextWatermarkResponseBody setExtractionVersion(String extractionVersion) {
        this.extractionVersion = extractionVersion;
        return this;
    }
    public String getExtractionVersion() {
        return this.extractionVersion;
    }

    public ExtractTextWatermarkResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ExtractTextWatermarkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ExtractTextWatermarkResponseBody setPossibleWatermarkProbability(Double possibleWatermarkProbability) {
        this.possibleWatermarkProbability = possibleWatermarkProbability;
        return this;
    }
    public Double getPossibleWatermarkProbability() {
        return this.possibleWatermarkProbability;
    }

    public ExtractTextWatermarkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExtractTextWatermarkResponseBody setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public ExtractTextWatermarkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ExtractTextWatermarkResponseBody setWarnings(java.util.List<String> warnings) {
        this.warnings = warnings;
        return this;
    }
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

}
