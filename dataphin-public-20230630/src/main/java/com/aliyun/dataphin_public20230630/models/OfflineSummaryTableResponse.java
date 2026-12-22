// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineSummaryTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineSummaryTableResponseBody body;

    public static OfflineSummaryTableResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineSummaryTableResponse self = new OfflineSummaryTableResponse();
        return TeaModel.build(map, self);
    }

    public OfflineSummaryTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineSummaryTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineSummaryTableResponse setBody(OfflineSummaryTableResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineSummaryTableResponseBody getBody() {
        return this.body;
    }

}
