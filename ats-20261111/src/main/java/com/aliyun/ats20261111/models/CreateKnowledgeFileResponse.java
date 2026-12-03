// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateKnowledgeFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateKnowledgeFileResponseBody body;

    public static CreateKnowledgeFileResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeFileResponse self = new CreateKnowledgeFileResponse();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateKnowledgeFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateKnowledgeFileResponse setBody(CreateKnowledgeFileResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateKnowledgeFileResponseBody getBody() {
        return this.body;
    }

}
