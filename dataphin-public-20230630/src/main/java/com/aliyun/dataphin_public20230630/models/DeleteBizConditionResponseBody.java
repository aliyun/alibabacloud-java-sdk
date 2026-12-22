// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this code to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The acceptance result. Save SubmissionId and call GetModelAsyncResult to query the final status.</p>
     */
    @NameInMap("Data")
    public DeleteBizConditionResponseBodyData data;

    /**
     * <p>The HTTP status code of the current request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the request. For asynchronous operations, refer to Items[].ErrorMessage returned by GetModelAsyncResult for the failure reasons of each object.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. After an asynchronous operation is accepted, you must still query the final status.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteBizConditionResponseBody self = new DeleteBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteBizConditionResponseBody setData(DeleteBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteBizConditionResponseBodyData getData() {
        return this.data;
    }

    public DeleteBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DeleteBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for the current operation. Keep the S_ or T_ prefix and subsequent characters intact, and pass it to GetModelAsyncResult along with the original ProjectId, tenant, and operating user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14149</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static DeleteBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteBizConditionResponseBodyData self = new DeleteBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteBizConditionResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
