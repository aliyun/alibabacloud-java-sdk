// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.acc20240402.models;

import com.aliyun.tea.*;

public class MatchImageCacheResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public MatchImageCacheResponseBody body;

    public static MatchImageCacheResponse build(java.util.Map<String, ?> map) throws Exception {
        MatchImageCacheResponse self = new MatchImageCacheResponse();
        return TeaModel.build(map, self);
    }

    public MatchImageCacheResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public MatchImageCacheResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public MatchImageCacheResponse setBody(MatchImageCacheResponseBody body) {
        this.body = body;
        return this;
    }
    public MatchImageCacheResponseBody getBody() {
        return this.body;
    }

}
