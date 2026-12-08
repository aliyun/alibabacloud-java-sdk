// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateModelOperatorServiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateModelOperatorServiceResponseBody body;

    public static CreateModelOperatorServiceResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateModelOperatorServiceResponse self = new CreateModelOperatorServiceResponse();
        return TeaModel.build(map, self);
    }

    public CreateModelOperatorServiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateModelOperatorServiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateModelOperatorServiceResponse setBody(CreateModelOperatorServiceResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateModelOperatorServiceResponseBody getBody() {
        return this.body;
    }

}
