// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class DeleteTemplateSignRelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTemplateSignRelResponseBody body;

    public static DeleteTemplateSignRelResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTemplateSignRelResponse self = new DeleteTemplateSignRelResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTemplateSignRelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTemplateSignRelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTemplateSignRelResponse setBody(DeleteTemplateSignRelResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTemplateSignRelResponseBody getBody() {
        return this.body;
    }

}
