// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRdGlobalConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeRdGlobalConfigResponseBody body;

    public static DescribeRdGlobalConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeRdGlobalConfigResponse self = new DescribeRdGlobalConfigResponse();
        return TeaModel.build(map, self);
    }

    public DescribeRdGlobalConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeRdGlobalConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeRdGlobalConfigResponse setBody(DescribeRdGlobalConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeRdGlobalConfigResponseBody getBody() {
        return this.body;
    }

}
