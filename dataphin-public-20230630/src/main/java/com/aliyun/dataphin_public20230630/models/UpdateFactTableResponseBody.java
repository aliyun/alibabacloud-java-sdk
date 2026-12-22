// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateFactTableResponseBody extends TeaModel {
    /**
     * <p>请求结果码。请求失败时结合 Message 排查参数、权限或业务校验错误。</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>本次保存的事实表草稿标识。</p>
     */
    @NameInMap("Data")
    public UpdateFactTableResponseBodyData data;

    /**
     * <p>本次请求的 HTTP 状态码。业务是否成功以 Success 和具体操作结果为准。</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>请求结果说明。请求失败时请结合 Code 和 RequestId 定位问题。</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>本次请求的追踪 ID。排查接口错误时提供此值，不可用作模型 ID 或异步查询凭证。</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>本次请求是否成功。false 时检查 Code 和 Message。true 时读取 Data。</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateFactTableResponseBody self = new UpdateFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateFactTableResponseBody setData(UpdateFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateFactTableResponseBodyData getData() {
        return this.data;
    }

    public UpdateFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateFactTableResponseBodyData extends TeaModel {
        /**
         * <p>事实表 ID。调用 SubmitFactTable 时传给 ModelId。</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        public static UpdateFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableResponseBodyData self = new UpdateFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

    }

}
