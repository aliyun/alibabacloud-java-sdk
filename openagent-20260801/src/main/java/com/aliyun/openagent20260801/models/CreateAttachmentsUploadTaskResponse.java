// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class CreateAttachmentsUploadTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateAttachmentsUploadTaskResponseBody body;

    public static CreateAttachmentsUploadTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateAttachmentsUploadTaskResponse self = new CreateAttachmentsUploadTaskResponse();
        return TeaModel.build(map, self);
    }

    public CreateAttachmentsUploadTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateAttachmentsUploadTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateAttachmentsUploadTaskResponse setBody(CreateAttachmentsUploadTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateAttachmentsUploadTaskResponseBody getBody() {
        return this.body;
    }

}
