// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class SetLoginConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetLoginConfigResponseBody body;

    public static SetLoginConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        SetLoginConfigResponse self = new SetLoginConfigResponse();
        return TeaModel.build(map, self);
    }

    public SetLoginConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetLoginConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetLoginConfigResponse setBody(SetLoginConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public SetLoginConfigResponseBody getBody() {
        return this.body;
    }

}
