// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeIntelligentAuditConfigsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeIntelligentAuditConfigsResponseBody body;

    public static DescribeIntelligentAuditConfigsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentAuditConfigsResponse self = new DescribeIntelligentAuditConfigsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentAuditConfigsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeIntelligentAuditConfigsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeIntelligentAuditConfigsResponse setBody(DescribeIntelligentAuditConfigsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeIntelligentAuditConfigsResponseBody getBody() {
        return this.body;
    }

}
