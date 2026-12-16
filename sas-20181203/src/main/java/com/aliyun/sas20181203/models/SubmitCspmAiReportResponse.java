// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitCspmAiReportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitCspmAiReportResponseBody body;

    public static SubmitCspmAiReportResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitCspmAiReportResponse self = new SubmitCspmAiReportResponse();
        return TeaModel.build(map, self);
    }

    public SubmitCspmAiReportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitCspmAiReportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitCspmAiReportResponse setBody(SubmitCspmAiReportResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitCspmAiReportResponseBody getBody() {
        return this.body;
    }

}
