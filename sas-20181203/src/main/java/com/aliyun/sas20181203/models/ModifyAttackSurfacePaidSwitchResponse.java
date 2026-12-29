// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAttackSurfacePaidSwitchResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyAttackSurfacePaidSwitchResponseBody body;

    public static ModifyAttackSurfacePaidSwitchResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyAttackSurfacePaidSwitchResponse self = new ModifyAttackSurfacePaidSwitchResponse();
        return TeaModel.build(map, self);
    }

    public ModifyAttackSurfacePaidSwitchResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyAttackSurfacePaidSwitchResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyAttackSurfacePaidSwitchResponse setBody(ModifyAttackSurfacePaidSwitchResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyAttackSurfacePaidSwitchResponseBody getBody() {
        return this.body;
    }

}
