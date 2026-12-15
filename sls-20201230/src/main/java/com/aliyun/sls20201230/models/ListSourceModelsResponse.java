// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListSourceModelsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSourceModelsResponseBody body;

    public static ListSourceModelsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSourceModelsResponse self = new ListSourceModelsResponse();
        return TeaModel.build(map, self);
    }

    public ListSourceModelsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSourceModelsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSourceModelsResponse setBody(ListSourceModelsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSourceModelsResponseBody getBody() {
        return this.body;
    }

}
