// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ExportCspmAiReportResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ExportCspmAiReportResponseBody body;

    public static ExportCspmAiReportResponse build(java.util.Map<String, ?> map) throws Exception {
        ExportCspmAiReportResponse self = new ExportCspmAiReportResponse();
        return TeaModel.build(map, self);
    }

    public ExportCspmAiReportResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ExportCspmAiReportResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ExportCspmAiReportResponse setBody(ExportCspmAiReportResponseBody body) {
        this.body = body;
        return this;
    }
    public ExportCspmAiReportResponseBody getBody() {
        return this.body;
    }

}
