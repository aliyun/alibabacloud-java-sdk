// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateAutoMvProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAutoMvProjectResponseBody body;

    public static UpdateAutoMvProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAutoMvProjectResponse self = new UpdateAutoMvProjectResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAutoMvProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAutoMvProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAutoMvProjectResponse setBody(UpdateAutoMvProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAutoMvProjectResponseBody getBody() {
        return this.body;
    }

}
