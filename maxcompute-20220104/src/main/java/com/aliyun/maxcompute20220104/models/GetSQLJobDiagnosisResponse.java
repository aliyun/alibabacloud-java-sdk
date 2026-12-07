// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSQLJobDiagnosisResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSQLJobDiagnosisResponseBody body;

    public static GetSQLJobDiagnosisResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSQLJobDiagnosisResponse self = new GetSQLJobDiagnosisResponse();
        return TeaModel.build(map, self);
    }

    public GetSQLJobDiagnosisResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSQLJobDiagnosisResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSQLJobDiagnosisResponse setBody(GetSQLJobDiagnosisResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSQLJobDiagnosisResponseBody getBody() {
        return this.body;
    }

}
