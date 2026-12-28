// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeSessionMessagesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSessionMessagesResponseBody body;

    public static DescribeSessionMessagesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSessionMessagesResponse self = new DescribeSessionMessagesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSessionMessagesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSessionMessagesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSessionMessagesResponse setBody(DescribeSessionMessagesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSessionMessagesResponseBody getBody() {
        return this.body;
    }

}
