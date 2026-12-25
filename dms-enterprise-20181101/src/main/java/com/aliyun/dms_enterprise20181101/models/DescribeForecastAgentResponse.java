// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeForecastAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeForecastAgentResponseBody body;

    public static DescribeForecastAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeForecastAgentResponse self = new DescribeForecastAgentResponse();
        return TeaModel.build(map, self);
    }

    public DescribeForecastAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeForecastAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeForecastAgentResponse setBody(DescribeForecastAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeForecastAgentResponseBody getBody() {
        return this.body;
    }

}
