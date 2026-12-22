// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateBizConditionResponseBody body;

    public static CreateBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateBizConditionResponse self = new CreateBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public CreateBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateBizConditionResponse setBody(CreateBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateBizConditionResponseBody getBody() {
        return this.body;
    }

}
