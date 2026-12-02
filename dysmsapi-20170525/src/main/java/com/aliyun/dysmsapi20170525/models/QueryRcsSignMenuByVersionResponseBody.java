// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRcsSignMenuByVersionResponseBody extends TeaModel {
    /**
     * <p>The details returned when access is denied.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the request. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The response data, which includes <code>MenuContent</code> (the menu content in JSON format).</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;MenuContent&quot;: &quot;{\n  &quot;menu&quot;: {\n    &quot;entries&quot;: [\n      {\n        &quot;reply&quot;: {\n          &quot;displayText&quot;: &quot;Business consultation&quot;,\n          &quot;postback&quot;: { &quot;data&quot;: &quot;e1f2a3b4-c5d6-7890-ef12-345678901234&quot; }\n        }\n      },\n      {\n        &quot;menu&quot;: {\n          &quot;displayText&quot;: &quot;More services&quot;,\n          &quot;entries&quot;: [\n            {\n              &quot;reply&quot;: {\n                &quot;displayText&quot;: &quot;Plan query&quot;,\n                &quot;postback&quot;: { &quot;data&quot;: &quot;f2a3b4c5-d6e7-8901-f234-567890123456&quot; }\n              }\n            }\n          ]\n        }\n      }\n    ]\n  }\n}&quot;
     *   }</p>
     */
    @NameInMap("Data")
    public java.util.Map<String, ?> data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the call is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The call is successful.</li>
     * <li><strong>false</strong>: The call fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryRcsSignMenuByVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryRcsSignMenuByVersionResponseBody self = new QueryRcsSignMenuByVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryRcsSignMenuByVersionResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryRcsSignMenuByVersionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryRcsSignMenuByVersionResponseBody setData(java.util.Map<String, ?> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, ?> getData() {
        return this.data;
    }

    public QueryRcsSignMenuByVersionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryRcsSignMenuByVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryRcsSignMenuByVersionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
