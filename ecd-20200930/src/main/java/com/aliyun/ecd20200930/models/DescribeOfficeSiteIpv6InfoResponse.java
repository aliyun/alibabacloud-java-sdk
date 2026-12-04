// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeOfficeSiteIpv6InfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeOfficeSiteIpv6InfoResponseBody body;

    public static DescribeOfficeSiteIpv6InfoResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeOfficeSiteIpv6InfoResponse self = new DescribeOfficeSiteIpv6InfoResponse();
        return TeaModel.build(map, self);
    }

    public DescribeOfficeSiteIpv6InfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeOfficeSiteIpv6InfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeOfficeSiteIpv6InfoResponse setBody(DescribeOfficeSiteIpv6InfoResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeOfficeSiteIpv6InfoResponseBody getBody() {
        return this.body;
    }

}
