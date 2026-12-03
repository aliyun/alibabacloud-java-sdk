// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetKnowledgeFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetKnowledgeFileResponseBody body;

    public static GetKnowledgeFileResponse build(java.util.Map<String, ?> map) throws Exception {
        GetKnowledgeFileResponse self = new GetKnowledgeFileResponse();
        return TeaModel.build(map, self);
    }

    public GetKnowledgeFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetKnowledgeFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetKnowledgeFileResponse setBody(GetKnowledgeFileResponseBody body) {
        this.body = body;
        return this;
    }
    public GetKnowledgeFileResponseBody getBody() {
        return this.body;
    }

}
