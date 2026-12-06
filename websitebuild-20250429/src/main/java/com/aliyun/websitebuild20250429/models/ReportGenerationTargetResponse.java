// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ReportGenerationTargetResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ReportGenerationTargetResponseBody body;

    public static ReportGenerationTargetResponse build(java.util.Map<String, ?> map) throws Exception {
        ReportGenerationTargetResponse self = new ReportGenerationTargetResponse();
        return TeaModel.build(map, self);
    }

    public ReportGenerationTargetResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ReportGenerationTargetResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ReportGenerationTargetResponse setBody(ReportGenerationTargetResponseBody body) {
        this.body = body;
        return this;
    }
    public ReportGenerationTargetResponseBody getBody() {
        return this.body;
    }

}
