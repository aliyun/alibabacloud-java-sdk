// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ProxyApiForMemberAccountResponseBody extends TeaModel {
    /**
     * <p>The response content of the proxied API, returned as a JSON string. Exceptions captured during proxy execution are also serialized into this field.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;body&quot;:{&quot;requestId&quot;:&quot;B8E87A64-C589-53F2-A710-EB6D1D0C69E4&quot;,&quot;tagKeys&quot;:[&quot;test_key&quot;]},&quot;headers&quot;:{&quot;content-type&quot;:&quot;application/json&quot;},&quot;statusCode&quot;:200}</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>D4E8B2C1-6F3A-52D7-9C40-81A57E2F6B94</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ProxyApiForMemberAccountResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ProxyApiForMemberAccountResponseBody self = new ProxyApiForMemberAccountResponseBody();
        return TeaModel.build(map, self);
    }

    public ProxyApiForMemberAccountResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public ProxyApiForMemberAccountResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
