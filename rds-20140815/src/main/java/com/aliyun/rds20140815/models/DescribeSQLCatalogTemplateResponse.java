// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSQLCatalogTemplateResponseBody body;

    public static DescribeSQLCatalogTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplateResponse self = new DescribeSQLCatalogTemplateResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSQLCatalogTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSQLCatalogTemplateResponse setBody(DescribeSQLCatalogTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSQLCatalogTemplateResponseBody getBody() {
        return this.body;
    }

}
