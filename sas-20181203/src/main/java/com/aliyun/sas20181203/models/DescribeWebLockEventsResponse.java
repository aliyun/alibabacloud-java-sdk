// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockEventsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeWebLockEventsResponseBody body;

    public static DescribeWebLockEventsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockEventsResponse self = new DescribeWebLockEventsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockEventsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeWebLockEventsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeWebLockEventsResponse setBody(DescribeWebLockEventsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeWebLockEventsResponseBody getBody() {
        return this.body;
    }

}
