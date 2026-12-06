// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class StartAppInstanceLoginForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public StartAppInstanceLoginForPartnerResponseBody body;

    public static StartAppInstanceLoginForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        StartAppInstanceLoginForPartnerResponse self = new StartAppInstanceLoginForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public StartAppInstanceLoginForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public StartAppInstanceLoginForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public StartAppInstanceLoginForPartnerResponse setBody(StartAppInstanceLoginForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public StartAppInstanceLoginForPartnerResponseBody getBody() {
        return this.body;
    }

}
