// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaIssueCheckResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaIssueCheckResponseBody body;

    public static TravelokaIssueCheckResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaIssueCheckResponse self = new TravelokaIssueCheckResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaIssueCheckResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaIssueCheckResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaIssueCheckResponse setBody(TravelokaIssueCheckResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaIssueCheckResponseBody getBody() {
        return this.body;
    }

}
