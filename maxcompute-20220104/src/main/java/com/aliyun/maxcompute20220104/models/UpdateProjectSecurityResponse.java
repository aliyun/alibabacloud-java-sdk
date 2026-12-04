// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectSecurityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateProjectSecurityResponseBody body;

    public static UpdateProjectSecurityResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectSecurityResponse self = new UpdateProjectSecurityResponse();
        return TeaModel.build(map, self);
    }

    public UpdateProjectSecurityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateProjectSecurityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateProjectSecurityResponse setBody(UpdateProjectSecurityResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateProjectSecurityResponseBody getBody() {
        return this.body;
    }

}
