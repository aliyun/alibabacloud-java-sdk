// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class EkycMinVerifyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EkycMinVerifyResponseBody body;

    public static EkycMinVerifyResponse build(java.util.Map<String, ?> map) throws Exception {
        EkycMinVerifyResponse self = new EkycMinVerifyResponse();
        return TeaModel.build(map, self);
    }

    public EkycMinVerifyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EkycMinVerifyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EkycMinVerifyResponse setBody(EkycMinVerifyResponseBody body) {
        this.body = body;
        return this;
    }
    public EkycMinVerifyResponseBody getBody() {
        return this.body;
    }

}
