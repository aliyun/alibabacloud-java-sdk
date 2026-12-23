// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateTagsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTagsResponseBody body;

    public static UpdateTagsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTagsResponse self = new UpdateTagsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTagsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTagsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTagsResponse setBody(UpdateTagsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTagsResponseBody getBody() {
        return this.body;
    }

}
