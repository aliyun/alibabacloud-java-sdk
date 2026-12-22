// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateCompositeBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this code to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the composite business condition draft saved in this request.</p>
     */
    @NameInMap("Data")
    public UpdateCompositeBizConditionResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation is determined by Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, check Code and RequestId together with this message to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateCompositeBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateCompositeBizConditionResponseBody self = new UpdateCompositeBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateCompositeBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateCompositeBizConditionResponseBody setData(UpdateCompositeBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateCompositeBizConditionResponseBodyData getData() {
        return this.data;
    }

    public UpdateCompositeBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateCompositeBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateCompositeBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateCompositeBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateCompositeBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the composite business condition. Pass this ID to BizConditionId when calling SubmitBizCondition.</p>
         * 
         * <strong>example:</strong>
         * <p>223544</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        public static UpdateCompositeBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateCompositeBizConditionResponseBodyData self = new UpdateCompositeBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateCompositeBizConditionResponseBodyData setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

    }

}
