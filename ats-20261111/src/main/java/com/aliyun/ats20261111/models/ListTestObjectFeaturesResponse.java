// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectFeaturesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTestObjectFeaturesResponseBody body;

    public static ListTestObjectFeaturesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectFeaturesResponse self = new ListTestObjectFeaturesResponse();
        return TeaModel.build(map, self);
    }

    public ListTestObjectFeaturesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTestObjectFeaturesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTestObjectFeaturesResponse setBody(ListTestObjectFeaturesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTestObjectFeaturesResponseBody getBody() {
        return this.body;
    }

}
