// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class GetAuthorizationUrlResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <ul>
     * <li><p>A value of OK indicates that the request is successful.</p>
     * </li>
     * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/85198.html">Server API response codes</a>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The struct.</p>
     */
    @NameInMap("Data")
    public GetAuthorizationUrlResponseBodyData data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Request successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8906582E-6722</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAuthorizationUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAuthorizationUrlResponseBody self = new GetAuthorizationUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAuthorizationUrlResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAuthorizationUrlResponseBody setData(GetAuthorizationUrlResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAuthorizationUrlResponseBodyData getData() {
        return this.data;
    }

    public GetAuthorizationUrlResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAuthorizationUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAuthorizationUrlResponseBodyData extends TeaModel {
        /**
         * <p>The authorization URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://render.****.com/p/s/web-call-minapp/auth-bao?page=commauth/index&token=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJiaXpUeXBlIjoiQ29tbUF1dGgiLCJiaXpJZCI6IjVmNWZjNjAzZDQzMTQ0MWZiYTZiNjYzM2QyMjIyNzU0IiwiZXhwIjoxNjA4MTkxODQxfQ.5IvBj2nKgr60APtotaIB13vtPVrdsPQ6avIfWxte1pA&_env=prod">https://render.****.com/p/s/web-call-minapp/auth-bao?page=commauth/index&amp;token=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJiaXpUeXBlIjoiQ29tbUF1dGgiLCJiaXpJZCI6IjVmNWZjNjAzZDQzMTQ0MWZiYTZiNjYzM2QyMjIyNzU0IiwiZXhwIjoxNjA4MTkxODQxfQ.5IvBj2nKgr60APtotaIB13vtPVrdsPQ6avIfWxte1pA&amp;_env=prod</a></p>
         */
        @NameInMap("AuthorizationUrl")
        public String authorizationUrl;

        public static GetAuthorizationUrlResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAuthorizationUrlResponseBodyData self = new GetAuthorizationUrlResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAuthorizationUrlResponseBodyData setAuthorizationUrl(String authorizationUrl) {
            this.authorizationUrl = authorizationUrl;
            return this;
        }
        public String getAuthorizationUrl() {
            return this.authorizationUrl;
        }

    }

}
