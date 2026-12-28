// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeNotificationStrategyListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeNotificationStrategyListResponseBody body;

    public static DescribeNotificationStrategyListResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationStrategyListResponse self = new DescribeNotificationStrategyListResponse();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationStrategyListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeNotificationStrategyListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeNotificationStrategyListResponse setBody(DescribeNotificationStrategyListResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeNotificationStrategyListResponseBody getBody() {
        return this.body;
    }

}
