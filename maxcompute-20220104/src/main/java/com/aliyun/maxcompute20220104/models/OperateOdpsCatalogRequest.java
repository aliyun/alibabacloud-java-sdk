// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class OperateOdpsCatalogRequest extends TeaModel {
    /**
     * <p>The request body to forward to the catalog. If the target API operation accepts JSON, serialize the JSON object into a string. You can omit this parameter when querying the list of semantic models.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;description&quot;:&quot;Sales analysis semantic model&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The additional request headers to forward to the catalog. The key is the header name and the value is the corresponding string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Accept&quot;:&quot;application/json&quot;}</p>
     */
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    /**
     * <p>The HTTP method to forward to the catalog. Specify GET, POST, PUT, DELETE, or PATCH based on the target API operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GET</p>
     */
    @NameInMap("method")
    public String method;

    /**
     * <p>The path of the target catalog API operation, which starts with /api/catalog/v1alpha/. Place query parameters in searchParams.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/api/catalog/v1alpha/namespaces/1234567890123456/semanticSpecs</p>
     */
    @NameInMap("pathName")
    public String pathName;

    /**
     * <p>The query parameters to forward to the catalog. The key is the parameter name and the value is passed as a string, such as setting pageSize to &quot;20&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;pageSize&quot;:&quot;20&quot;}</p>
     */
    @NameInMap("searchParams")
    public java.util.Map<String, String> searchParams;

    public static OperateOdpsCatalogRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateOdpsCatalogRequest self = new OperateOdpsCatalogRequest();
        return TeaModel.build(map, self);
    }

    public OperateOdpsCatalogRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public OperateOdpsCatalogRequest setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OperateOdpsCatalogRequest setMethod(String method) {
        this.method = method;
        return this;
    }
    public String getMethod() {
        return this.method;
    }

    public OperateOdpsCatalogRequest setPathName(String pathName) {
        this.pathName = pathName;
        return this;
    }
    public String getPathName() {
        return this.pathName;
    }

    public OperateOdpsCatalogRequest setSearchParams(java.util.Map<String, String> searchParams) {
        this.searchParams = searchParams;
        return this;
    }
    public java.util.Map<String, String> getSearchParams() {
        return this.searchParams;
    }

}
