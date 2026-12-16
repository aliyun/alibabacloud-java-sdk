// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeBinarySecurityPolicyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeBinarySecurityPolicyResponseBody body;

    public static DescribeBinarySecurityPolicyResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeBinarySecurityPolicyResponse self = new DescribeBinarySecurityPolicyResponse();
        return TeaModel.build(map, self);
    }

    public DescribeBinarySecurityPolicyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeBinarySecurityPolicyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeBinarySecurityPolicyResponse setBody(DescribeBinarySecurityPolicyResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeBinarySecurityPolicyResponseBody getBody() {
        return this.body;
    }

}
