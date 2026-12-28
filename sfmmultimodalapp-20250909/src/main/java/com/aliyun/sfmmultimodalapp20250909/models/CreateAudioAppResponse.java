// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class CreateAudioAppResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAudioAppResponseBody body;

    public static CreateAudioAppResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAudioAppResponse self = new CreateAudioAppResponse();
        return TeaModel.build(map, self);
    }

    public CreateAudioAppResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAudioAppResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAudioAppResponse setBody(CreateAudioAppResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAudioAppResponseBody getBody() {
        return this.body;
    }

}
