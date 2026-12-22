// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateCompositeBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateCompositeBizConditionResponseBody body;

    public static UpdateCompositeBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateCompositeBizConditionResponse self = new UpdateCompositeBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateCompositeBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateCompositeBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateCompositeBizConditionResponse setBody(UpdateCompositeBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateCompositeBizConditionResponseBody getBody() {
        return this.body;
    }

}
