// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteSourceModelElementResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSourceModelElementResponseBody body;

    public static DeleteSourceModelElementResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSourceModelElementResponse self = new DeleteSourceModelElementResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSourceModelElementResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSourceModelElementResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSourceModelElementResponse setBody(DeleteSourceModelElementResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSourceModelElementResponseBody getBody() {
        return this.body;
    }

}
