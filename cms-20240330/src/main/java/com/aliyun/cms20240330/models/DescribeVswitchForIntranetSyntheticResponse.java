// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeVswitchForIntranetSyntheticResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeVswitchForIntranetSyntheticResponseBody body;

    public static DescribeVswitchForIntranetSyntheticResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeVswitchForIntranetSyntheticResponse self = new DescribeVswitchForIntranetSyntheticResponse();
        return TeaModel.build(map, self);
    }

    public DescribeVswitchForIntranetSyntheticResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeVswitchForIntranetSyntheticResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeVswitchForIntranetSyntheticResponse setBody(DescribeVswitchForIntranetSyntheticResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeVswitchForIntranetSyntheticResponseBody getBody() {
        return this.body;
    }

}
