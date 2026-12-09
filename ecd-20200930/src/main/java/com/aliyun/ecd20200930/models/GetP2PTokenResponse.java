// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetP2PTokenResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetP2PTokenResponseBody body;

    public static GetP2PTokenResponse build(java.util.Map<String, ?> map) throws Exception {
        GetP2PTokenResponse self = new GetP2PTokenResponse();
        return TeaModel.build(map, self);
    }

    public GetP2PTokenResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetP2PTokenResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetP2PTokenResponse setBody(GetP2PTokenResponseBody body) {
        this.body = body;
        return this;
    }
    public GetP2PTokenResponseBody getBody() {
        return this.body;
    }

}
