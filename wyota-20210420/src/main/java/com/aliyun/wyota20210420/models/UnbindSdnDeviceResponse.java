// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class UnbindSdnDeviceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UnbindSdnDeviceResponseBody body;

    public static UnbindSdnDeviceResponse build(java.util.Map<String, ?> map) throws Exception {
        UnbindSdnDeviceResponse self = new UnbindSdnDeviceResponse();
        return TeaModel.build(map, self);
    }

    public UnbindSdnDeviceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UnbindSdnDeviceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UnbindSdnDeviceResponse setBody(UnbindSdnDeviceResponseBody body) {
        this.body = body;
        return this;
    }
    public UnbindSdnDeviceResponseBody getBody() {
        return this.body;
    }

}
