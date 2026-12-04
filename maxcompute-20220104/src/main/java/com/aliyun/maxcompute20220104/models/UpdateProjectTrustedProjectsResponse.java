// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectTrustedProjectsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateProjectTrustedProjectsResponseBody body;

    public static UpdateProjectTrustedProjectsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectTrustedProjectsResponse self = new UpdateProjectTrustedProjectsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateProjectTrustedProjectsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateProjectTrustedProjectsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateProjectTrustedProjectsResponse setBody(UpdateProjectTrustedProjectsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateProjectTrustedProjectsResponseBody getBody() {
        return this.body;
    }

}
