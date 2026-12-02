// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeEndUserApplyCoordinateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeEndUserApplyCoordinateResponseBody body;

    public static DescribeEndUserApplyCoordinateResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeEndUserApplyCoordinateResponse self = new DescribeEndUserApplyCoordinateResponse();
        return TeaModel.build(map, self);
    }

    public DescribeEndUserApplyCoordinateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeEndUserApplyCoordinateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeEndUserApplyCoordinateResponse setBody(DescribeEndUserApplyCoordinateResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeEndUserApplyCoordinateResponseBody getBody() {
        return this.body;
    }

}
