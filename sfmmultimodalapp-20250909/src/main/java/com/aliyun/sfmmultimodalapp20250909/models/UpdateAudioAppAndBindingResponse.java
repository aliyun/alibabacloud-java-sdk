// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class UpdateAudioAppAndBindingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAudioAppAndBindingResponseBody body;

    public static UpdateAudioAppAndBindingResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAudioAppAndBindingResponse self = new UpdateAudioAppAndBindingResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAudioAppAndBindingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAudioAppAndBindingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAudioAppAndBindingResponse setBody(UpdateAudioAppAndBindingResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAudioAppAndBindingResponseBody getBody() {
        return this.body;
    }

}
