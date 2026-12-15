// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateAnalyzerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAnalyzerResponseBody body;

    public static CreateAnalyzerResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAnalyzerResponse self = new CreateAnalyzerResponse();
        return TeaModel.build(map, self);
    }

    public CreateAnalyzerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAnalyzerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAnalyzerResponse setBody(CreateAnalyzerResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAnalyzerResponseBody getBody() {
        return this.body;
    }

}
