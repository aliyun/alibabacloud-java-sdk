// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListSummaryTablesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSummaryTablesResponseBody body;

    public static ListSummaryTablesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSummaryTablesResponse self = new ListSummaryTablesResponse();
        return TeaModel.build(map, self);
    }

    public ListSummaryTablesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSummaryTablesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSummaryTablesResponse setBody(ListSummaryTablesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSummaryTablesResponseBody getBody() {
        return this.body;
    }

}
