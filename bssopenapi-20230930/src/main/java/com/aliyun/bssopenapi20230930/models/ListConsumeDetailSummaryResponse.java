// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class ListConsumeDetailSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListConsumeDetailSummaryResponseBody body;

    public static ListConsumeDetailSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        ListConsumeDetailSummaryResponse self = new ListConsumeDetailSummaryResponse();
        return TeaModel.build(map, self);
    }

    public ListConsumeDetailSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListConsumeDetailSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListConsumeDetailSummaryResponse setBody(ListConsumeDetailSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public ListConsumeDetailSummaryResponseBody getBody() {
        return this.body;
    }

}
