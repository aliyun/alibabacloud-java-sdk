// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class DeleteCustomizedVoiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteCustomizedVoiceResponseBody body;

    public static DeleteCustomizedVoiceResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomizedVoiceResponse self = new DeleteCustomizedVoiceResponse();
        return TeaModel.build(map, self);
    }

    public DeleteCustomizedVoiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteCustomizedVoiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteCustomizedVoiceResponse setBody(DeleteCustomizedVoiceResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteCustomizedVoiceResponseBody getBody() {
        return this.body;
    }

}
