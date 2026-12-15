// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteContextModelElementResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteContextModelElementResponseBody body;

    public static DeleteContextModelElementResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteContextModelElementResponse self = new DeleteContextModelElementResponse();
        return TeaModel.build(map, self);
    }

    public DeleteContextModelElementResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteContextModelElementResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteContextModelElementResponse setBody(DeleteContextModelElementResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteContextModelElementResponseBody getBody() {
        return this.body;
    }

}
