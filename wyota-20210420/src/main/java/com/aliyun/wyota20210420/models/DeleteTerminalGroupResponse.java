// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteTerminalGroupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTerminalGroupResponseBody body;

    public static DeleteTerminalGroupResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTerminalGroupResponse self = new DeleteTerminalGroupResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTerminalGroupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTerminalGroupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTerminalGroupResponse setBody(DeleteTerminalGroupResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTerminalGroupResponseBody getBody() {
        return this.body;
    }

}
