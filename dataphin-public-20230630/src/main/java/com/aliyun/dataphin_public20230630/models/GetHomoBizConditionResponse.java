// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetHomoBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetHomoBizConditionResponseBody body;

    public static GetHomoBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetHomoBizConditionResponse self = new GetHomoBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public GetHomoBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetHomoBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetHomoBizConditionResponse setBody(GetHomoBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetHomoBizConditionResponseBody getBody() {
        return this.body;
    }

}
