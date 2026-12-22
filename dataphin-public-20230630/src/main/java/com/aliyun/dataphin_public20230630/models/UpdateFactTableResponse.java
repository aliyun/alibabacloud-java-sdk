// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateFactTableResponseBody body;

    public static UpdateFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateFactTableResponse self = new UpdateFactTableResponse();
        return TeaModel.build(map, self);
    }

    public UpdateFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateFactTableResponse setBody(UpdateFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateFactTableResponseBody getBody() {
        return this.body;
    }

}
