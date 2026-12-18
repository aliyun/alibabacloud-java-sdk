// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppTranslateConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAppTranslateConfigResponseBody body;

    public static GetAppTranslateConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAppTranslateConfigResponse self = new GetAppTranslateConfigResponse();
        return TeaModel.build(map, self);
    }

    public GetAppTranslateConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAppTranslateConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAppTranslateConfigResponse setBody(GetAppTranslateConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAppTranslateConfigResponseBody getBody() {
        return this.body;
    }

}
