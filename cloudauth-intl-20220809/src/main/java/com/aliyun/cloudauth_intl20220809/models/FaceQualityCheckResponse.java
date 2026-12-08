// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceQualityCheckResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FaceQualityCheckResponseBody body;

    public static FaceQualityCheckResponse build(java.util.Map<String, ?> map) throws Exception {
        FaceQualityCheckResponse self = new FaceQualityCheckResponse();
        return TeaModel.build(map, self);
    }

    public FaceQualityCheckResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FaceQualityCheckResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FaceQualityCheckResponse setBody(FaceQualityCheckResponseBody body) {
        this.body = body;
        return this;
    }
    public FaceQualityCheckResponseBody getBody() {
        return this.body;
    }

}
