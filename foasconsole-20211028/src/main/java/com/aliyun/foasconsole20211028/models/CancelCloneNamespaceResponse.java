// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CancelCloneNamespaceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelCloneNamespaceResponseBody body;

    public static CancelCloneNamespaceResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelCloneNamespaceResponse self = new CancelCloneNamespaceResponse();
        return TeaModel.build(map, self);
    }

    public CancelCloneNamespaceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelCloneNamespaceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelCloneNamespaceResponse setBody(CancelCloneNamespaceResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelCloneNamespaceResponseBody getBody() {
        return this.body;
    }

}
