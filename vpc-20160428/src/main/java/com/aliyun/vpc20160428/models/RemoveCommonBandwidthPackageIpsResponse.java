// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpc20160428.models;

import com.aliyun.tea.*;

public class RemoveCommonBandwidthPackageIpsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveCommonBandwidthPackageIpsResponseBody body;

    public static RemoveCommonBandwidthPackageIpsResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveCommonBandwidthPackageIpsResponse self = new RemoveCommonBandwidthPackageIpsResponse();
        return TeaModel.build(map, self);
    }

    public RemoveCommonBandwidthPackageIpsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveCommonBandwidthPackageIpsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveCommonBandwidthPackageIpsResponse setBody(RemoveCommonBandwidthPackageIpsResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveCommonBandwidthPackageIpsResponseBody getBody() {
        return this.body;
    }

}
