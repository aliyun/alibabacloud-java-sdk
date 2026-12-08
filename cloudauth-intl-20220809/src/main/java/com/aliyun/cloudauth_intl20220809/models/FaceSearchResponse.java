// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceSearchResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FaceSearchResponseBody body;

    public static FaceSearchResponse build(java.util.Map<String, ?> map) throws Exception {
        FaceSearchResponse self = new FaceSearchResponse();
        return TeaModel.build(map, self);
    }

    public FaceSearchResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FaceSearchResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FaceSearchResponse setBody(FaceSearchResponseBody body) {
        this.body = body;
        return this;
    }
    public FaceSearchResponseBody getBody() {
        return this.body;
    }

}
