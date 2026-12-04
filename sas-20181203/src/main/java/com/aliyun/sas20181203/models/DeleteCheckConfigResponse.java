// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteCheckConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteCheckConfigResponseBody body;

    public static DeleteCheckConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteCheckConfigResponse self = new DeleteCheckConfigResponse();
        return TeaModel.build(map, self);
    }

    public DeleteCheckConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteCheckConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteCheckConfigResponse setBody(DeleteCheckConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteCheckConfigResponseBody getBody() {
        return this.body;
    }

}
