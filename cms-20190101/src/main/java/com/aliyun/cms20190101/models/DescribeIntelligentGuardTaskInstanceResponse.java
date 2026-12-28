// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeIntelligentGuardTaskInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeIntelligentGuardTaskInstanceResponseBody body;

    public static DescribeIntelligentGuardTaskInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentGuardTaskInstanceResponse self = new DescribeIntelligentGuardTaskInstanceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentGuardTaskInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeIntelligentGuardTaskInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeIntelligentGuardTaskInstanceResponse setBody(DescribeIntelligentGuardTaskInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeIntelligentGuardTaskInstanceResponseBody getBody() {
        return this.body;
    }

}
