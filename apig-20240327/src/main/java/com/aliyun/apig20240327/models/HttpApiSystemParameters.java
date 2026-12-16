// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class HttpApiSystemParameters extends TeaModel {
    /**
     * <p>The backend request header system parameters. If name is omitted or is an empty string, the default name for the source is used.</p>
     */
    @NameInMap("headerParameters")
    public java.util.List<HttpApiSystemParameterMapping> headerParameters;

    /**
     * <p>The backend request query system parameters. If name is omitted or is an empty string, the default name for the source is used.</p>
     */
    @NameInMap("queryParameters")
    public java.util.List<HttpApiSystemParameterMapping> queryParameters;

    public static HttpApiSystemParameters build(java.util.Map<String, ?> map) throws Exception {
        HttpApiSystemParameters self = new HttpApiSystemParameters();
        return TeaModel.build(map, self);
    }

    public HttpApiSystemParameters setHeaderParameters(java.util.List<HttpApiSystemParameterMapping> headerParameters) {
        this.headerParameters = headerParameters;
        return this;
    }
    public java.util.List<HttpApiSystemParameterMapping> getHeaderParameters() {
        return this.headerParameters;
    }

    public HttpApiSystemParameters setQueryParameters(java.util.List<HttpApiSystemParameterMapping> queryParameters) {
        this.queryParameters = queryParameters;
        return this;
    }
    public java.util.List<HttpApiSystemParameterMapping> getQueryParameters() {
        return this.queryParameters;
    }

}
