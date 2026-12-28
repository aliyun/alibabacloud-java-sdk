// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeSecurityGroupForIntranetSyntheticResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSecurityGroupForIntranetSyntheticResponseBody body;

    public static DescribeSecurityGroupForIntranetSyntheticResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSecurityGroupForIntranetSyntheticResponse self = new DescribeSecurityGroupForIntranetSyntheticResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSecurityGroupForIntranetSyntheticResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSecurityGroupForIntranetSyntheticResponse setBody(DescribeSecurityGroupForIntranetSyntheticResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSecurityGroupForIntranetSyntheticResponseBody getBody() {
        return this.body;
    }

}
