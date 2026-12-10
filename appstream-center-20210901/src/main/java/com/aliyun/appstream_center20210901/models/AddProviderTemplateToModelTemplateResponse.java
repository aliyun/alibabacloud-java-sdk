// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class AddProviderTemplateToModelTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddProviderTemplateToModelTemplateResponseBody body;

    public static AddProviderTemplateToModelTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        AddProviderTemplateToModelTemplateResponse self = new AddProviderTemplateToModelTemplateResponse();
        return TeaModel.build(map, self);
    }

    public AddProviderTemplateToModelTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddProviderTemplateToModelTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddProviderTemplateToModelTemplateResponse setBody(AddProviderTemplateToModelTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public AddProviderTemplateToModelTemplateResponseBody getBody() {
        return this.body;
    }

}
