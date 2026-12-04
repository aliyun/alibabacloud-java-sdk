// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSSendRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryRCSSendRecordsResponseBody body;

    public static QueryRCSSendRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSSendRecordsResponse self = new QueryRCSSendRecordsResponse();
        return TeaModel.build(map, self);
    }

    public QueryRCSSendRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryRCSSendRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryRCSSendRecordsResponse setBody(QueryRCSSendRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryRCSSendRecordsResponseBody getBody() {
        return this.body;
    }

}
