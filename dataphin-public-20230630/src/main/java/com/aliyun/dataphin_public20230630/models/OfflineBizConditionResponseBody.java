// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineBizConditionResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this parameter to troubleshoot parameter, permission, or business validation errors.</p>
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
    public OfflineBizConditionResponseBodyData data;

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
     * <p>Indicates whether the request is successful. If the value is false, check Code and Message. After an asynchronous operation is accepted, you must still query the final status.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static OfflineBizConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OfflineBizConditionResponseBody self = new OfflineBizConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public OfflineBizConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OfflineBizConditionResponseBody setData(OfflineBizConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OfflineBizConditionResponseBodyData getData() {
        return this.data;
    }

    public OfflineBizConditionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public OfflineBizConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public OfflineBizConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public OfflineBizConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class OfflineBizConditionResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and the subsequent characters intact, and pass the credential to GetModelAsyncResult along with the original ProjectId, tenant, and operating user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14146</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static OfflineBizConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OfflineBizConditionResponseBodyData self = new OfflineBizConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OfflineBizConditionResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
