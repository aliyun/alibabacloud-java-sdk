// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeOperateInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeOperateInfoResponseBody body;

    public static DescribeOperateInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeOperateInfoResponse self = new DescribeOperateInfoResponse();
        return TeaModel.build(map, self);
    }

    public DescribeOperateInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeOperateInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeOperateInfoResponse setBody(DescribeOperateInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeOperateInfoResponseBody getBody() {
        return this.body;
    }

}
