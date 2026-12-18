// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class DeleteDiskPoolResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDiskPoolResponseBody body;

    public static DeleteDiskPoolResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDiskPoolResponse self = new DeleteDiskPoolResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDiskPoolResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDiskPoolResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDiskPoolResponse setBody(DeleteDiskPoolResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDiskPoolResponseBody getBody() {
        return this.body;
    }

}
