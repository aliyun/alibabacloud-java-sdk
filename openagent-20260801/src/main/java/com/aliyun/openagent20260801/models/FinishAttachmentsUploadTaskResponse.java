// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class FinishAttachmentsUploadTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FinishAttachmentsUploadTaskResponseBody body;

    public static FinishAttachmentsUploadTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        FinishAttachmentsUploadTaskResponse self = new FinishAttachmentsUploadTaskResponse();
        return TeaModel.build(map, self);
    }

    public FinishAttachmentsUploadTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FinishAttachmentsUploadTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FinishAttachmentsUploadTaskResponse setBody(FinishAttachmentsUploadTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public FinishAttachmentsUploadTaskResponseBody getBody() {
        return this.body;
    }

}
