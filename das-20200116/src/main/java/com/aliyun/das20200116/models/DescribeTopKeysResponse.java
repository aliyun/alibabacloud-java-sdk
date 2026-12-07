// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class DescribeTopKeysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeTopKeysResponseBody body;

    public static DescribeTopKeysResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeTopKeysResponse self = new DescribeTopKeysResponse();
        return TeaModel.build(map, self);
    }

    public DescribeTopKeysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeTopKeysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeTopKeysResponse setBody(DescribeTopKeysResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeTopKeysResponseBody getBody() {
        return this.body;
    }

}
