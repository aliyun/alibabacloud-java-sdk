// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeUnusualDesktopUserResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeUnusualDesktopUserResponseBody body;

    public static DescribeUnusualDesktopUserResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeUnusualDesktopUserResponse self = new DescribeUnusualDesktopUserResponse();
        return TeaModel.build(map, self);
    }

    public DescribeUnusualDesktopUserResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeUnusualDesktopUserResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeUnusualDesktopUserResponse setBody(DescribeUnusualDesktopUserResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeUnusualDesktopUserResponseBody getBody() {
        return this.body;
    }

}
