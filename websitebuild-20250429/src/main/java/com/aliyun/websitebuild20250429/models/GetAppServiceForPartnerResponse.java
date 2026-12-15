// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppServiceForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAppServiceForPartnerResponseBody body;

    public static GetAppServiceForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAppServiceForPartnerResponse self = new GetAppServiceForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public GetAppServiceForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAppServiceForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAppServiceForPartnerResponse setBody(GetAppServiceForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAppServiceForPartnerResponseBody getBody() {
        return this.body;
    }

}
