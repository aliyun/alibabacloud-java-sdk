// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDerivedIndexResponseBody extends TeaModel {
    /**
     * <p>The request result code. If the request fails, check parameter, permission, or business validation errors in combination with Message.</p>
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
    public OfflineDerivedIndexResponseBodyData data;

    /**
     * <p>The HTTP status code of this request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The request result description. For the failure reasons of each object in asynchronous operations, see Items[].ErrorMessage returned by GetModelAsyncResult.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The tracking ID of this request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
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

    public static OfflineDerivedIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OfflineDerivedIndexResponseBody self = new OfflineDerivedIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public OfflineDerivedIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OfflineDerivedIndexResponseBody setData(OfflineDerivedIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OfflineDerivedIndexResponseBodyData getData() {
        return this.data;
    }

    public OfflineDerivedIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public OfflineDerivedIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public OfflineDerivedIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public OfflineDerivedIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class OfflineDerivedIndexResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous query credential for this operation. Keep the S_ or T_ prefix and subsequent characters intact, and pass them to GetModelAsyncResult along with the original ProjectId, tenant, and operation user.</p>
         * 
         * <strong>example:</strong>
         * <p>T_14137</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static OfflineDerivedIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OfflineDerivedIndexResponseBodyData self = new OfflineDerivedIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OfflineDerivedIndexResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
