// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetGlobalConfigRequest extends TeaModel {
    /**
     * <p>The name of the global configuration item. For example, observability_config indicates the observability configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>observability_config</p>
     */
    @NameInMap("GlobalConfigName")
    public String globalConfigName;

    /**
     * <p>The language of the returned message. Set this parameter to zh for Chinese or en for English. Explicitly specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Set this parameter to cn-hangzhou for the Chinese mainland or ap-southeast-1 for regions outside the Chinese mainland.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The UID of the member accounts specified when the administrator switches to the member accounts perspective.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public String roleFor;

    public static GetGlobalConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGlobalConfigRequest self = new GetGlobalConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetGlobalConfigRequest setGlobalConfigName(String globalConfigName) {
        this.globalConfigName = globalConfigName;
        return this;
    }
    public String getGlobalConfigName() {
        return this.globalConfigName;
    }

    public GetGlobalConfigRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetGlobalConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetGlobalConfigRequest setRoleFor(String roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public String getRoleFor() {
        return this.roleFor;
    }

}
