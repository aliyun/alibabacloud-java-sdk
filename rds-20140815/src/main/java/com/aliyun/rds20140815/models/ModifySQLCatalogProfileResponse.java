// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifySQLCatalogProfileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifySQLCatalogProfileResponseBody body;

    public static ModifySQLCatalogProfileResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifySQLCatalogProfileResponse self = new ModifySQLCatalogProfileResponse();
        return TeaModel.build(map, self);
    }

    public ModifySQLCatalogProfileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifySQLCatalogProfileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifySQLCatalogProfileResponse setBody(ModifySQLCatalogProfileResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifySQLCatalogProfileResponseBody getBody() {
        return this.body;
    }

}
