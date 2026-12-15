// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListContextModelsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListContextModelsResponseBody body;

    public static ListContextModelsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListContextModelsResponse self = new ListContextModelsResponse();
        return TeaModel.build(map, self);
    }

    public ListContextModelsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListContextModelsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListContextModelsResponse setBody(ListContextModelsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListContextModelsResponseBody getBody() {
        return this.body;
    }

}
