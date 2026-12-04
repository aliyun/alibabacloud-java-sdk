// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteMaterializedViewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteMaterializedViewResponseBody body;

    public static DeleteMaterializedViewResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteMaterializedViewResponse self = new DeleteMaterializedViewResponse();
        return TeaModel.build(map, self);
    }

    public DeleteMaterializedViewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteMaterializedViewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteMaterializedViewResponse setBody(DeleteMaterializedViewResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteMaterializedViewResponseBody getBody() {
        return this.body;
    }

}
