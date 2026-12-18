// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class HttpRouteSystemParameters extends TeaModel {
    /**
     * <p>The mappings written to the headers of backend requests.</p>
     */
    @NameInMap("headerParameters")
    public java.util.List<HttpRouteSystemParameterMapping> headerParameters;

    /**
     * <p>The mappings written to the query parameters of backend requests.</p>
     */
    @NameInMap("queryParameters")
    public java.util.List<HttpRouteSystemParameterMapping> queryParameters;

    public static HttpRouteSystemParameters build(java.util.Map<String, ?> map) throws Exception {
        HttpRouteSystemParameters self = new HttpRouteSystemParameters();
        return TeaModel.build(map, self);
    }

    public HttpRouteSystemParameters setHeaderParameters(java.util.List<HttpRouteSystemParameterMapping> headerParameters) {
        this.headerParameters = headerParameters;
        return this;
    }
    public java.util.List<HttpRouteSystemParameterMapping> getHeaderParameters() {
        return this.headerParameters;
    }

    public HttpRouteSystemParameters setQueryParameters(java.util.List<HttpRouteSystemParameterMapping> queryParameters) {
        this.queryParameters = queryParameters;
        return this;
    }
    public java.util.List<HttpRouteSystemParameterMapping> getQueryParameters() {
        return this.queryParameters;
    }

}
