// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message together with this code to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the saved atomic metric draft.</p>
     */
    @NameInMap("Data")
    public UpdateAtomicIndexResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation is determined by Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the request. If the request fails, check Code and RequestId together with this message to locate the issue.</p>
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

    public static UpdateAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAtomicIndexResponseBody self = new UpdateAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateAtomicIndexResponseBody setData(UpdateAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public UpdateAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the atomic metric. Pass this value to AtomicIndexId when calling SubmitAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        public static UpdateAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateAtomicIndexResponseBodyData self = new UpdateAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateAtomicIndexResponseBodyData setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

    }

}
