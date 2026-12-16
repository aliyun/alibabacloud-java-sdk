// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAutoFixConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAutoFixConfigResponseBody body;

    public static DescribeAutoFixConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAutoFixConfigResponse self = new DescribeAutoFixConfigResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAutoFixConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAutoFixConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAutoFixConfigResponse setBody(DescribeAutoFixConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAutoFixConfigResponseBody getBody() {
        return this.body;
    }

}
