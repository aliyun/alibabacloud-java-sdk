// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsProcessRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LeadsProcessRecordsResponseBody body;

    public static LeadsProcessRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        LeadsProcessRecordsResponse self = new LeadsProcessRecordsResponse();
        return TeaModel.build(map, self);
    }

    public LeadsProcessRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LeadsProcessRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LeadsProcessRecordsResponse setBody(LeadsProcessRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public LeadsProcessRecordsResponseBody getBody() {
        return this.body;
    }

}
