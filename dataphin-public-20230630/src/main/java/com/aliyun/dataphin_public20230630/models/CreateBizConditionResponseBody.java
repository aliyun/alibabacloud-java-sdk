// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the basic business condition draft saved in this request.</p>
     */
    @NameInMap("Data")
    public CreateBizConditionResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use Code and RequestId to locate the issue.</p>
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

    public static CreateBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateBizConditionResponseBody self = new CreateBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateBizConditionResponseBody setData(CreateBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateBizConditionResponseBodyData getData() {
        return this.data;
    }

    public CreateBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the basic business condition. Pass this value to BizConditionId when calling SubmitBizCondition.</p>
         * 
         * <strong>example:</strong>
         * <p>223532</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        public static CreateBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateBizConditionResponseBodyData self = new CreateBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateBizConditionResponseBodyData setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

    }

}
