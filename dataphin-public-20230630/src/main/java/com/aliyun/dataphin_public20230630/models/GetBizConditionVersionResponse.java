// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionVersionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetBizConditionVersionResponseBody body;

    public static GetBizConditionVersionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionVersionResponse self = new GetBizConditionVersionResponse();
        return TeaModel.build(map, self);
    }

    public GetBizConditionVersionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetBizConditionVersionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetBizConditionVersionResponse setBody(GetBizConditionVersionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetBizConditionVersionResponseBody getBody() {
        return this.body;
    }

}
