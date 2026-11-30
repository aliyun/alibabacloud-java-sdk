// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ModifyOfficeSiteSecurityProtectionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyOfficeSiteSecurityProtectionResponseBody body;

    public static ModifyOfficeSiteSecurityProtectionResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyOfficeSiteSecurityProtectionResponse self = new ModifyOfficeSiteSecurityProtectionResponse();
        return TeaModel.build(map, self);
    }

    public ModifyOfficeSiteSecurityProtectionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyOfficeSiteSecurityProtectionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyOfficeSiteSecurityProtectionResponse setBody(ModifyOfficeSiteSecurityProtectionResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyOfficeSiteSecurityProtectionResponseBody getBody() {
        return this.body;
    }

}
