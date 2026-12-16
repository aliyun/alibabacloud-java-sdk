// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAutoFixVulListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAutoFixVulListResponseBody body;

    public static DescribeAutoFixVulListResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAutoFixVulListResponse self = new DescribeAutoFixVulListResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAutoFixVulListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAutoFixVulListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAutoFixVulListResponse setBody(DescribeAutoFixVulListResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAutoFixVulListResponseBody getBody() {
        return this.body;
    }

}
