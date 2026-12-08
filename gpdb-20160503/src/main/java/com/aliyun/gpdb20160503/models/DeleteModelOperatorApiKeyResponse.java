// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorApiKeyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteModelOperatorApiKeyResponseBody body;

    public static DeleteModelOperatorApiKeyResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorApiKeyResponse self = new DeleteModelOperatorApiKeyResponse();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorApiKeyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteModelOperatorApiKeyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteModelOperatorApiKeyResponse setBody(DeleteModelOperatorApiKeyResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteModelOperatorApiKeyResponseBody getBody() {
        return this.body;
    }

}
