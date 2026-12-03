// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SwitchOfficeSiteLoginResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SwitchOfficeSiteLoginResponseBody body;

    public static SwitchOfficeSiteLoginResponse build(java.util.Map<String, ?> map) throws Exception {
        SwitchOfficeSiteLoginResponse self = new SwitchOfficeSiteLoginResponse();
        return TeaModel.build(map, self);
    }

    public SwitchOfficeSiteLoginResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SwitchOfficeSiteLoginResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SwitchOfficeSiteLoginResponse setBody(SwitchOfficeSiteLoginResponseBody body) {
        this.body = body;
        return this;
    }
    public SwitchOfficeSiteLoginResponseBody getBody() {
        return this.body;
    }

}
