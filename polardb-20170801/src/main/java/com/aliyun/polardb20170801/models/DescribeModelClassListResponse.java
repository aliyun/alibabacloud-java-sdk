// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeModelClassListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeModelClassListResponseBody body;

    public static DescribeModelClassListResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeModelClassListResponse self = new DescribeModelClassListResponse();
        return TeaModel.build(map, self);
    }

    public DescribeModelClassListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeModelClassListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeModelClassListResponse setBody(DescribeModelClassListResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeModelClassListResponseBody getBody() {
        return this.body;
    }

}
