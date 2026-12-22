// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SubmitBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitBizConditionResponseBody body;

    public static SubmitBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitBizConditionResponse self = new SubmitBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public SubmitBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitBizConditionResponse setBody(SubmitBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitBizConditionResponseBody getBody() {
        return this.body;
    }

}
