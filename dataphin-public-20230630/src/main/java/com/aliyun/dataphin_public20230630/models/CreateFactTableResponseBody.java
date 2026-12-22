// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateFactTableResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use this code together with the Message parameter to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the saved fact table draft.</p>
     */
    @NameInMap("Data")
    public CreateFactTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The business success depends on the Success parameter and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use this message together with the Code and RequestId parameters to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the request. Provide this value when you troubleshoot API errors. Do not use this value as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. If the value is false, check the Code and Message parameters. If the value is true, read the Data parameter.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateFactTableResponseBody self = new CreateFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateFactTableResponseBody setData(CreateFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateFactTableResponseBodyData getData() {
        return this.data;
    }

    public CreateFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateFactTableResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the fact table. Pass this value to the ModelId parameter when you call SubmitFactTable.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        public static CreateFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateFactTableResponseBodyData self = new CreateFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateFactTableResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

    }

}
