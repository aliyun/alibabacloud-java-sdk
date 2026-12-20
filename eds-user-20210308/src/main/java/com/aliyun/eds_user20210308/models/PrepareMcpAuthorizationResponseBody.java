// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class PrepareMcpAuthorizationResponseBody extends TeaModel {
    /**
     * <p>The issued delegated access credential.</p>
     * 
     * <strong>example:</strong>
     * <p>at-2i8qxpv6t1a03****</p>
     */
    @NameInMap("AccessToken")
    public String accessToken;

    /**
     * <p>The expiration time of the token, which is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1798732800000</p>
     */
    @NameInMap("ExpiresAt")
    public Long expiresAt;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static PrepareMcpAuthorizationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PrepareMcpAuthorizationResponseBody self = new PrepareMcpAuthorizationResponseBody();
        return TeaModel.build(map, self);
    }

    public PrepareMcpAuthorizationResponseBody setAccessToken(String accessToken) {
        this.accessToken = accessToken;
        return this;
    }
    public String getAccessToken() {
        return this.accessToken;
    }

    public PrepareMcpAuthorizationResponseBody setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public Long getExpiresAt() {
        return this.expiresAt;
    }

    public PrepareMcpAuthorizationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
