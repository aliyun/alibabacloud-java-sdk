// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateProjectStatusResponseBody body;

    public static UpdateProjectStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectStatusResponse self = new UpdateProjectStatusResponse();
        return TeaModel.build(map, self);
    }

    public UpdateProjectStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateProjectStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateProjectStatusResponse setBody(UpdateProjectStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateProjectStatusResponseBody getBody() {
        return this.body;
    }

}
