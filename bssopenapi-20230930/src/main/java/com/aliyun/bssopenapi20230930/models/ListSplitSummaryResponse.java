// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListSplitSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSplitSummaryResponseBody body;

    public static ListSplitSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSplitSummaryResponse self = new ListSplitSummaryResponse();
        return TeaModel.build(map, self);
    }

    public ListSplitSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSplitSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSplitSummaryResponse setBody(ListSplitSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSplitSummaryResponseBody getBody() {
        return this.body;
    }

}
