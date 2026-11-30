// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class EnableSearchServerlessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableSearchServerlessResponseBody body;

    public static EnableSearchServerlessResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableSearchServerlessResponse self = new EnableSearchServerlessResponse();
        return TeaModel.build(map, self);
    }

    public EnableSearchServerlessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableSearchServerlessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableSearchServerlessResponse setBody(EnableSearchServerlessResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableSearchServerlessResponseBody getBody() {
        return this.body;
    }

}
