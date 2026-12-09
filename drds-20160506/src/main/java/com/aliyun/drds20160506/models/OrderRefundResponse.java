// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.drds20160506.models;

import com.aliyun.tea.*;

public class OrderRefundResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OrderRefundResponseBody body;

    public static OrderRefundResponse build(java.util.Map<String, ?> map) throws Exception {
        OrderRefundResponse self = new OrderRefundResponse();
        return TeaModel.build(map, self);
    }

    public OrderRefundResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OrderRefundResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OrderRefundResponse setBody(OrderRefundResponseBody body) {
        this.body = body;
        return this;
    }
    public OrderRefundResponseBody getBody() {
        return this.body;
    }

}
