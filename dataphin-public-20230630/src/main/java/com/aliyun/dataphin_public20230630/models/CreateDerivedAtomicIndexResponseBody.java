// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateDerivedAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the draft derived atomic metric saved in this request.</p>
     */
    @NameInMap("Data")
    public CreateDerivedAtomicIndexResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on the Success field and the specific operation result.</p>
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

    public static CreateDerivedAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDerivedAtomicIndexResponseBody self = new CreateDerivedAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDerivedAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateDerivedAtomicIndexResponseBody setData(CreateDerivedAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateDerivedAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public CreateDerivedAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateDerivedAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateDerivedAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateDerivedAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateDerivedAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the derived atomic metric. Pass this value to AtomicIndexId when calling SubmitAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223538</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        public static CreateDerivedAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateDerivedAtomicIndexResponseBodyData self = new CreateDerivedAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateDerivedAtomicIndexResponseBodyData setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

    }

}
