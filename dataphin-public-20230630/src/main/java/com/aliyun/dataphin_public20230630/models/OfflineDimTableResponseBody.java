// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDimTableResponseBody extends TeaModel {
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
    public OfflineDimTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation depends on the Success parameter and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the request. For asynchronous operations, refer to the Items[].ErrorMessage parameter returned by the GetModelAsyncResult operation for the failure cause of each object.</p>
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
     * <p>Indicates whether the request is successful. If the value is false, check the Code and Message parameters. For asynchronous operations, you must query the final status after the request is accepted.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static OfflineDimTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OfflineDimTableResponseBody self = new OfflineDimTableResponseBody();
        return TeaModel.build(map, self);
    }

    public OfflineDimTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OfflineDimTableResponseBody setData(OfflineDimTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OfflineDimTableResponseBodyData getData() {
        return this.data;
    }

    public OfflineDimTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public OfflineDimTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public OfflineDimTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public OfflineDimTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class OfflineDimTableResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and subsequent characters intact, and pass them to the GetModelAsyncResult operation along with the original ProjectId, tenant, and operating user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14153</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static OfflineDimTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OfflineDimTableResponseBodyData self = new OfflineDimTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OfflineDimTableResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
