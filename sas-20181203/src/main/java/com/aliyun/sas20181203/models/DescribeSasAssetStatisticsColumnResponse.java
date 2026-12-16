// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSasAssetStatisticsColumnResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasAssetStatisticsColumnResponseBody body;

    public static DescribeSasAssetStatisticsColumnResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAssetStatisticsColumnResponse self = new DescribeSasAssetStatisticsColumnResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasAssetStatisticsColumnResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasAssetStatisticsColumnResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasAssetStatisticsColumnResponse setBody(DescribeSasAssetStatisticsColumnResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasAssetStatisticsColumnResponseBody getBody() {
        return this.body;
    }

}
