// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class UpdateAppTranslateConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAppTranslateConfigResponseBody body;

    public static UpdateAppTranslateConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppTranslateConfigResponse self = new UpdateAppTranslateConfigResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAppTranslateConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAppTranslateConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAppTranslateConfigResponse setBody(UpdateAppTranslateConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAppTranslateConfigResponseBody getBody() {
        return this.body;
    }

}
