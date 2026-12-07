// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteCustomProxyServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteCustomProxyServerResponseBody body;

    public static DeleteCustomProxyServerResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomProxyServerResponse self = new DeleteCustomProxyServerResponse();
        return TeaModel.build(map, self);
    }

    public DeleteCustomProxyServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteCustomProxyServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteCustomProxyServerResponse setBody(DeleteCustomProxyServerResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteCustomProxyServerResponseBody getBody() {
        return this.body;
    }

}
