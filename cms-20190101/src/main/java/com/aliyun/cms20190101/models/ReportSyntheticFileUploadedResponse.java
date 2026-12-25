// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class ReportSyntheticFileUploadedResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ReportSyntheticFileUploadedResponseBody body;

    public static ReportSyntheticFileUploadedResponse build(java.util.Map<String, ?> map) throws Exception {
        ReportSyntheticFileUploadedResponse self = new ReportSyntheticFileUploadedResponse();
        return TeaModel.build(map, self);
    }

    public ReportSyntheticFileUploadedResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ReportSyntheticFileUploadedResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ReportSyntheticFileUploadedResponse setBody(ReportSyntheticFileUploadedResponseBody body) {
        this.body = body;
        return this;
    }
    public ReportSyntheticFileUploadedResponseBody getBody() {
        return this.body;
    }

}
