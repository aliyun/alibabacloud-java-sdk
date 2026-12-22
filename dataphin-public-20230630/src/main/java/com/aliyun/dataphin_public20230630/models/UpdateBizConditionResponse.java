// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateBizConditionResponseBody body;

    public static UpdateBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateBizConditionResponse self = new UpdateBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateBizConditionResponse setBody(UpdateBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateBizConditionResponseBody getBody() {
        return this.body;
    }

}
