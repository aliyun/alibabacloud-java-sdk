// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAnalyzerResponseBody body;

    public static GetAnalyzerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzerResponse self = new GetAnalyzerResponse();
        return TeaModel.build(map, self);
    }

    public GetAnalyzerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAnalyzerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAnalyzerResponse setBody(GetAnalyzerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAnalyzerResponseBody getBody() {
        return this.body;
    }

}
