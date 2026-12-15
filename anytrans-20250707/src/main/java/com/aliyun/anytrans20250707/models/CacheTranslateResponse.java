// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.anytrans20250707.models;

import com.aliyun.tea.*;

public class CacheTranslateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CacheTranslateResponseBody body;

    public static CacheTranslateResponse build(java.util.Map<String, ?> map) throws Exception {
        CacheTranslateResponse self = new CacheTranslateResponse();
        return TeaModel.build(map, self);
    }

    public CacheTranslateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CacheTranslateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CacheTranslateResponse setBody(CacheTranslateResponseBody body) {
        this.body = body;
        return this;
    }
    public CacheTranslateResponseBody getBody() {
        return this.body;
    }

}
