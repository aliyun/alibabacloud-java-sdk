// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeSearchServerlessConfResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSearchServerlessConfResponseBody body;

    public static DescribeSearchServerlessConfResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSearchServerlessConfResponse self = new DescribeSearchServerlessConfResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSearchServerlessConfResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSearchServerlessConfResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSearchServerlessConfResponse setBody(DescribeSearchServerlessConfResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSearchServerlessConfResponseBody getBody() {
        return this.body;
    }

}
