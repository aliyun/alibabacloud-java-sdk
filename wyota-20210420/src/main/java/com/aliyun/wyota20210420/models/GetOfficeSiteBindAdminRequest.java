// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOfficeSiteBindAdminRequest extends TeaModel {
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

    public static GetOfficeSiteBindAdminRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOfficeSiteBindAdminRequest self = new GetOfficeSiteBindAdminRequest();
        return TeaModel.build(map, self);
    }

    public GetOfficeSiteBindAdminRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public GetOfficeSiteBindAdminRequest setOfficeSiteRegion(String officeSiteRegion) {
        this.officeSiteRegion = officeSiteRegion;
        return this;
    }
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

}
