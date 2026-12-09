// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListConsumeSummaryResponseBody body;

    public static ListConsumeSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeSummaryResponse self = new ListConsumeSummaryResponse();
        return TeaModel.build(map, self);
    }

    public ListConsumeSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListConsumeSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListConsumeSummaryResponse setBody(ListConsumeSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public ListConsumeSummaryResponseBody getBody() {
        return this.body;
    }

}
