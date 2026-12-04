// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class OperateOdpsCatalogResponseBody extends TeaModel {
    /**
     * <p>The response returned when the catalog API operation is successfully executed, including the HTTP status code, status text, response headers, and body.</p>
     */
    @NameInMap("data")
    public OperateOdpsCatalogResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>AccessDenied</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the API result. You can omit this field when the call is successful. For the status code of the catalog, see data.statusCode.</p>
     * 
     * <strong>example:</strong>
     * <p>403</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request, which can be used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>3B5C4DB9-6E9F-4D68-9BA1-4E516A7B42CE</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static OperateOdpsCatalogResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OperateOdpsCatalogResponseBody self = new OperateOdpsCatalogResponseBody();
        return TeaModel.build(map, self);
    }

    public OperateOdpsCatalogResponseBody setData(OperateOdpsCatalogResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OperateOdpsCatalogResponseBodyData getData() {
        return this.data;
    }

    public OperateOdpsCatalogResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public OperateOdpsCatalogResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public OperateOdpsCatalogResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public OperateOdpsCatalogResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class OperateOdpsCatalogResponseBodyData extends TeaModel {
        /**
         * <p>The body string returned by the catalog. The specific structure is determined by the target API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;semanticSpecs&quot;:[]}</p>
         */
        @NameInMap("body")
        public String body;

        /**
         * <p>The HTTP response headers returned by the catalog. The key is the header name and the value is the corresponding string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Content-Type&quot;:&quot;application/json; charset=utf-8&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The HTTP status text of the catalog response. This field can be empty if the response does not provide a status text.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The HTTP status code returned by the catalog API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("statusCode")
        public Integer statusCode;

        public static OperateOdpsCatalogResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OperateOdpsCatalogResponseBodyData self = new OperateOdpsCatalogResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OperateOdpsCatalogResponseBodyData setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public OperateOdpsCatalogResponseBodyData setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public OperateOdpsCatalogResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public OperateOdpsCatalogResponseBodyData setStatusCode(Integer statusCode) {
            this.statusCode = statusCode;
            return this;
        }
        public Integer getStatusCode() {
            return this.statusCode;
        }

    }

}
