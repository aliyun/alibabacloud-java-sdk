// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class VerifyResourceOwnershipUniqueResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public VerifyResourceOwnershipUniqueResponseBody body;

    public static VerifyResourceOwnershipUniqueResponse build(java.util.Map<String, ?> map) throws Exception {
        VerifyResourceOwnershipUniqueResponse self = new VerifyResourceOwnershipUniqueResponse();
        return TeaModel.build(map, self);
    }

    public VerifyResourceOwnershipUniqueResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public VerifyResourceOwnershipUniqueResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public VerifyResourceOwnershipUniqueResponse setBody(VerifyResourceOwnershipUniqueResponseBody body) {
        this.body = body;
        return this;
    }
    public VerifyResourceOwnershipUniqueResponseBody getBody() {
        return this.body;
    }

}
