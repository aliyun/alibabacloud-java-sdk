// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateFileDetectCustomEventNameResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateFileDetectCustomEventNameResponseBody body;

    public static CreateFileDetectCustomEventNameResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateFileDetectCustomEventNameResponse self = new CreateFileDetectCustomEventNameResponse();
        return TeaModel.build(map, self);
    }

    public CreateFileDetectCustomEventNameResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateFileDetectCustomEventNameResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateFileDetectCustomEventNameResponse setBody(CreateFileDetectCustomEventNameResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateFileDetectCustomEventNameResponseBody getBody() {
        return this.body;
    }

}
