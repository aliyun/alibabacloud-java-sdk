// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeSitePairSecurityGroupMappingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSitePairSecurityGroupMappingsResponseBody body;

    public static DescribeSitePairSecurityGroupMappingsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSitePairSecurityGroupMappingsResponse self = new DescribeSitePairSecurityGroupMappingsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSitePairSecurityGroupMappingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSitePairSecurityGroupMappingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSitePairSecurityGroupMappingsResponse setBody(DescribeSitePairSecurityGroupMappingsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSitePairSecurityGroupMappingsResponseBody getBody() {
        return this.body;
    }

}
