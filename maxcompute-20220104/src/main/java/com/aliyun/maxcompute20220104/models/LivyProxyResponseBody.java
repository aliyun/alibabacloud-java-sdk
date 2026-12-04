// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class LivyProxyResponseBody extends TeaModel {
    /**
     * <p>The status code, response headers, and response body returned by the Livy server.</p>
     */
    @NameInMap("data")
    public LivyProxyResponseBodyData data;

    /**
     * <p>The error code returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Bad Request</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid request parameter.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>688003E1-D1B4-5468-957E-2FFB3AC8D79B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static LivyProxyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        LivyProxyResponseBody self = new LivyProxyResponseBody();
        return TeaModel.build(map, self);
    }

    public LivyProxyResponseBody setData(LivyProxyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public LivyProxyResponseBodyData getData() {
        return this.data;
    }

    public LivyProxyResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public LivyProxyResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public LivyProxyResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public LivyProxyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class LivyProxyResponseBodyData extends TeaModel {
        /**
         * <p>The HTTP response body returned by the Livy server, encoded in Base64.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpZCI6MCwic3RhdGUiOiJpZGxlIiwia2luZCI6InB5c3BhcmsifQ==</p>
         */
        @NameInMap("body")
        public String body;

        /**
         * <p>The HTTP status code returned by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("code")
        public Integer code;

        /**
         * <p>The HTTP response headers returned by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Content-Type&quot;:&quot;application/json&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        public static LivyProxyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            LivyProxyResponseBodyData self = new LivyProxyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public LivyProxyResponseBodyData setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public LivyProxyResponseBodyData setCode(Integer code) {
            this.code = code;
            return this;
        }
        public Integer getCode() {
            return this.code;
        }

        public LivyProxyResponseBodyData setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

    }

}
