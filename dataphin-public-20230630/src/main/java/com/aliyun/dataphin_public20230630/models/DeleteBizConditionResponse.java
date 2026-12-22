// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteBizConditionResponseBody body;

    public static DeleteBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteBizConditionResponse self = new DeleteBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public DeleteBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteBizConditionResponse setBody(DeleteBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteBizConditionResponseBody getBody() {
        return this.body;
    }

}
