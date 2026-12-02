// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreatePostTransferLogToSlsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreatePostTransferLogToSlsResponseBody body;

    public static CreatePostTransferLogToSlsResponse build(java.util.Map<String, ?> map) throws Exception {
        CreatePostTransferLogToSlsResponse self = new CreatePostTransferLogToSlsResponse();
        return TeaModel.build(map, self);
    }

    public CreatePostTransferLogToSlsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreatePostTransferLogToSlsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreatePostTransferLogToSlsResponse setBody(CreatePostTransferLogToSlsResponseBody body) {
        this.body = body;
        return this;
    }
    public CreatePostTransferLogToSlsResponseBody getBody() {
        return this.body;
    }

}
