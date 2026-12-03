// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DescribeStaticIPPriceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeStaticIPPriceResponseBody body;

    public static DescribeStaticIPPriceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeStaticIPPriceResponse self = new DescribeStaticIPPriceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeStaticIPPriceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeStaticIPPriceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeStaticIPPriceResponse setBody(DescribeStaticIPPriceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeStaticIPPriceResponseBody getBody() {
        return this.body;
    }

}
