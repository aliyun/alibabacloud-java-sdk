// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteCustomProxyServerRequest extends TeaModel {
    /**
     * <p>The ID of the office network where the custom proxy is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The region ID of the office network where the custom proxy is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OfficeSiteRegion")
    public String officeSiteRegion;

    /**
     * <p>The ID of the proxy.</p>
     * 
     * <strong>example:</strong>
     * <p>pxy-0jl0****************</p>
     */
    @NameInMap("ProxyId")
    public String proxyId;

    public static DeleteCustomProxyServerRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomProxyServerRequest self = new DeleteCustomProxyServerRequest();
        return TeaModel.build(map, self);
    }

    public DeleteCustomProxyServerRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public DeleteCustomProxyServerRequest setOfficeSiteRegion(String officeSiteRegion) {
        this.officeSiteRegion = officeSiteRegion;
        return this;
    }
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

    public DeleteCustomProxyServerRequest setProxyId(String proxyId) {
        this.proxyId = proxyId;
        return this;
    }
    public String getProxyId() {
        return this.proxyId;
    }

}
