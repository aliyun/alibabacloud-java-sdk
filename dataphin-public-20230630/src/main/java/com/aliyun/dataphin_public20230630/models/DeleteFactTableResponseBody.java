// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteFactTableResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this field to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The acceptance result. Save the SubmissionId and call GetModelAsyncResult to query the final status.</p>
     */
    @NameInMap("Data")
    public DeleteFactTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on the Success field and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request result. For asynchronous operations, refer to the Items[].ErrorMessage returned by GetModelAsyncResult for the failure cause of each object.</p>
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
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. For asynchronous operations, you must also query the final status after the request is accepted.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteFactTableResponseBody self = new DeleteFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteFactTableResponseBody setData(DeleteFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteFactTableResponseBodyData getData() {
        return this.data;
    }

    public DeleteFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DeleteFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteFactTableResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and subsequent characters intact, and pass it to GetModelAsyncResult along with the original ProjectId, tenant, and operating user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14152</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static DeleteFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteFactTableResponseBodyData self = new DeleteFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteFactTableResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
