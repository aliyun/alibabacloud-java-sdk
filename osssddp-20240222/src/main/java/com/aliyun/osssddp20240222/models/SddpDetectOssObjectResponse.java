// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDetectOssObjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpDetectOssObjectResponseBody body;

    public static SddpDetectOssObjectResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpDetectOssObjectResponse self = new SddpDetectOssObjectResponse();
        return TeaModel.build(map, self);
    }

    public SddpDetectOssObjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpDetectOssObjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpDetectOssObjectResponse setBody(SddpDetectOssObjectResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpDetectOssObjectResponseBody getBody() {
        return this.body;
    }

}
