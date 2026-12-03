// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveOrgChildrenResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveOrgChildrenResponseBody body;

    public static RemoveOrgChildrenResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveOrgChildrenResponse self = new RemoveOrgChildrenResponse();
        return TeaModel.build(map, self);
    }

    public RemoveOrgChildrenResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveOrgChildrenResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveOrgChildrenResponse setBody(RemoveOrgChildrenResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveOrgChildrenResponseBody getBody() {
        return this.body;
    }

}
