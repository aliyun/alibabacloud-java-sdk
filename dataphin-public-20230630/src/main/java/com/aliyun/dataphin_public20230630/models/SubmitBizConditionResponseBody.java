// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check the Message parameter to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The acceptance result. Save the SubmissionId and call the GetModelAsyncResult operation to query the final status.</p>
     */
    @NameInMap("Data")
    public SubmitBizConditionResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation is determined by the Success parameter and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request result. For asynchronous operations, refer to the Items[].ErrorMessage field returned by the GetModelAsyncResult operation for the failure cause of each object.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check the Code and Message parameters. After an asynchronous operation is accepted, you must query the final status.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitBizConditionResponseBody self = new SubmitBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SubmitBizConditionResponseBody setData(SubmitBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitBizConditionResponseBodyData getData() {
        return this.data;
    }

    public SubmitBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public SubmitBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SubmitBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SubmitBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and the subsequent characters intact, and pass it to the GetModelAsyncResult operation along with the original ProjectId, tenant ID, and operator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>S_7357553118855936</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static SubmitBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitBizConditionResponseBodyData self = new SubmitBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitBizConditionResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
