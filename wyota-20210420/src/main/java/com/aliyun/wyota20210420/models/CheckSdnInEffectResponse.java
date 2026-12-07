// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckSdnInEffectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckSdnInEffectResponseBody body;

    public static CheckSdnInEffectResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckSdnInEffectResponse self = new CheckSdnInEffectResponse();
        return TeaModel.build(map, self);
    }

    public CheckSdnInEffectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckSdnInEffectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckSdnInEffectResponse setBody(CheckSdnInEffectResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckSdnInEffectResponseBody getBody() {
        return this.body;
    }

}
