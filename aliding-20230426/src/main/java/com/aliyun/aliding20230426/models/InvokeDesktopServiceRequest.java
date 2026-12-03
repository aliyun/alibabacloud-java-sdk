// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class InvokeDesktopServiceRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("accountId")
    public String accountId;

    @NameInMap("contentType")
    public String contentType;

    @NameInMap("headerJson")
    public String headerJson;

    @NameInMap("host")
    public String host;

    @NameInMap("method")
    public String method;

    @NameInMap("paramJson")
    public String paramJson;

    @NameInMap("path")
    public String path;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("sandboxId")
    public String sandboxId;

    public static InvokeDesktopServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        InvokeDesktopServiceRequest self = new InvokeDesktopServiceRequest();
        return TeaModel.build(map, self);
    }

    public InvokeDesktopServiceRequest setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }
    public String getAccountId() {
        return this.accountId;
    }

    public InvokeDesktopServiceRequest setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public InvokeDesktopServiceRequest setHeaderJson(String headerJson) {
        this.headerJson = headerJson;
        return this;
    }
    public String getHeaderJson() {
        return this.headerJson;
    }

    public InvokeDesktopServiceRequest setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public InvokeDesktopServiceRequest setMethod(String method) {
        this.method = method;
        return this;
    }
    public String getMethod() {
        return this.method;
    }

    public InvokeDesktopServiceRequest setParamJson(String paramJson) {
        this.paramJson = paramJson;
        return this;
    }
    public String getParamJson() {
        return this.paramJson;
    }

    public InvokeDesktopServiceRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public InvokeDesktopServiceRequest setSandboxId(String sandboxId) {
        this.sandboxId = sandboxId;
        return this;
    }
    public String getSandboxId() {
        return this.sandboxId;
    }

}
