// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineFactTableResponseBody extends TeaModel {
    /**
     * <p>请求结果码。请求失败时结合 Message 排查参数、权限或业务校验错误。</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>受理结果。请保存 SubmissionId，调用 GetModelAsyncResult 查询最终状态。</p>
     */
    @NameInMap("Data")
    public OfflineFactTableResponseBodyData data;

    /**
     * <p>本次请求的 HTTP 状态码。业务是否成功以 Success 和具体操作结果为准。</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>请求结果说明。异步操作中各对象的失败原因另见 GetModelAsyncResult 返回的 Items[].ErrorMessage。</p>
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
     * <p>本次请求是否成功。false 时检查 Code 和 Message。异步操作受理成功后还须查询最终状态。</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static OfflineFactTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OfflineFactTableResponseBody self = new OfflineFactTableResponseBody();
        return TeaModel.build(map, self);
    }

    public OfflineFactTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OfflineFactTableResponseBody setData(OfflineFactTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OfflineFactTableResponseBodyData getData() {
        return this.data;
    }

    public OfflineFactTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public OfflineFactTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public OfflineFactTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public OfflineFactTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class OfflineFactTableResponseBodyData extends TeaModel {
        /**
         * <p>本次操作的异步查询凭证。完整保留 S_ 或 T_ 前缀和后续字符，连同原 ProjectId、租户和操作用户传给 GetModelAsyncResult。</p>
         * 
         * <strong>example:</strong>
         * <p>T_14151</p>
         */
        @NameInMap("SubmissionId")
        public String submissionId;

        public static OfflineFactTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OfflineFactTableResponseBodyData self = new OfflineFactTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OfflineFactTableResponseBodyData setSubmissionId(String submissionId) {
            this.submissionId = submissionId;
            return this;
        }
        public String getSubmissionId() {
            return this.submissionId;
        }

    }

}
