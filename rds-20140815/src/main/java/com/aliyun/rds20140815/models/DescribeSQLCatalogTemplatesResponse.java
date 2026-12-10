// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplatesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSQLCatalogTemplatesResponseBody body;

    public static DescribeSQLCatalogTemplatesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplatesResponse self = new DescribeSQLCatalogTemplatesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplatesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSQLCatalogTemplatesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSQLCatalogTemplatesResponse setBody(DescribeSQLCatalogTemplatesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSQLCatalogTemplatesResponseBody getBody() {
        return this.body;
    }

}
