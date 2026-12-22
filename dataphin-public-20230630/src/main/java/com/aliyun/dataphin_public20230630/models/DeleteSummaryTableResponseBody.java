// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteSummaryTableResponseBody extends TeaModel {
    /**
     * <p>The request result code. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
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
    public DeleteSummaryTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. Business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The request result description. For asynchronous operations, see Items[].ErrorMessage returned by GetModelAsyncResult for the failure cause of each object.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. For asynchronous operations, you must query the final status after the request is accepted.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteSummaryTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSummaryTableResponseBody self = new DeleteSummaryTableResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSummaryTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteSummaryTableResponseBody setData(DeleteSummaryTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteSummaryTableResponseBodyData getData() {
        return this.data;
    }

    public DeleteSummaryTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DeleteSummaryTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteSummaryTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteSummaryTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteSummaryTableResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and subsequent characters intact, and pass them to GetModelAsyncResult along with the original ProjectId, tenant, and operating user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14140</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static DeleteSummaryTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteSummaryTableResponseBodyData self = new DeleteSummaryTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteSummaryTableResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
