// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpGetTemplateResponseBody body;

    public static SddpGetTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpGetTemplateResponse self = new SddpGetTemplateResponse();
        return TeaModel.build(map, self);
    }

    public SddpGetTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpGetTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpGetTemplateResponse setBody(SddpGetTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpGetTemplateResponseBody getBody() {
        return this.body;
    }

}
