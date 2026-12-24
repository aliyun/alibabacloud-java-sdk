// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpBatchCreateTasksResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpBatchCreateTasksResponseBody body;

    public static SddpBatchCreateTasksResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpBatchCreateTasksResponse self = new SddpBatchCreateTasksResponse();
        return TeaModel.build(map, self);
    }

    public SddpBatchCreateTasksResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpBatchCreateTasksResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpBatchCreateTasksResponse setBody(SddpBatchCreateTasksResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpBatchCreateTasksResponseBody getBody() {
        return this.body;
    }

}
