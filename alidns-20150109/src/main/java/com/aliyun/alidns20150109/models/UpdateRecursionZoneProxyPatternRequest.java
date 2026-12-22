// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateRecursionZoneProxyPatternRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can generate the value on the client side. Ensure that the value is unique across different requests and does not exceed 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>21079fa016944979537637959d09bc</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to enable the recursive proxy for subdomains. Valid values:</p>
     * <ul>
     * <li>zone: Disabled. When a query is made for a non-existent subdomain under the domain name, NXDOMAIN is directly returned to indicate that the subdomain does not exist.</li>
     * <li>record: Enabled. When a query is made for a non-existent subdomain under the domain name, the system sequentially queries the forwarding and recursive modules, and responds to the resolution request with the final resolution result.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>record</p>
     */
    @NameInMap("ProxyPattern")
    public String proxyPattern;

    /**
     * <p>The ID of the zone.</p>
     * 
     * <strong>example:</strong>
     * <p>173671468000011</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static UpdateRecursionZoneProxyPatternRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateRecursionZoneProxyPatternRequest self = new UpdateRecursionZoneProxyPatternRequest();
        return TeaModel.build(map, self);
    }

    public UpdateRecursionZoneProxyPatternRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateRecursionZoneProxyPatternRequest setProxyPattern(String proxyPattern) {
        this.proxyPattern = proxyPattern;
        return this;
    }
    public String getProxyPattern() {
        return this.proxyPattern;
    }

    public UpdateRecursionZoneProxyPatternRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
