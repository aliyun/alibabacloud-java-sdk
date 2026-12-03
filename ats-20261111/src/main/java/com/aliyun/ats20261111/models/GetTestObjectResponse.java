// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetTestObjectResponseBody body;

    public static GetTestObjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectResponse self = new GetTestObjectResponse();
        return TeaModel.build(map, self);
    }

    public GetTestObjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetTestObjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetTestObjectResponse setBody(GetTestObjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetTestObjectResponseBody getBody() {
        return this.body;
    }

}
