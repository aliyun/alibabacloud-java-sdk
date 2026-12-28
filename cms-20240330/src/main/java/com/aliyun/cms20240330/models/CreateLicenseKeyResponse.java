// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateLicenseKeyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLicenseKeyResponseBody body;

    public static CreateLicenseKeyResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLicenseKeyResponse self = new CreateLicenseKeyResponse();
        return TeaModel.build(map, self);
    }

    public CreateLicenseKeyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLicenseKeyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLicenseKeyResponse setBody(CreateLicenseKeyResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLicenseKeyResponseBody getBody() {
        return this.body;
    }

}
