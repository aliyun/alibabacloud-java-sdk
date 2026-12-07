// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDiagnosisCountResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDiagnosisCountResponseBody body;

    public static GetDiagnosisCountResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDiagnosisCountResponse self = new GetDiagnosisCountResponse();
        return TeaModel.build(map, self);
    }

    public GetDiagnosisCountResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDiagnosisCountResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDiagnosisCountResponse setBody(GetDiagnosisCountResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDiagnosisCountResponseBody getBody() {
        return this.body;
    }

}
