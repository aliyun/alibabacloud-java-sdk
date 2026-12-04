// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetUpdateShrinkRequest extends TeaModel {
    /**
     * <p>The description of the configuration set. The description can be up to 50 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a sample configuration set</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the configuration set. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The ID of the associated IP pool. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
     */
    @NameInMap("IpPoolId")
    public String ipPoolId;

    /**
     * <p>Specifies whether to fall back to the public channel for sending when an issue occurs with the associated dedicated IP pool.</p>
     * <ul>
     * <li>true: Falls back. The system excludes dedicated IPs that are throttled or blacklisted by the destination mailbox provider during each delivery attempt, and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blacklisted by the provider, the system automatically switches to the public channel to ensure delivery success. The system automatically resumes using dedicated IPs after the throttling or blacklisting is lifted.</li>
     * <li>false: Does not fall back. The system uses only the associated dedicated IP pool for sending. If IPs in the pool are throttled or blacklisted, the system continues to use them, which may cause delivery failures or delays, but ensures that the sending IPs are always your dedicated IPs.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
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
     */
    @NameInMap("ValidationOption")
    public String validationOptionShrink;

    public static ConfigSetUpdateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetUpdateShrinkRequest self = new ConfigSetUpdateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ConfigSetUpdateShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ConfigSetUpdateShrinkRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ConfigSetUpdateShrinkRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public ConfigSetUpdateShrinkRequest setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
        this.isPublicChannelBackoff = isPublicChannelBackoff;
        return this;
    }
    public Boolean getIsPublicChannelBackoff() {
        return this.isPublicChannelBackoff;
    }

    public ConfigSetUpdateShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ConfigSetUpdateShrinkRequest setValidationOptionShrink(String validationOptionShrink) {
        this.validationOptionShrink = validationOptionShrink;
        return this;
    }
    public String getValidationOptionShrink() {
        return this.validationOptionShrink;
    }

}
