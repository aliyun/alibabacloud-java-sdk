// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DownloadBindDevicesTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DownloadBindDevicesTemplateResponseBody body;

    public static DownloadBindDevicesTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        DownloadBindDevicesTemplateResponse self = new DownloadBindDevicesTemplateResponse();
        return TeaModel.build(map, self);
    }

    public DownloadBindDevicesTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DownloadBindDevicesTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DownloadBindDevicesTemplateResponse setBody(DownloadBindDevicesTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public DownloadBindDevicesTemplateResponseBody getBody() {
        return this.body;
    }

}
