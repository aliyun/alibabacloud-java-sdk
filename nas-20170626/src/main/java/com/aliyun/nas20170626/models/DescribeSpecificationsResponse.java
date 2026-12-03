// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DescribeSpecificationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSpecificationsResponseBody body;

    public static DescribeSpecificationsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSpecificationsResponse self = new DescribeSpecificationsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSpecificationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSpecificationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSpecificationsResponse setBody(DescribeSpecificationsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSpecificationsResponseBody getBody() {
        return this.body;
    }

}
