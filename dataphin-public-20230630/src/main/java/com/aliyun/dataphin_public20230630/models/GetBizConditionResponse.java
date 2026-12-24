// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetBizConditionResponseBody body;

    public static GetBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionResponse self = new GetBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public GetBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetBizConditionResponse setBody(GetBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetBizConditionResponseBody getBody() {
        return this.body;
    }

}
