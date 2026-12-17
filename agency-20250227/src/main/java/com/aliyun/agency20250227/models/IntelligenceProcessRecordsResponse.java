// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceProcessRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public IntelligenceProcessRecordsResponseBody body;

    public static IntelligenceProcessRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceProcessRecordsResponse self = new IntelligenceProcessRecordsResponse();
        return TeaModel.build(map, self);
    }

    public IntelligenceProcessRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public IntelligenceProcessRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public IntelligenceProcessRecordsResponse setBody(IntelligenceProcessRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public IntelligenceProcessRecordsResponseBody getBody() {
        return this.body;
    }

}
