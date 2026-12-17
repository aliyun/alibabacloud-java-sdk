// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsReportRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public LeadsReportRecordsResponseBody body;

    public static LeadsReportRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        LeadsReportRecordsResponse self = new LeadsReportRecordsResponse();
        return TeaModel.build(map, self);
    }

    public LeadsReportRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LeadsReportRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public LeadsReportRecordsResponse setBody(LeadsReportRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public LeadsReportRecordsResponseBody getBody() {
        return this.body;
    }

}
