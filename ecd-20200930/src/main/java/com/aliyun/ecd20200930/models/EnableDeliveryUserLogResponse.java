// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class EnableDeliveryUserLogResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableDeliveryUserLogResponseBody body;

    public static EnableDeliveryUserLogResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableDeliveryUserLogResponse self = new EnableDeliveryUserLogResponse();
        return TeaModel.build(map, self);
    }

    public EnableDeliveryUserLogResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableDeliveryUserLogResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableDeliveryUserLogResponse setBody(EnableDeliveryUserLogResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableDeliveryUserLogResponseBody getBody() {
        return this.body;
    }

}
