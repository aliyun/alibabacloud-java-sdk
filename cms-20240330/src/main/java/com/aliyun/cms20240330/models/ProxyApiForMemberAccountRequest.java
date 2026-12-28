// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ProxyApiForMemberAccountRequest extends TeaModel {
    /**
     * <p>The request parameters passed to the proxied API. The request body is a JSON object, and its fields depend on the API specified by proxyApi.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;MaxResults&quot;:10}</p>
     */
    @NameInMap("body")
    public String body;

    public static ProxyApiForMemberAccountRequest build(java.util.Map<String, ?> map) throws Exception {
        ProxyApiForMemberAccountRequest self = new ProxyApiForMemberAccountRequest();
        return TeaModel.build(map, self);
    }

    public ProxyApiForMemberAccountRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
