// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeNotificationTargetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeNotificationTargetsResponseBody body;

    public static DescribeNotificationTargetsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationTargetsResponse self = new DescribeNotificationTargetsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationTargetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeNotificationTargetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeNotificationTargetsResponse setBody(DescribeNotificationTargetsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeNotificationTargetsResponseBody getBody() {
        return this.body;
    }

}
