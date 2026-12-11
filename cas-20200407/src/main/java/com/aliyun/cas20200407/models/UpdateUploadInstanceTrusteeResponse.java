// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class UpdateUploadInstanceTrusteeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateUploadInstanceTrusteeResponseBody body;

    public static UpdateUploadInstanceTrusteeResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateUploadInstanceTrusteeResponse self = new UpdateUploadInstanceTrusteeResponse();
        return TeaModel.build(map, self);
    }

    public UpdateUploadInstanceTrusteeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateUploadInstanceTrusteeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateUploadInstanceTrusteeResponse setBody(UpdateUploadInstanceTrusteeResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateUploadInstanceTrusteeResponseBody getBody() {
        return this.body;
    }

}
