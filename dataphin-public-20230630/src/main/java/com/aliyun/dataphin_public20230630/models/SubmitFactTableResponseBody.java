// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitFactTableResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use Message to troubleshoot parameter, permission, or business validation errors.</p>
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
    public SubmitFactTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation is determined by Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the request. For asynchronous operations, see Items[].ErrorMessage returned by GetModelAsyncResult for the failure cause of each object.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of the request. Provide this value when you troubleshoot API errors. Do not use this value as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. After an asynchronous operation is accepted, you must query the final status.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitFactTableResponseBody self = new SubmitFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SubmitFactTableResponseBody setData(SubmitFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitFactTableResponseBodyData getData() {
        return this.data;
    }

    public SubmitFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public SubmitFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SubmitFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SubmitFactTableResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and the subsequent characters intact, and pass this value to GetModelAsyncResult along with the original ProjectId, tenant, and operation user.</p>
         * 
         * <strong>example:</strong>
         * <p>S_7357552985314048</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static SubmitFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitFactTableResponseBodyData self = new SubmitFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitFactTableResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
