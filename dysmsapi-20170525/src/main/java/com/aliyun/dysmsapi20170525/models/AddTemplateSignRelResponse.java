// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class AddTemplateSignRelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddTemplateSignRelResponseBody body;

    public static AddTemplateSignRelResponse build(java.util.Map<String, ?> map) throws Exception {
        AddTemplateSignRelResponse self = new AddTemplateSignRelResponse();
        return TeaModel.build(map, self);
    }

    public AddTemplateSignRelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddTemplateSignRelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddTemplateSignRelResponse setBody(AddTemplateSignRelResponseBody body) {
        this.body = body;
        return this;
    }
    public AddTemplateSignRelResponseBody getBody() {
        return this.body;
    }

}
