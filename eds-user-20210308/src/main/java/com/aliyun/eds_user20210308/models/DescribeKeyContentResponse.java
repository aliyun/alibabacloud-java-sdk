// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeKeyContentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeKeyContentResponseBody body;

    public static DescribeKeyContentResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeKeyContentResponse self = new DescribeKeyContentResponse();
        return TeaModel.build(map, self);
    }

    public DescribeKeyContentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeKeyContentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeKeyContentResponse setBody(DescribeKeyContentResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeKeyContentResponseBody getBody() {
        return this.body;
    }

}
