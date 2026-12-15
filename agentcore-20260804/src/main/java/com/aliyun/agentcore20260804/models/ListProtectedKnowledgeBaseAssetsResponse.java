// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListProtectedKnowledgeBaseAssetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListProtectedKnowledgeBaseAssetsResponseBody body;

    public static ListProtectedKnowledgeBaseAssetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListProtectedKnowledgeBaseAssetsResponse self = new ListProtectedKnowledgeBaseAssetsResponse();
        return TeaModel.build(map, self);
    }

    public ListProtectedKnowledgeBaseAssetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListProtectedKnowledgeBaseAssetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListProtectedKnowledgeBaseAssetsResponse setBody(ListProtectedKnowledgeBaseAssetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListProtectedKnowledgeBaseAssetsResponseBody getBody() {
        return this.body;
    }

}
