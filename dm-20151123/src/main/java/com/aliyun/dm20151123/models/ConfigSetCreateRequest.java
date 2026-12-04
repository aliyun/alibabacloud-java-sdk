// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetCreateRequest extends TeaModel {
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
    public ConfigSetCreateRequestValidationOption validationOption;

    public static ConfigSetCreateRequest build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetCreateRequest self = new ConfigSetCreateRequest();
        return TeaModel.build(map, self);
    }

    public ConfigSetCreateRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ConfigSetCreateRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public ConfigSetCreateRequest setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
        this.isPublicChannelBackoff = isPublicChannelBackoff;
        return this;
    }
    public Boolean getIsPublicChannelBackoff() {
        return this.isPublicChannelBackoff;
    }

    public ConfigSetCreateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ConfigSetCreateRequest setValidationOption(ConfigSetCreateRequestValidationOption validationOption) {
        this.validationOption = validationOption;
        return this;
    }
    public ConfigSetCreateRequestValidationOption getValidationOption() {
        return this.validationOption;
    }

    public static class ConfigSetCreateRequestValidationOption extends TeaModel {
        /**
         * <p>Specifies whether to enable the email address validation feature.</p>
         * <ul>
         * <li>true: Enables the feature. This is equivalent to the BASIC_ONLY mode of the ValidateEmail operation.</li>
         * <li>false: Disables the feature.</li>
         * </ul>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The list of primary validation statuses for recipient addresses to block. The system pre-validates recipient addresses before sending emails. Emails with a primary validation status in this list are rejected.</p>
         */
        @NameInMap("ForbiddenStatusList")
        public java.util.List<String> forbiddenStatusList;

        /**
         * <p>The list of sub-validation statuses for recipient addresses to block. This list provides finer-grained blocking control than the primary status list. It takes effect as a union with ForbiddenStatusList. An email is blocked if its status matches any value in either list.</p>
         */
        @NameInMap("ForbiddenSubStatusList")
        public java.util.List<String> forbiddenSubStatusList;

        public static ConfigSetCreateRequestValidationOption build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetCreateRequestValidationOption self = new ConfigSetCreateRequestValidationOption();
            return TeaModel.build(map, self);
        }

        public ConfigSetCreateRequestValidationOption setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ConfigSetCreateRequestValidationOption setForbiddenStatusList(java.util.List<String> forbiddenStatusList) {
            this.forbiddenStatusList = forbiddenStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        public ConfigSetCreateRequestValidationOption setForbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
            this.forbiddenSubStatusList = forbiddenSubStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

    }

}
