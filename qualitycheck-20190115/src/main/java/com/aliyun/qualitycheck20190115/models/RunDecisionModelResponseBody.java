// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qualitycheck20190115.models;

import com.aliyun.tea.*;

public class RunDecisionModelResponseBody extends TeaModel {
    /**
     * <p>The call result code. Returns the string <code>200</code> if the call is successful, or the corresponding error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The structured results returned by the model. <code>model</code> indicates the model actually used, and <code>answers</code> stores the answers by question ID. For example, you can retrieve the refund status from <code>Data.answers.refund.choice</code>. <code>usage</code> indicates the token usage for the entire call, and <code>latency_ms</code> indicates the model processing duration in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;model&quot;:&quot;lingque-decision-model-pro&quot;,&quot;request_id&quot;:&quot;example-model-request-id&quot;,&quot;answers&quot;:{&quot;refund&quot;:{&quot;type&quot;:&quot;choice&quot;,&quot;choice&quot;:&quot;Refunded&quot;,&quot;confidence&quot;:0.98,&quot;probabilities&quot;:{&quot;Refunded&quot;:0.98,&quot;Not refunded&quot;:0.02}}},&quot;usage&quot;:{&quot;input_tokens&quot;:82,&quot;output_tokens&quot;:49},&quot;latency_ms&quot;:90}</p>
     */
    @NameInMap("Data")
    public Object data;

    /**
     * <p>The call result message. Returns <code>successful</code> if the call is successful, or the error details if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID of the API call. Provide this value when troubleshooting call issues. <code>Data.request_id</code> is the model request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>63E8B702-7E3A-4E20-87F5-9091AD8C12B6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static RunDecisionModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RunDecisionModelResponseBody self = new RunDecisionModelResponseBody();
        return TeaModel.build(map, self);
    }

    public RunDecisionModelResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RunDecisionModelResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public RunDecisionModelResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RunDecisionModelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RunDecisionModelResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
