// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteFileDetectCustomEventNameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteFileDetectCustomEventNameResponseBody body;

    public static DeleteFileDetectCustomEventNameResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteFileDetectCustomEventNameResponse self = new DeleteFileDetectCustomEventNameResponse();
        return TeaModel.build(map, self);
    }

    public DeleteFileDetectCustomEventNameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteFileDetectCustomEventNameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteFileDetectCustomEventNameResponse setBody(DeleteFileDetectCustomEventNameResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteFileDetectCustomEventNameResponseBody getBody() {
        return this.body;
    }

}
