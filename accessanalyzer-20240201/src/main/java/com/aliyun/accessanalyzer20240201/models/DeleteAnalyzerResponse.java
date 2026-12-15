// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteAnalyzerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteAnalyzerResponseBody body;

    public static DeleteAnalyzerResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteAnalyzerResponse self = new DeleteAnalyzerResponse();
        return TeaModel.build(map, self);
    }

    public DeleteAnalyzerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteAnalyzerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteAnalyzerResponse setBody(DeleteAnalyzerResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteAnalyzerResponseBody getBody() {
        return this.body;
    }

}
