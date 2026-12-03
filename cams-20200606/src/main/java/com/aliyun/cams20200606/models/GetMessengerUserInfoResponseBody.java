// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class GetMessengerUserInfoResponseBody extends TeaModel {
    /**
     * <p>The access denial details.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. Valid values:</p>
     * <ul>
     * <li><p>OK: The request is successful.</p>
     * </li>
     * <li><p>Other error codes. For more information, see <a href="https://help.aliyun.com/document_detail/196974.html">Error codes</a>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Name&quot;: &quot;Test&quot;}</p>
     */
    @NameInMap("Data")
    public GetMessengerUserInfoResponseBodyData data;

    /**
     * <p>The returned message.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A8831569-3D0E-5168-8E19-462ACF9DD568</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the operation is successful. Valid values:</p>
     * <ul>
     * <li><p>true: Successful.</p>
     * </li>
     * <li><p>false: Failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetMessengerUserInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMessengerUserInfoResponseBody self = new GetMessengerUserInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMessengerUserInfoResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetMessengerUserInfoResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetMessengerUserInfoResponseBody setData(GetMessengerUserInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMessengerUserInfoResponseBodyData getData() {
        return this.data;
    }

    public GetMessengerUserInfoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetMessengerUserInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMessengerUserInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMessengerUserInfoResponseBodyData extends TeaModel {
        /**
         * <p>The personnel ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The image URL.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;data&quot;:{&quot;is_silhouette&quot;:false,&quot;width&quot;:50,&quot;url&quot;:&quot;<a href="https://platform-lookaside.fbsbx.com/platform/profilepic/?eai=Aa4GrcPn_GreVmnksES-ikHy_fWLYbwACaaEnVMxMwYV0XtSBJqPtoqBUH4Z6RNXYEWVqqyuQ6_T&psid=25422133907435439&height=50&width=50&ext=1797389880&hash=Afugk9UPjVZkA-OkTjSoDlf-%22,%22height%22:50%7D%7D">https://platform-lookaside.fbsbx.com/platform/profilepic/?eai=Aa4GrcPn_GreVmnksES-ikHy_fWLYbwACaaEnVMxMwYV0XtSBJqPtoqBUH4Z6RNXYEWVqqyuQ6_T&amp;psid=25422133907435439&amp;height=50&amp;width=50&amp;ext=1797389880&amp;hash=Afugk9UPjVZkA-OkTjSoDlf-&quot;,&quot;height&quot;:50}}</a></p>
         */
        @NameInMap("Picture")
        public java.util.Map<String, ?> picture;

        public static GetMessengerUserInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMessengerUserInfoResponseBodyData self = new GetMessengerUserInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMessengerUserInfoResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMessengerUserInfoResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMessengerUserInfoResponseBodyData setPicture(java.util.Map<String, ?> picture) {
            this.picture = picture;
            return this;
        }
        public java.util.Map<String, ?> getPicture() {
            return this.picture;
        }

    }

}
