// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateDataSourceTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDataSourceTableResponseBody body;

    public static CreateDataSourceTableResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDataSourceTableResponse self = new CreateDataSourceTableResponse();
        return TeaModel.build(map, self);
    }

    public CreateDataSourceTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDataSourceTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDataSourceTableResponse setBody(CreateDataSourceTableResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDataSourceTableResponseBody getBody() {
        return this.body;
    }

}
