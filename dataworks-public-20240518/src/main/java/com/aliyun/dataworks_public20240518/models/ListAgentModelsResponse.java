// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAgentModelsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAgentModelsResponseBody body;

    public static ListAgentModelsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAgentModelsResponse self = new ListAgentModelsResponse();
        return TeaModel.build(map, self);
    }

    public ListAgentModelsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAgentModelsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAgentModelsResponse setBody(ListAgentModelsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAgentModelsResponseBody getBody() {
        return this.body;
    }

}
