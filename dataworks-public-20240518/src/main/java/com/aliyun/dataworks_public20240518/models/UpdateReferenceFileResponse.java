// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateReferenceFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateReferenceFileResponseBody body;

    public static UpdateReferenceFileResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateReferenceFileResponse self = new UpdateReferenceFileResponse();
        return TeaModel.build(map, self);
    }

    public UpdateReferenceFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateReferenceFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateReferenceFileResponse setBody(UpdateReferenceFileResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateReferenceFileResponseBody getBody() {
        return this.body;
    }

}
