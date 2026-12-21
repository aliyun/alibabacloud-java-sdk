// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDataSourceTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDataSourceTablesResponseBody body;

    public static ListDataSourceTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDataSourceTablesResponse self = new ListDataSourceTablesResponse();
        return TeaModel.build(map, self);
    }

    public ListDataSourceTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDataSourceTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDataSourceTablesResponse setBody(ListDataSourceTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDataSourceTablesResponseBody getBody() {
        return this.body;
    }

}
