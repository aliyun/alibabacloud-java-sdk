// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDerivedIndexResponseBody body;

    public static DeleteDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDerivedIndexResponse self = new DeleteDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDerivedIndexResponse setBody(DeleteDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
