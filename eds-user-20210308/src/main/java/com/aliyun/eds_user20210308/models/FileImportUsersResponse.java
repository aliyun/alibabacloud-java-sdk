// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class FileImportUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public FileImportUsersResponseBody body;

    public static FileImportUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        FileImportUsersResponse self = new FileImportUsersResponse();
        return TeaModel.build(map, self);
    }

    public FileImportUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public FileImportUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public FileImportUsersResponse setBody(FileImportUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public FileImportUsersResponseBody getBody() {
        return this.body;
    }

}
