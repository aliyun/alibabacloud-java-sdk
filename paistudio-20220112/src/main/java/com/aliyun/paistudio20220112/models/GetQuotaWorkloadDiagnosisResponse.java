// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class GetQuotaWorkloadDiagnosisResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetQuotaWorkloadDiagnosisResponseBody body;

    public static GetQuotaWorkloadDiagnosisResponse build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaWorkloadDiagnosisResponse self = new GetQuotaWorkloadDiagnosisResponse();
        return TeaModel.build(map, self);
    }

    public GetQuotaWorkloadDiagnosisResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetQuotaWorkloadDiagnosisResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetQuotaWorkloadDiagnosisResponse setBody(GetQuotaWorkloadDiagnosisResponseBody body) {
        this.body = body;
        return this;
    }
    public GetQuotaWorkloadDiagnosisResponseBody getBody() {
        return this.body;
    }

}
