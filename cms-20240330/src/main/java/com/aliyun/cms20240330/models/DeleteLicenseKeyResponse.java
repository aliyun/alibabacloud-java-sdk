// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteLicenseKeyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteLicenseKeyResponseBody body;

    public static DeleteLicenseKeyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteLicenseKeyResponse self = new DeleteLicenseKeyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteLicenseKeyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteLicenseKeyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteLicenseKeyResponse setBody(DeleteLicenseKeyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteLicenseKeyResponseBody getBody() {
        return this.body;
    }

}
