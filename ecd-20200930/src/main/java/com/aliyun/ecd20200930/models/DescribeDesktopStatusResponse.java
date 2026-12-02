// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeDesktopStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeDesktopStatusResponseBody body;

    public static DescribeDesktopStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeDesktopStatusResponse self = new DescribeDesktopStatusResponse();
        return TeaModel.build(map, self);
    }

    public DescribeDesktopStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeDesktopStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeDesktopStatusResponse setBody(DescribeDesktopStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeDesktopStatusResponseBody getBody() {
        return this.body;
    }

}
