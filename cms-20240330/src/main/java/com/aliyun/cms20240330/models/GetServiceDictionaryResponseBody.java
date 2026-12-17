// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetServiceDictionaryResponseBody extends TeaModel {
    /**
     * <p>The dictionary query result. The outer key is the application ID (PID), the inner key is the dictionary code, and the inner value is the text corresponding to the code.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;app1&quot;:{&quot;exc1&quot;:&quot;NullPointerException&quot;}}</p>
     */
    @NameInMap("data")
    public java.util.Map<String, ?> data;

    /**
     * <p>The ID of the request. You can use the request ID to locate and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>7c23e9a4-cd4b-4d9d-8fef-83d628fdc5a1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetServiceDictionaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetServiceDictionaryResponseBody self = new GetServiceDictionaryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetServiceDictionaryResponseBody setData(java.util.Map<String, ?> data) {
        this.data = data;
        return this;
    }
    public java.util.Map<String, ?> getData() {
        return this.data;
    }

    public GetServiceDictionaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
