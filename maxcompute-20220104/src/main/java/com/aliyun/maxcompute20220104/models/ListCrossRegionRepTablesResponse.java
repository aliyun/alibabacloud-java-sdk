// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListCrossRegionRepTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCrossRegionRepTablesResponseBody body;

    public static ListCrossRegionRepTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCrossRegionRepTablesResponse self = new ListCrossRegionRepTablesResponse();
        return TeaModel.build(map, self);
    }

    public ListCrossRegionRepTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCrossRegionRepTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCrossRegionRepTablesResponse setBody(ListCrossRegionRepTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCrossRegionRepTablesResponseBody getBody() {
        return this.body;
    }

}
