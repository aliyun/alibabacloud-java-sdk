// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzedResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAnalyzedResourceResponseBody body;

    public static GetAnalyzedResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzedResourceResponse self = new GetAnalyzedResourceResponse();
        return TeaModel.build(map, self);
    }

    public GetAnalyzedResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAnalyzedResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAnalyzedResourceResponse setBody(GetAnalyzedResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAnalyzedResourceResponseBody getBody() {
        return this.body;
    }

}
