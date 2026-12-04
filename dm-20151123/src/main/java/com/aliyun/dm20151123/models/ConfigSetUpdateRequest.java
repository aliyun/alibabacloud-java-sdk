// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetUpdateRequest extends TeaModel {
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
    public ConfigSetUpdateRequestValidationOption validationOption;

    public static ConfigSetUpdateRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetUpdateRequest self = new ConfigSetUpdateRequest();
        return TeaModel.build(map, self);
    }

    public ConfigSetUpdateRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ConfigSetUpdateRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ConfigSetUpdateRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public ConfigSetUpdateRequest setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
        this.isPublicChannelBackoff = isPublicChannelBackoff;
        return this;
    }
    public Boolean getIsPublicChannelBackoff() {
        return this.isPublicChannelBackoff;
    }

    public ConfigSetUpdateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ConfigSetUpdateRequest setValidationOption(ConfigSetUpdateRequestValidationOption validationOption) {
        this.validationOption = validationOption;
        return this;
    }
    public ConfigSetUpdateRequestValidationOption getValidationOption() {
        return this.validationOption;
    }

    public static class ConfigSetUpdateRequestValidationOption extends TeaModel {
        /**
         * <p>Specifies whether to enable the email address validation feature.</p>
         * <ul>
         * <li>true: Enabled. This corresponds to the BASIC_ONLY mode of the ValidateEmail operation.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The list of primary validation statuses for recipient addresses that need to be blocked. The system pre-validates recipient addresses before sending. Emails whose primary validation status matches any status in this list will be rejected.</p>
         */
        @NameInMap("ForbiddenStatusList")
        public java.util.List<String> forbiddenStatusList;

        /**
         * <p>The list of sub-statuses for recipient address validation that need to be blocked. This provides more fine-grained blocking control than primary statuses and takes effect as a union with ForbiddenStatusList. An email is blocked if it matches any status in either list.</p>
         */
        @NameInMap("ForbiddenSubStatusList")
        public java.util.List<String> forbiddenSubStatusList;

        public static ConfigSetUpdateRequestValidationOption build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetUpdateRequestValidationOption self = new ConfigSetUpdateRequestValidationOption();
            return TeaModel.build(map, self);
        }

        public ConfigSetUpdateRequestValidationOption setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ConfigSetUpdateRequestValidationOption setForbiddenStatusList(java.util.List<String> forbiddenStatusList) {
            this.forbiddenStatusList = forbiddenStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        public ConfigSetUpdateRequestValidationOption setForbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
            this.forbiddenSubStatusList = forbiddenSubStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

    }

}
