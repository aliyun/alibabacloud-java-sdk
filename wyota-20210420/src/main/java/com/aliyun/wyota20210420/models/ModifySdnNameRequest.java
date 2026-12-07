// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ModifySdnNameRequest extends TeaModel {
    /**
     * <p>The name of the virtual leased line.</p>
     * 
     * <strong>example:</strong>
     * <p>Demo office leased line</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The region of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OfficeSiteRegion")
    public String officeSiteRegion;

    /**
     * <p>The ID of the virtual leased line.</p>
     * 
     * <strong>example:</strong>
     * <p>sdn-bp103****</p>
     */
    @NameInMap("SdnId")
    public String sdnId;

    public static ModifySdnNameRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySdnNameRequest self = new ModifySdnNameRequest();
        return TeaModel.build(map, self);
    }

    public ModifySdnNameRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifySdnNameRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public ModifySdnNameRequest setOfficeSiteRegion(String officeSiteRegion) {
        this.officeSiteRegion = officeSiteRegion;
        return this;
    }
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

    public ModifySdnNameRequest setSdnId(String sdnId) {
        this.sdnId = sdnId;
        return this;
    }
    public String getSdnId() {
        return this.sdnId;
    }

}
