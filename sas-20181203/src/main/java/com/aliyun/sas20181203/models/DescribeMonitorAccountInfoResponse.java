// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeMonitorAccountInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeMonitorAccountInfoResponseBody body;

    public static DescribeMonitorAccountInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeMonitorAccountInfoResponse self = new DescribeMonitorAccountInfoResponse();
        return TeaModel.build(map, self);
    }

    public DescribeMonitorAccountInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeMonitorAccountInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeMonitorAccountInfoResponse setBody(DescribeMonitorAccountInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeMonitorAccountInfoResponseBody getBody() {
        return this.body;
    }

}
