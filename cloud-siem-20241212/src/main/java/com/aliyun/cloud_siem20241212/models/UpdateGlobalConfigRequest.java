// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateGlobalConfigRequest extends TeaModel {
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
     * <p>The configuration value corresponding to the configuration item. When you update observability_config, pass a complete JSON object string that includes the global switch observabilityEnabled, the health observability switch healthObservabilityEnabled, the metering observability switch meteringObservabilityEnabled, the retention period observabilityTtl, and the storage region observabilityRegionId. The retention period must be at least 7 days. You can use observabilityLang to specify the data language.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;observabilityEnabled&quot;:true,&quot;healthObservabilityEnabled&quot;:true,&quot;meteringObservabilityEnabled&quot;:false,&quot;observabilityTtl&quot;:30,&quot;observabilityLang&quot;:&quot;zh&quot;,&quot;observabilityRegionId&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("GlobalConfigValue")
    public String globalConfigValue;

    /**
     * <p>The language of the returned messages. Set the value to zh for Chinese or en for English. Explicitly specifying this parameter is recommended.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center of Cloud Threat Detection and Response is located. Set the value to cn-hangzhou for the Chinese mainland or ap-southeast-1 for regions outside the Chinese mainland.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The UID of the member accounts specified when the administrator switches to the member accounts view.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public String roleFor;

    public static UpdateGlobalConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGlobalConfigRequest self = new UpdateGlobalConfigRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGlobalConfigRequest setGlobalConfigName(String globalConfigName) {
        this.globalConfigName = globalConfigName;
        return this;
    }
    public String getGlobalConfigName() {
        return this.globalConfigName;
    }

    public UpdateGlobalConfigRequest setGlobalConfigValue(String globalConfigValue) {
        this.globalConfigValue = globalConfigValue;
        return this;
    }
    public String getGlobalConfigValue() {
        return this.globalConfigValue;
    }

    public UpdateGlobalConfigRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateGlobalConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateGlobalConfigRequest setRoleFor(String roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public String getRoleFor() {
        return this.roleFor;
    }

}
