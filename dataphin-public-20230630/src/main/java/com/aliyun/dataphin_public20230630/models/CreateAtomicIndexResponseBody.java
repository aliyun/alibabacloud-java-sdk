// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateAtomicIndexResponseBody extends TeaModel {
    /**
     * <p>请求结果码。请求失败时结合 Message 排查参数、权限或业务校验错误。</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>本次保存的原子指标草稿标识。</p>
     */
    @NameInMap("Data")
    public CreateAtomicIndexResponseBodyData data;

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
         * <p>原子指标 ID。调用 SubmitAtomicIndex 时传给 AtomicIndexId。</p>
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
