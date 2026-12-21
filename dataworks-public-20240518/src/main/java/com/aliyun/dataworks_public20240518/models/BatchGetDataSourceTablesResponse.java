// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class BatchGetDataSourceTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BatchGetDataSourceTablesResponseBody body;

    public static BatchGetDataSourceTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        BatchGetDataSourceTablesResponse self = new BatchGetDataSourceTablesResponse();
        return TeaModel.build(map, self);
    }

    public BatchGetDataSourceTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BatchGetDataSourceTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BatchGetDataSourceTablesResponse setBody(BatchGetDataSourceTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public BatchGetDataSourceTablesResponseBody getBody() {
        return this.body;
    }

}
