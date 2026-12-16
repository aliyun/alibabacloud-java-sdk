// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetVendorModulesPermissionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVendorModulesPermissionResponseBody body;

    public static GetVendorModulesPermissionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVendorModulesPermissionResponse self = new GetVendorModulesPermissionResponse();
        return TeaModel.build(map, self);
    }

    public GetVendorModulesPermissionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVendorModulesPermissionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVendorModulesPermissionResponse setBody(GetVendorModulesPermissionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVendorModulesPermissionResponseBody getBody() {
        return this.body;
    }

}
