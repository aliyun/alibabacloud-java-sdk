// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCspmAiReportExportInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCspmAiReportExportInfoResponseBody body;

    public static GetCspmAiReportExportInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCspmAiReportExportInfoResponse self = new GetCspmAiReportExportInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetCspmAiReportExportInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCspmAiReportExportInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCspmAiReportExportInfoResponse setBody(GetCspmAiReportExportInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCspmAiReportExportInfoResponseBody getBody() {
        return this.body;
    }

}
