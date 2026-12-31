// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class HandleApprovalTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public HandleApprovalTaskResponseBody body;

    public static HandleApprovalTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        HandleApprovalTaskResponse self = new HandleApprovalTaskResponse();
        return TeaModel.build(map, self);
    }

    public HandleApprovalTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public HandleApprovalTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public HandleApprovalTaskResponse setBody(HandleApprovalTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public HandleApprovalTaskResponseBody getBody() {
        return this.body;
    }

}
