// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class DeleteMissionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteMissionResponseBody body;

    public static DeleteMissionResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteMissionResponse self = new DeleteMissionResponse();
        return TeaModel.build(map, self);
    }

    public DeleteMissionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteMissionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteMissionResponse setBody(DeleteMissionResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteMissionResponseBody getBody() {
        return this.body;
    }

}
