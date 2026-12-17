// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCspmAiReportHistoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCspmAiReportHistoryResponseBody body;

    public static ListCspmAiReportHistoryResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCspmAiReportHistoryResponse self = new ListCspmAiReportHistoryResponse();
        return TeaModel.build(map, self);
    }

    public ListCspmAiReportHistoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCspmAiReportHistoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCspmAiReportHistoryResponse setBody(ListCspmAiReportHistoryResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCspmAiReportHistoryResponseBody getBody() {
        return this.body;
    }

}
