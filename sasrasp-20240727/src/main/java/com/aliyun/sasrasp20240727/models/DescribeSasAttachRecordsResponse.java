// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasAttachRecordsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasAttachRecordsResponseBody body;

    public static DescribeSasAttachRecordsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAttachRecordsResponse self = new DescribeSasAttachRecordsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasAttachRecordsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasAttachRecordsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasAttachRecordsResponse setBody(DescribeSasAttachRecordsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasAttachRecordsResponseBody getBody() {
        return this.body;
    }

}
