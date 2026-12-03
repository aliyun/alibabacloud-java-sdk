// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DeleteSamlIdpMetadataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteSamlIdpMetadataResponseBody body;

    public static DeleteSamlIdpMetadataResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteSamlIdpMetadataResponse self = new DeleteSamlIdpMetadataResponse();
        return TeaModel.build(map, self);
    }

    public DeleteSamlIdpMetadataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteSamlIdpMetadataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteSamlIdpMetadataResponse setBody(DeleteSamlIdpMetadataResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteSamlIdpMetadataResponseBody getBody() {
        return this.body;
    }

}
