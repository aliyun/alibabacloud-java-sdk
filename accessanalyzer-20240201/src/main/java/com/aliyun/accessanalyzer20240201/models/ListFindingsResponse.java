// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListFindingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListFindingsResponseBody body;

    public static ListFindingsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListFindingsResponse self = new ListFindingsResponse();
        return TeaModel.build(map, self);
    }

    public ListFindingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListFindingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListFindingsResponse setBody(ListFindingsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListFindingsResponseBody getBody() {
        return this.body;
    }

}
