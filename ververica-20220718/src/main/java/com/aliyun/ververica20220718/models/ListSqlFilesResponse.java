// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListSqlFilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSqlFilesResponseBody body;

    public static ListSqlFilesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSqlFilesResponse self = new ListSqlFilesResponse();
        return TeaModel.build(map, self);
    }

    public ListSqlFilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSqlFilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSqlFilesResponse setBody(ListSqlFilesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSqlFilesResponseBody getBody() {
        return this.body;
    }

}
