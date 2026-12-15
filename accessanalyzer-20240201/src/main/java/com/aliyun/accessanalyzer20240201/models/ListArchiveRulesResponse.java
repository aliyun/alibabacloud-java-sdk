// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListArchiveRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListArchiveRulesResponseBody body;

    public static ListArchiveRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListArchiveRulesResponse self = new ListArchiveRulesResponse();
        return TeaModel.build(map, self);
    }

    public ListArchiveRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListArchiveRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListArchiveRulesResponse setBody(ListArchiveRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListArchiveRulesResponseBody getBody() {
        return this.body;
    }

}
