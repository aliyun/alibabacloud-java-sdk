// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class GetSnapshotErrorFileDownloadLinkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSnapshotErrorFileDownloadLinkResponseBody body;

    public static GetSnapshotErrorFileDownloadLinkResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSnapshotErrorFileDownloadLinkResponse self = new GetSnapshotErrorFileDownloadLinkResponse();
        return TeaModel.build(map, self);
    }

    public GetSnapshotErrorFileDownloadLinkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSnapshotErrorFileDownloadLinkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSnapshotErrorFileDownloadLinkResponse setBody(GetSnapshotErrorFileDownloadLinkResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSnapshotErrorFileDownloadLinkResponseBody getBody() {
        return this.body;
    }

}
