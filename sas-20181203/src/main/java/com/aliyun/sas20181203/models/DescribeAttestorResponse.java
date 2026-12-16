// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAttestorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAttestorResponseBody body;

    public static DescribeAttestorResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAttestorResponse self = new DescribeAttestorResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAttestorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAttestorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAttestorResponse setBody(DescribeAttestorResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAttestorResponseBody getBody() {
        return this.body;
    }

}
