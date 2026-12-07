// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class CancelSaseTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CancelSaseTasksResponseBody body;

    public static CancelSaseTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        CancelSaseTasksResponse self = new CancelSaseTasksResponse();
        return TeaModel.build(map, self);
    }

    public CancelSaseTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CancelSaseTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CancelSaseTasksResponse setBody(CancelSaseTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public CancelSaseTasksResponseBody getBody() {
        return this.body;
    }

}
