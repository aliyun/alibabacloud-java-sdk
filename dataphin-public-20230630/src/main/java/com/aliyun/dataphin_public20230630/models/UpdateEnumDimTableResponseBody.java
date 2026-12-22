// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateEnumDimTableResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the enumeration dimension table draft saved in the current request.</p>
     */
    @NameInMap("Data")
    public UpdateEnumDimTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the current request. The success of the business operation is determined by Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use this message together with Code and RequestId to locate the issue.</p>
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
     * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateEnumDimTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateEnumDimTableResponseBody self = new UpdateEnumDimTableResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateEnumDimTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateEnumDimTableResponseBody setData(UpdateEnumDimTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateEnumDimTableResponseBodyData getData() {
        return this.data;
    }

    public UpdateEnumDimTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateEnumDimTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateEnumDimTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateEnumDimTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateEnumDimTableResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the enumeration dimension table. Pass this value to ModelId when calling SubmitDimTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223501</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        public static UpdateEnumDimTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateEnumDimTableResponseBodyData self = new UpdateEnumDimTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateEnumDimTableResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

    }

}
