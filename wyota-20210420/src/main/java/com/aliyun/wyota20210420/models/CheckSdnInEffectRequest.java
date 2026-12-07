// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckSdnInEffectRequest extends TeaModel {
    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    /**
     * <p>The workspace region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OfficeSiteRegion")
    public String officeSiteRegion;

    public static CheckSdnInEffectRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckSdnInEffectRequest self = new CheckSdnInEffectRequest();
        return TeaModel.build(map, self);
    }

    public CheckSdnInEffectRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public CheckSdnInEffectRequest setOfficeSiteRegion(String officeSiteRegion) {
        this.officeSiteRegion = officeSiteRegion;
        return this;
    }
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

}
