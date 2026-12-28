// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeProductMetaResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeProductMetaResponseBody body;

    public static DescribeProductMetaResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeProductMetaResponse self = new DescribeProductMetaResponse();
        return TeaModel.build(map, self);
    }

    public DescribeProductMetaResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeProductMetaResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeProductMetaResponse setBody(DescribeProductMetaResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeProductMetaResponseBody getBody() {
        return this.body;
    }

}
