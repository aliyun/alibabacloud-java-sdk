// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasLeftConditionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasLeftConditionResponseBody body;

    public static DescribeSasLeftConditionResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasLeftConditionResponse self = new DescribeSasLeftConditionResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasLeftConditionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasLeftConditionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasLeftConditionResponse setBody(DescribeSasLeftConditionResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasLeftConditionResponseBody getBody() {
        return this.body;
    }

}
