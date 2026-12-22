// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetSummaryTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSummaryTableResponseBody body;

    public static GetSummaryTableResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSummaryTableResponse self = new GetSummaryTableResponse();
        return TeaModel.build(map, self);
    }

    public GetSummaryTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSummaryTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSummaryTableResponse setBody(GetSummaryTableResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSummaryTableResponseBody getBody() {
        return this.body;
    }

}
