// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class LivyProxyRequest extends TeaModel {
    /**
     * <p>The request body to forward, encoded in Base64. Omit this parameter if there is no request body.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJraW5kIjoicHlzcGFyayJ9</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The HTTP request headers to forward to the Livy server.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Accept&quot;:&quot;application/json&quot;}</p>
     */
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    /**
     * <p>The HTTP method to forward, such as GET, POST, or DELETE.</p>
     * 
     * <strong>example:</strong>
     * <p>POST</p>
     */
    @NameInMap("method")
    public String method;

    /**
     * <p>The relative path to forward to the Livy server, which can include query parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>/sessions</p>
     */
    @NameInMap("uri")
    public String uri;

    public static LivyProxyRequest build(java.util.Map<String, ?> map) throws Exception {
        LivyProxyRequest self = new LivyProxyRequest();
        return TeaModel.build(map, self);
    }

    public LivyProxyRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public LivyProxyRequest setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public LivyProxyRequest setMethod(String method) {
        this.method = method;
        return this;
    }
    public String getMethod() {
        return this.method;
    }

    public LivyProxyRequest setUri(String uri) {
        this.uri = uri;
        return this;
    }
    public String getUri() {
        return this.uri;
    }

}
