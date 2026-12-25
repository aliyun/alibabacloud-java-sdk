// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class DetectOssObjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DetectOssObjectResponseBody body;

    public static DetectOssObjectResponse build(java.util.Map<String, ?> map) throws Exception {
        DetectOssObjectResponse self = new DetectOssObjectResponse();
        return TeaModel.build(map, self);
    }

    public DetectOssObjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DetectOssObjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DetectOssObjectResponse setBody(DetectOssObjectResponseBody body) {
        this.body = body;
        return this;
    }
    public DetectOssObjectResponseBody getBody() {
        return this.body;
    }

}
