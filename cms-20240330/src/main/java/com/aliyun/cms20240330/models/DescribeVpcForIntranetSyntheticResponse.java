// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeVpcForIntranetSyntheticResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeVpcForIntranetSyntheticResponseBody body;

    public static DescribeVpcForIntranetSyntheticResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeVpcForIntranetSyntheticResponse self = new DescribeVpcForIntranetSyntheticResponse();
        return TeaModel.build(map, self);
    }

    public DescribeVpcForIntranetSyntheticResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeVpcForIntranetSyntheticResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeVpcForIntranetSyntheticResponse setBody(DescribeVpcForIntranetSyntheticResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeVpcForIntranetSyntheticResponseBody getBody() {
        return this.body;
    }

}
