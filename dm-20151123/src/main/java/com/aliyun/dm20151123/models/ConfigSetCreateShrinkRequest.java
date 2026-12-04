// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetCreateShrinkRequest extends TeaModel {
    /**
     * <p>The description of the configuration set. The description can be up to 50 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a sample configuration set</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the associated IP pool. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>55xxxcff-ff22-4c00-854b-899xxxxxxe3a</p>
     */
    @NameInMap("IpPoolId")
    public String ipPoolId;

    /**
     * <p>Specifies whether to fall back to the public channel when an issue occurs with the associated dedicated IP pool.</p>
     * <ul>
     * <li>true: Falls back to the public channel. During each delivery attempt, the system excludes dedicated IPs that are throttled or blacklisted by the target mailbox provider and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blacklisted by the mailbox provider, the system automatically uses the public channel to ensure the delivery success rate. The system automatically resumes using dedicated IPs after the throttling or blacklisting is lifted.</li>
     * <li>false: Does not fall back to the public channel. The system uses only the associated dedicated IP pool. If IPs in the pool are throttled or blacklisted, the system continues to use them, which may cause delivery failures or delays but ensures that the sender IP is always your dedicated IP.</li>
     * </ul>
     */
    @NameInMap("IsPublicChannelBackoff")
    public Boolean isPublicChannelBackoff;

    /**
     * <p>The name of the configuration set. This parameter is required. The name can be up to 50 characters in length and must be unique.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-config</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The options for the email address validation feature.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("ValidationOption")
    public String validationOptionShrink;

    public static ConfigSetCreateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetCreateShrinkRequest self = new ConfigSetCreateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ConfigSetCreateShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ConfigSetCreateShrinkRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public ConfigSetCreateShrinkRequest setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
        this.isPublicChannelBackoff = isPublicChannelBackoff;
        return this;
    }
    public Boolean getIsPublicChannelBackoff() {
        return this.isPublicChannelBackoff;
    }

    public ConfigSetCreateShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ConfigSetCreateShrinkRequest setValidationOptionShrink(String validationOptionShrink) {
        this.validationOptionShrink = validationOptionShrink;
        return this;
    }
    public String getValidationOptionShrink() {
        return this.validationOptionShrink;
    }

}
