// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DownloadProtectedOriginalResponseBody extends TeaModel {
    /**
     * <p>请求成功时返回 SUCCESS，失败时返回对应的错误码。</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>本次鉴权后解封的字节。原件响应不应被缓存。</p>
     */
    @NameInMap("data")
    public DownloadProtectedOriginalResponseBodyData data;

    /**
     * <p>本次请求返回的 HTTP 状态码。</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>请求的处理结果。请求失败时，可结合 code 查看原因。</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>本次请求的唯一标识。排查问题时，请提供此 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>请求成功时返回 true，失败时返回 false。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static DownloadProtectedOriginalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DownloadProtectedOriginalResponseBody self = new DownloadProtectedOriginalResponseBody();
        return TeaModel.build(map, self);
    }

    public DownloadProtectedOriginalResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DownloadProtectedOriginalResponseBody setData(DownloadProtectedOriginalResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DownloadProtectedOriginalResponseBodyData getData() {
        return this.data;
    }

    public DownloadProtectedOriginalResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DownloadProtectedOriginalResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DownloadProtectedOriginalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DownloadProtectedOriginalResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DownloadProtectedOriginalResponseBodyData extends TeaModel {
        /**
         * <p>本次读取的资产 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>原件原始字节的标准 Base64 编码。</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

        /**
         * <p>供调用方保存时使用。</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

        public static DownloadProtectedOriginalResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DownloadProtectedOriginalResponseBodyData self = new DownloadProtectedOriginalResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DownloadProtectedOriginalResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public DownloadProtectedOriginalResponseBodyData setContentBase64(String contentBase64) {
            this.contentBase64 = contentBase64;
            return this;
        }
        public String getContentBase64() {
            return this.contentBase64;
        }

        public DownloadProtectedOriginalResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

    }

}
