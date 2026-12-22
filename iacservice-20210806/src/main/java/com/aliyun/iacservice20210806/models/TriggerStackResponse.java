// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class TriggerStackResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TriggerStackResponseBody body;

    public static TriggerStackResponse build(java.util.Map<String, ?> map) throws Exception {
        TriggerStackResponse self = new TriggerStackResponse();
        return TeaModel.build(map, self);
    }

    public TriggerStackResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TriggerStackResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TriggerStackResponse setBody(TriggerStackResponseBody body) {
        this.body = body;
        return this;
    }
    public TriggerStackResponseBody getBody() {
        return this.body;
    }

}
