// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class LivyProxyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LivyProxyResponseBody body;

    public static LivyProxyResponse build(java.util.Map<String, ?> map) throws Exception {
        LivyProxyResponse self = new LivyProxyResponse();
        return TeaModel.build(map, self);
    }

    public LivyProxyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LivyProxyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LivyProxyResponse setBody(LivyProxyResponseBody body) {
        this.body = body;
        return this;
    }
    public LivyProxyResponseBody getBody() {
        return this.body;
    }

}
