// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ProxyApiForMemberAccountResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ProxyApiForMemberAccountResponseBody body;

    public static ProxyApiForMemberAccountResponse build(java.util.Map<String, ?> map) throws Exception {
        ProxyApiForMemberAccountResponse self = new ProxyApiForMemberAccountResponse();
        return TeaModel.build(map, self);
    }

    public ProxyApiForMemberAccountResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ProxyApiForMemberAccountResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ProxyApiForMemberAccountResponse setBody(ProxyApiForMemberAccountResponseBody body) {
        this.body = body;
        return this;
    }
    public ProxyApiForMemberAccountResponseBody getBody() {
        return this.body;
    }

}
