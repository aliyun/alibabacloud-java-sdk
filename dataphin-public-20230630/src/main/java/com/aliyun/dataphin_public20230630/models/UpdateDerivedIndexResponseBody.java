// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDerivedIndexResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, check Message along with this code to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The identifier of the derived metric draft saved in this request.</p>
     */
    @NameInMap("Data")
    public UpdateDerivedIndexResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The success of the business operation depends on the Success field and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. If the request fails, use this message along with Code and RequestId to locate the issue.</p>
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

    public static UpdateDerivedIndexResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateDerivedIndexResponseBody self = new UpdateDerivedIndexResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateDerivedIndexResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateDerivedIndexResponseBody setData(UpdateDerivedIndexResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateDerivedIndexResponseBodyData getData() {
        return this.data;
    }

    public UpdateDerivedIndexResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateDerivedIndexResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateDerivedIndexResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateDerivedIndexResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateDerivedIndexResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the derived metric. Add this ID to the DerivedIndexIdList array when calling SubmitDerivedIndex.</p>
         * 
         * <strong>example:</strong>
         * <p>223556</p>
         */
        @NameInMap("DerivedIndexId")
        public Long derivedIndexId;

        public static UpdateDerivedIndexResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateDerivedIndexResponseBodyData self = new UpdateDerivedIndexResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateDerivedIndexResponseBodyData setDerivedIndexId(Long derivedIndexId) {
            this.derivedIndexId = derivedIndexId;
            return this;
        }
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

    }

}
