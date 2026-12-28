// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListLicenseKeysResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListLicenseKeysResponseBody body;

    public static ListLicenseKeysResponse build(java.util.Map<String, ?> map) throws Exception {
        ListLicenseKeysResponse self = new ListLicenseKeysResponse();
        return TeaModel.build(map, self);
    }

    public ListLicenseKeysResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListLicenseKeysResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListLicenseKeysResponse setBody(ListLicenseKeysResponseBody body) {
        this.body = body;
        return this;
    }
    public ListLicenseKeysResponseBody getBody() {
        return this.body;
    }

}
