// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeSchedulingPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSchedulingPolicyResponseBody body;

    public static DescribeSchedulingPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSchedulingPolicyResponse self = new DescribeSchedulingPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSchedulingPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSchedulingPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSchedulingPolicyResponse setBody(DescribeSchedulingPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSchedulingPolicyResponseBody getBody() {
        return this.body;
    }

}
