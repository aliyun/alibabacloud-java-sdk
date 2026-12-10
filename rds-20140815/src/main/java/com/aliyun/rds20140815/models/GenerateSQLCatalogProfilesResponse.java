// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class GenerateSQLCatalogProfilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GenerateSQLCatalogProfilesResponseBody body;

    public static GenerateSQLCatalogProfilesResponse build(java.util.Map<String, ?> map) throws Exception {
        GenerateSQLCatalogProfilesResponse self = new GenerateSQLCatalogProfilesResponse();
        return TeaModel.build(map, self);
    }

    public GenerateSQLCatalogProfilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GenerateSQLCatalogProfilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GenerateSQLCatalogProfilesResponse setBody(GenerateSQLCatalogProfilesResponseBody body) {
        this.body = body;
        return this;
    }
    public GenerateSQLCatalogProfilesResponseBody getBody() {
        return this.body;
    }

}
