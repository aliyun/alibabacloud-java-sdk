// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateCompositeBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check this parameter together with Message to troubleshoot parameter, permission, or business validation errors.</p>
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
    public CreateCompositeBizConditionResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on the Success parameter and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, check this parameter together with Code and RequestId to locate the issue.</p>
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

    public static CreateCompositeBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCompositeBizConditionResponseBody self = new CreateCompositeBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCompositeBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateCompositeBizConditionResponseBody setData(CreateCompositeBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateCompositeBizConditionResponseBodyData getData() {
        return this.data;
    }

    public CreateCompositeBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateCompositeBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateCompositeBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateCompositeBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateCompositeBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the composite business condition. Pass this value to BizConditionId when calling SubmitBizCondition.</p>
         * 
         * <strong>example:</strong>
         * <p>223544</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        public static CreateCompositeBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateCompositeBizConditionResponseBodyData self = new CreateCompositeBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateCompositeBizConditionResponseBodyData setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

    }

}
