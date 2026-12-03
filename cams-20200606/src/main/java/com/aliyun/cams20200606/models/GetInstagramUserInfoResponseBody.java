// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class GetInstagramUserInfoResponseBody extends TeaModel {
    /**
     * <p>The access denial details.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code.</p>
     * <ul>
     * <li><p>A return value of OK indicates that the request is successful.</p>
     * </li>
     * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/196974.html">Error codes</a>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data object.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Name&quot;: &quot;Test&quot;}</p>
     */
    @NameInMap("Data")
    public GetInstagramUserInfoResponseBodyData data;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Example value example value example value</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DED***</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The call is successful.</li>
     * <li><strong>false</strong>: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetInstagramUserInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInstagramUserInfoResponseBody self = new GetInstagramUserInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInstagramUserInfoResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetInstagramUserInfoResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetInstagramUserInfoResponseBody setData(GetInstagramUserInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetInstagramUserInfoResponseBodyData getData() {
        return this.data;
    }

    public GetInstagramUserInfoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetInstagramUserInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetInstagramUserInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetInstagramUserInfoResponseBodyData extends TeaModel {
        /**
         * <p>The ID.</p>
         * 
         * <strong>example:</strong>
         * <p>399393****</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The template name.</p>
         * 
         * <strong>example:</strong>
         * <p>Name</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>Name-Test</p>
         */
        @NameInMap("Username")
        public String username;

        public static GetInstagramUserInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInstagramUserInfoResponseBodyData self = new GetInstagramUserInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInstagramUserInfoResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetInstagramUserInfoResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetInstagramUserInfoResponseBodyData setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

}
