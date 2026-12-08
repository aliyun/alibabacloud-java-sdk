// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceAttributeCheckResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FaceAttributeCheckResponseBody body;

    public static FaceAttributeCheckResponse build(java.util.Map<String, ?> map) throws Exception {
        FaceAttributeCheckResponse self = new FaceAttributeCheckResponse();
        return TeaModel.build(map, self);
    }

    public FaceAttributeCheckResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FaceAttributeCheckResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FaceAttributeCheckResponse setBody(FaceAttributeCheckResponseBody body) {
        this.body = body;
        return this;
    }
    public FaceAttributeCheckResponseBody getBody() {
        return this.body;
    }

}
