// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveWaIdsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveWaIdsResponseBody body;

    public static RemoveWaIdsResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveWaIdsResponse self = new RemoveWaIdsResponse();
        return TeaModel.build(map, self);
    }

    public RemoveWaIdsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveWaIdsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveWaIdsResponse setBody(RemoveWaIdsResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveWaIdsResponseBody getBody() {
        return this.body;
    }

}
