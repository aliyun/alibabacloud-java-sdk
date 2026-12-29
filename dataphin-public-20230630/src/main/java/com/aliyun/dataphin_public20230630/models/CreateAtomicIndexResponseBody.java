// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message to troubleshoot parameter, permission, or business validation errors.</p>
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
    public CreateAtomicIndexResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation depends on Success and the specific operation result.</p>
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

    public static CreateAtomicIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAtomicIndexResponseBody self = new CreateAtomicIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAtomicIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAtomicIndexResponseBody setData(CreateAtomicIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAtomicIndexResponseBodyData getData() {
        return this.data;
    }

    public CreateAtomicIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateAtomicIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAtomicIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAtomicIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAtomicIndexResponseBodyData extends TeaModel {
        /**
         * <p>The atomic metric ID. Pass it to AtomicIndexId when calling SubmitAtomicIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        public static CreateAtomicIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAtomicIndexResponseBodyData self = new CreateAtomicIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAtomicIndexResponseBodyData setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

    }

}
