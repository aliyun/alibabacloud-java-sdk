// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class GetCatalogTokenResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the temporary access credentials.</p>
     * 
     * <strong>example:</strong>
     * <p>1749160909000</p>
     */
    @NameInMap("expiresAtMillis")
    public Long expiresAtMillis;

    /**
     * <p>The temporary access credentials for the data catalog.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;fs.oss.accessKeyId&quot;: &quot;STS.EXAMPLE_AK_ID&quot;,
     *   &quot;fs.oss.accessKeySecret&quot;: &quot;EXAMPLE_AK_SECRET&quot;,
     *   &quot;fs.oss.securityToken&quot;: &quot;EXAMPLE_STS_TOKEN&quot;,
     *   &quot;fs.oss.endpoint&quot;: &quot;oss-cn-hangzhou-internal.aliyuncs.com&quot;,
     *   &quot;fs.oss.bucket.name&quot;: &quot;example-bucket&quot;
     * }</p>
     */
    @NameInMap("token")
    public java.util.Map<String, String> token;

    public static GetCatalogTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCatalogTokenResponseBody self = new GetCatalogTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCatalogTokenResponseBody setExpiresAtMillis(Long expiresAtMillis) {
        this.expiresAtMillis = expiresAtMillis;
        return this;
    }
    public Long getExpiresAtMillis() {
        return this.expiresAtMillis;
    }

    public GetCatalogTokenResponseBody setToken(java.util.Map<String, String> token) {
        this.token = token;
        return this;
    }
    public java.util.Map<String, String> getToken() {
        return this.token;
    }

}
