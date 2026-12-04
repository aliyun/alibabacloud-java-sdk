// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateMaterializedViewResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateMaterializedViewResponseBody body;

    public static CreateMaterializedViewResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateMaterializedViewResponse self = new CreateMaterializedViewResponse();
        return TeaModel.build(map, self);
    }

    public CreateMaterializedViewResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateMaterializedViewResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateMaterializedViewResponse setBody(CreateMaterializedViewResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateMaterializedViewResponseBody getBody() {
        return this.body;
    }

}
