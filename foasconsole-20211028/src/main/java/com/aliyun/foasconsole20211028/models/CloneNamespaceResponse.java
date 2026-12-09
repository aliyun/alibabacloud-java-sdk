// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CloneNamespaceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CloneNamespaceResponseBody body;

    public static CloneNamespaceResponse build(java.util.Map<String, ?> map) throws Exception {
        CloneNamespaceResponse self = new CloneNamespaceResponse();
        return TeaModel.build(map, self);
    }

    public CloneNamespaceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CloneNamespaceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CloneNamespaceResponse setBody(CloneNamespaceResponseBody body) {
        this.body = body;
        return this;
    }
    public CloneNamespaceResponseBody getBody() {
        return this.body;
    }

}
