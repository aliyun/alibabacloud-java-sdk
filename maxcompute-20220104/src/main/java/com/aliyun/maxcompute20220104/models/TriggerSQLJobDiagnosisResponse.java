// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class TriggerSQLJobDiagnosisResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TriggerSQLJobDiagnosisResponseBody body;

    public static TriggerSQLJobDiagnosisResponse build(java.util.Map<String, ?> map) throws Exception {
        TriggerSQLJobDiagnosisResponse self = new TriggerSQLJobDiagnosisResponse();
        return TeaModel.build(map, self);
    }

    public TriggerSQLJobDiagnosisResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TriggerSQLJobDiagnosisResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TriggerSQLJobDiagnosisResponse setBody(TriggerSQLJobDiagnosisResponseBody body) {
        this.body = body;
        return this;
    }
    public TriggerSQLJobDiagnosisResponseBody getBody() {
        return this.body;
    }

}
