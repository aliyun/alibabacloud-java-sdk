// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorServiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteModelOperatorServiceResponseBody body;

    public static DeleteModelOperatorServiceResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorServiceResponse self = new DeleteModelOperatorServiceResponse();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorServiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteModelOperatorServiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteModelOperatorServiceResponse setBody(DeleteModelOperatorServiceResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteModelOperatorServiceResponseBody getBody() {
        return this.body;
    }

}
