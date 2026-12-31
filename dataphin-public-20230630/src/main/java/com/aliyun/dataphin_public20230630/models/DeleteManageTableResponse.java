// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteManageTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteManageTableResponseBody body;

    public static DeleteManageTableResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteManageTableResponse self = new DeleteManageTableResponse();
        return TeaModel.build(map, self);
    }

    public DeleteManageTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteManageTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteManageTableResponse setBody(DeleteManageTableResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteManageTableResponseBody getBody() {
        return this.body;
    }

}
