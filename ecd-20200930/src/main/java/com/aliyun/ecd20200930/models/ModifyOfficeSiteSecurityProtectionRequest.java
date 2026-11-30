// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ModifyOfficeSiteSecurityProtectionRequest extends TeaModel {
    /**
     * <p>The list of office network IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("OfficeSiteIds")
    public java.util.List<String> officeSiteIds;

    /**
     * <p>The Network Security Protection Settings for the office network.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SASE</p>
     */
    @NameInMap("SecurityProtection")
    public String securityProtection;

    public static ModifyOfficeSiteSecurityProtectionRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyOfficeSiteSecurityProtectionRequest self = new ModifyOfficeSiteSecurityProtectionRequest();
        return TeaModel.build(map, self);
    }

    public ModifyOfficeSiteSecurityProtectionRequest setOfficeSiteIds(java.util.List<String> officeSiteIds) {
        this.officeSiteIds = officeSiteIds;
        return this;
    }
    public java.util.List<String> getOfficeSiteIds() {
        return this.officeSiteIds;
    }

    public ModifyOfficeSiteSecurityProtectionRequest setSecurityProtection(String securityProtection) {
        this.securityProtection = securityProtection;
        return this;
    }
    public String getSecurityProtection() {
        return this.securityProtection;
    }

}
