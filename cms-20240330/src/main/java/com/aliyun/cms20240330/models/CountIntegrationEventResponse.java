// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountIntegrationEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CountIntegrationEventResponseBody body;

    public static CountIntegrationEventResponse build(java.util.Map<String, ?> map) throws Exception {
        CountIntegrationEventResponse self = new CountIntegrationEventResponse();
        return TeaModel.build(map, self);
    }

    public CountIntegrationEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CountIntegrationEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CountIntegrationEventResponse setBody(CountIntegrationEventResponseBody body) {
        this.body = body;
        return this;
    }
    public CountIntegrationEventResponseBody getBody() {
        return this.body;
    }

}
