// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetDetailResponseBody extends TeaModel {
    /**
     * <p>The configuration set information.</p>
     */
    @NameInMap("Detail")
    public ConfigSetDetailResponseBodyDetail detail;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>2EFAAA31-5CA9-5EC6-9319-637E06782EB5</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ConfigSetDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetDetailResponseBody self = new ConfigSetDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfigSetDetailResponseBody setDetail(ConfigSetDetailResponseBodyDetail detail) {
        this.detail = detail;
        return this;
    }
    public ConfigSetDetailResponseBodyDetail getDetail() {
        return this.detail;
    }

    public ConfigSetDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ConfigSetDetailResponseBodyDetailIpPool extends TeaModel {
        /**
         * <p>The ID of the associated IP pool.</p>
         * 
         * <strong>example:</strong>
         * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
         */
        @NameInMap("IpPoolId")
        public String ipPoolId;

        /**
         * <p>The name of the associated IP pool.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-ip-pool</p>
         */
        @NameInMap("IpPoolName")
        public String ipPoolName;

        public static ConfigSetDetailResponseBodyDetailIpPool build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetDetailResponseBodyDetailIpPool self = new ConfigSetDetailResponseBodyDetailIpPool();
            return TeaModel.build(map, self);
        }

        public ConfigSetDetailResponseBodyDetailIpPool setIpPoolId(String ipPoolId) {
            this.ipPoolId = ipPoolId;
            return this;
        }
        public String getIpPoolId() {
            return this.ipPoolId;
        }

        public ConfigSetDetailResponseBodyDetailIpPool setIpPoolName(String ipPoolName) {
            this.ipPoolName = ipPoolName;
            return this;
        }
        public String getIpPoolName() {
            return this.ipPoolName;
        }

    }

    public static class ConfigSetDetailResponseBodyDetailValidationOption extends TeaModel {
        /**
         * <p>Specifies whether the address validation feature is enabled.</p>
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
         * <p>The list of primary recipient address validation statuses to block. Before sending an email, the system pre-validates the recipient address. Emails whose primary validation status matches a status in this list are rejected.</p>
         */
        @NameInMap("ForbiddenStatusList")
        public java.util.List<String> forbiddenStatusList;

        /**
         * <p>The list of secondary recipient address validation statuses to block. This list provides more fine-grained blocking control than primary statuses and takes effect as a union with ForbiddenStatusList. An email is blocked if its status matches any status in either list.</p>
         */
        @NameInMap("ForbiddenSubStatusList")
        public java.util.List<String> forbiddenSubStatusList;

        public static ConfigSetDetailResponseBodyDetailValidationOption build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetDetailResponseBodyDetailValidationOption self = new ConfigSetDetailResponseBodyDetailValidationOption();
            return TeaModel.build(map, self);
        }

        public ConfigSetDetailResponseBodyDetailValidationOption setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ConfigSetDetailResponseBodyDetailValidationOption setForbiddenStatusList(java.util.List<String> forbiddenStatusList) {
            this.forbiddenStatusList = forbiddenStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        public ConfigSetDetailResponseBodyDetailValidationOption setForbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
            this.forbiddenSubStatusList = forbiddenSubStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

    }

    public static class ConfigSetDetailResponseBodyDetail extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a sample configuration set</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the configuration set.</p>
         * 
         * <strong>example:</strong>
         * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The associated IP pool.</p>
         */
        @NameInMap("IpPool")
        public ConfigSetDetailResponseBodyDetailIpPool ipPool;

        /**
         * <p>Specifies whether to fall back to the public channel for sending when an issue occurs with the associated dedicated IP pool.</p>
         * <ul>
         * <li>true (Fallback): During each delivery, the system excludes dedicated IPs that are throttled or blacklisted by the destination mailbox provider, and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blacklisted by the provider, the system automatically switches to the public channel to ensure delivery success. The system automatically resumes using dedicated IPs after the throttling or blacklisting is lifted.</li>
         * <li>false (No fallback): The system uses only the associated dedicated IP pool for sending. If IPs in the pool are throttled or blacklisted, the system continues to use them for delivery, which may cause delivery failures or delays, but ensures that the sending IP is always your dedicated IP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPublicChannelBackoff")
        public Boolean isPublicChannelBackoff;

        /**
         * <p>The name of the configuration set.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-config</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The address validation feature options.</p>
         */
        @NameInMap("ValidationOption")
        public ConfigSetDetailResponseBodyDetailValidationOption validationOption;

        public static ConfigSetDetailResponseBodyDetail build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetDetailResponseBodyDetail self = new ConfigSetDetailResponseBodyDetail();
            return TeaModel.build(map, self);
        }

        public ConfigSetDetailResponseBodyDetail setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ConfigSetDetailResponseBodyDetail setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ConfigSetDetailResponseBodyDetail setIpPool(ConfigSetDetailResponseBodyDetailIpPool ipPool) {
            this.ipPool = ipPool;
            return this;
        }
        public ConfigSetDetailResponseBodyDetailIpPool getIpPool() {
            return this.ipPool;
        }

        public ConfigSetDetailResponseBodyDetail setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
            this.isPublicChannelBackoff = isPublicChannelBackoff;
            return this;
        }
        public Boolean getIsPublicChannelBackoff() {
            return this.isPublicChannelBackoff;
        }

        public ConfigSetDetailResponseBodyDetail setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ConfigSetDetailResponseBodyDetail setValidationOption(ConfigSetDetailResponseBodyDetailValidationOption validationOption) {
            this.validationOption = validationOption;
            return this;
        }
        public ConfigSetDetailResponseBodyDetailValidationOption getValidationOption() {
            return this.validationOption;
        }

    }

}
