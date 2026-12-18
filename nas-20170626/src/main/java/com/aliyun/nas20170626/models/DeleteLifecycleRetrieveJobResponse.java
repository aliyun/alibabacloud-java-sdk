// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DeleteLifecycleRetrieveJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteLifecycleRetrieveJobResponseBody body;

    public static DeleteLifecycleRetrieveJobResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteLifecycleRetrieveJobResponse self = new DeleteLifecycleRetrieveJobResponse();
        return TeaModel.build(map, self);
    }

    public DeleteLifecycleRetrieveJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteLifecycleRetrieveJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteLifecycleRetrieveJobResponse setBody(DeleteLifecycleRetrieveJobResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteLifecycleRetrieveJobResponseBody getBody() {
        return this.body;
    }

}
