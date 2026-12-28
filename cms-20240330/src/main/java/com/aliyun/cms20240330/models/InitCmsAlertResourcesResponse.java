// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitCmsAlertResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InitCmsAlertResourcesResponseBody body;

    public static InitCmsAlertResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        InitCmsAlertResourcesResponse self = new InitCmsAlertResourcesResponse();
        return TeaModel.build(map, self);
    }

    public InitCmsAlertResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InitCmsAlertResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InitCmsAlertResourcesResponse setBody(InitCmsAlertResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public InitCmsAlertResourcesResponseBody getBody() {
        return this.body;
    }

}
