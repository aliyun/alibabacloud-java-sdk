// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeNeedUpgradeDomainLimitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeNeedUpgradeDomainLimitResponseBody body;

    public static DescribeNeedUpgradeDomainLimitResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeNeedUpgradeDomainLimitResponse self = new DescribeNeedUpgradeDomainLimitResponse();
        return TeaModel.build(map, self);
    }

    public DescribeNeedUpgradeDomainLimitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeNeedUpgradeDomainLimitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeNeedUpgradeDomainLimitResponse setBody(DescribeNeedUpgradeDomainLimitResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeNeedUpgradeDomainLimitResponseBody getBody() {
        return this.body;
    }

}
