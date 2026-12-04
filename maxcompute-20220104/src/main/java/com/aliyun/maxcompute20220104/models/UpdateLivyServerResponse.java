// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateLivyServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateLivyServerResponseBody body;

    public static UpdateLivyServerResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateLivyServerResponse self = new UpdateLivyServerResponse();
        return TeaModel.build(map, self);
    }

    public UpdateLivyServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateLivyServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateLivyServerResponse setBody(UpdateLivyServerResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateLivyServerResponseBody getBody() {
        return this.body;
    }

}
