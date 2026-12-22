// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineBizConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineBizConditionResponseBody body;

    public static OfflineBizConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineBizConditionResponse self = new OfflineBizConditionResponse();
        return TeaModel.build(map, self);
    }

    public OfflineBizConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineBizConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineBizConditionResponse setBody(OfflineBizConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineBizConditionResponseBody getBody() {
        return this.body;
    }

}
