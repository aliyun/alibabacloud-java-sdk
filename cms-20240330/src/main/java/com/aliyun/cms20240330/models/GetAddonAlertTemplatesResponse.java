// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonAlertTemplatesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAddonAlertTemplatesResponseBody body;

    public static GetAddonAlertTemplatesResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAddonAlertTemplatesResponse self = new GetAddonAlertTemplatesResponse();
        return TeaModel.build(map, self);
    }

    public GetAddonAlertTemplatesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAddonAlertTemplatesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAddonAlertTemplatesResponse setBody(GetAddonAlertTemplatesResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAddonAlertTemplatesResponseBody getBody() {
        return this.body;
    }

}
