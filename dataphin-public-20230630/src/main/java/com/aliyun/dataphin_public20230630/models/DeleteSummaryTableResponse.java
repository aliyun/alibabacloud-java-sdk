// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteSummaryTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSummaryTableResponseBody body;

    public static DeleteSummaryTableResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSummaryTableResponse self = new DeleteSummaryTableResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSummaryTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSummaryTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSummaryTableResponse setBody(DeleteSummaryTableResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSummaryTableResponseBody getBody() {
        return this.body;
    }

}
