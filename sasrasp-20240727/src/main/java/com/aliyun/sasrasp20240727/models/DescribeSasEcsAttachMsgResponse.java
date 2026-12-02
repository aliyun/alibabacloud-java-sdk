// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasEcsAttachMsgResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasEcsAttachMsgResponseBody body;

    public static DescribeSasEcsAttachMsgResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasEcsAttachMsgResponse self = new DescribeSasEcsAttachMsgResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasEcsAttachMsgResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasEcsAttachMsgResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasEcsAttachMsgResponse setBody(DescribeSasEcsAttachMsgResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasEcsAttachMsgResponseBody getBody() {
        return this.body;
    }

}
