// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateAccountLabelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAccountLabelResponseBody body;

    public static UpdateAccountLabelResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAccountLabelResponse self = new UpdateAccountLabelResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAccountLabelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAccountLabelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAccountLabelResponse setBody(UpdateAccountLabelResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAccountLabelResponseBody getBody() {
        return this.body;
    }

}
