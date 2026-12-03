// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class SetLocationInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetLocationInfoResponseBody body;

    public static SetLocationInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        SetLocationInfoResponse self = new SetLocationInfoResponse();
        return TeaModel.build(map, self);
    }

    public SetLocationInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetLocationInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetLocationInfoResponse setBody(SetLocationInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public SetLocationInfoResponseBody getBody() {
        return this.body;
    }

}
