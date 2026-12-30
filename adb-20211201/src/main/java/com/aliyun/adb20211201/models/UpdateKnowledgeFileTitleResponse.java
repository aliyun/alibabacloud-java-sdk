// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeFileTitleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateKnowledgeFileTitleResponseBody body;

    public static UpdateKnowledgeFileTitleResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeFileTitleResponse self = new UpdateKnowledgeFileTitleResponse();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeFileTitleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateKnowledgeFileTitleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateKnowledgeFileTitleResponse setBody(UpdateKnowledgeFileTitleResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateKnowledgeFileTitleResponseBody getBody() {
        return this.body;
    }

}
