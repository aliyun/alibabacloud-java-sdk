// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class ConfigSetListResponseBody extends TeaModel {
    /**
     * <p>The list of configuration sets.</p>
     */
    @NameInMap("ConfigSets")
    public java.util.List<ConfigSetListResponseBodyConfigSets> configSets;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Indicates whether a next page exists.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("HasMore")
    public Boolean hasMore;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>019FE96C-7299-5447-AAEA-AC5629849EEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the request conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("TotalCounts")
    public Integer totalCounts;

    public static ConfigSetListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfigSetListResponseBody self = new ConfigSetListResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfigSetListResponseBody setConfigSets(java.util.List<ConfigSetListResponseBodyConfigSets> configSets) {
        this.configSets = configSets;
        return this;
    }
    public java.util.List<ConfigSetListResponseBodyConfigSets> getConfigSets() {
        return this.configSets;
    }

    public ConfigSetListResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ConfigSetListResponseBody setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    public Boolean getHasMore() {
        return this.hasMore;
    }

    public ConfigSetListResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ConfigSetListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ConfigSetListResponseBody setTotalCounts(Integer totalCounts) {
        this.totalCounts = totalCounts;
        return this;
    }
    public Integer getTotalCounts() {
        return this.totalCounts;
    }

    public static class ConfigSetListResponseBodyConfigSetsIpPool extends TeaModel {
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

        public static ConfigSetListResponseBodyConfigSetsIpPool build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetListResponseBodyConfigSetsIpPool self = new ConfigSetListResponseBodyConfigSetsIpPool();
            return TeaModel.build(map, self);
        }

        public ConfigSetListResponseBodyConfigSetsIpPool setIpPoolId(String ipPoolId) {
            this.ipPoolId = ipPoolId;
            return this;
        }
        public String getIpPoolId() {
            return this.ipPoolId;
        }

        public ConfigSetListResponseBodyConfigSetsIpPool setIpPoolName(String ipPoolName) {
            this.ipPoolName = ipPoolName;
            return this;
        }
        public String getIpPoolName() {
            return this.ipPoolName;
        }

    }

    public static class ConfigSetListResponseBodyConfigSetsValidationOption extends TeaModel {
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
         * <p>The list of primary recipient address validation statuses to block. Before sending, the system pre-validates the recipient address. Emails whose primary validation status matches a status in this list are rejected.</p>
         */
        @NameInMap("ForbiddenStatusList")
        public java.util.List<String> forbiddenStatusList;

        /**
         * <p>The list of secondary recipient address validation statuses to block. This provides finer-grained blocking control than primary statuses and takes effect as a union with ForbiddenStatusList. An email is blocked if its status matches any status in either list.</p>
         */
        @NameInMap("ForbiddenSubStatusList")
        public java.util.List<String> forbiddenSubStatusList;

        public static ConfigSetListResponseBodyConfigSetsValidationOption build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetListResponseBodyConfigSetsValidationOption self = new ConfigSetListResponseBodyConfigSetsValidationOption();
            return TeaModel.build(map, self);
        }

        public ConfigSetListResponseBodyConfigSetsValidationOption setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ConfigSetListResponseBodyConfigSetsValidationOption setForbiddenStatusList(java.util.List<String> forbiddenStatusList) {
            this.forbiddenStatusList = forbiddenStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        public ConfigSetListResponseBodyConfigSetsValidationOption setForbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
            this.forbiddenSubStatusList = forbiddenSubStatusList;
            return this;
        }
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

    }

    public static class ConfigSetListResponseBodyConfigSets extends TeaModel {
        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a sample configuration set</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The list of associated sender addresses.</p>
         */
        @NameInMap("FromAddresses")
        public java.util.List<String> fromAddresses;

        /**
         * <p>The ID of the configuration set.</p>
         * 
         * <strong>example:</strong>
         * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The IP pool.</p>
         */
        @NameInMap("IpPool")
        public ConfigSetListResponseBodyConfigSetsIpPool ipPool;

        /**
         * <p>Specifies whether to fall back to the public channel when an issue occurs with the associated dedicated IP pool.</p>
         * <ul>
         * <li>true (fallback): During each delivery, the system excludes dedicated IPs that are throttled or blocklisted by the destination mailbox provider and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blocklisted by the provider, the system automatically switches to the public channel to ensure delivery success. The system automatically resumes using dedicated IPs after the throttling or blocklisting is lifted.</li>
         * <li>false (no fallback): The system uses only the associated dedicated IP pool. If IPs in the pool are throttled or blocklisted, the system continues to use them, which may cause delivery failures or delays but ensures that the sender IP is always your dedicated IP.</li>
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
        public ConfigSetListResponseBodyConfigSetsValidationOption validationOption;

        public static ConfigSetListResponseBodyConfigSets build(java.util.Map<String, ?> map) throws Exception {
            ConfigSetListResponseBodyConfigSets self = new ConfigSetListResponseBodyConfigSets();
            return TeaModel.build(map, self);
        }

        public ConfigSetListResponseBodyConfigSets setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ConfigSetListResponseBodyConfigSets setFromAddresses(java.util.List<String> fromAddresses) {
            this.fromAddresses = fromAddresses;
            return this;
        }
        public java.util.List<String> getFromAddresses() {
            return this.fromAddresses;
        }

        public ConfigSetListResponseBodyConfigSets setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ConfigSetListResponseBodyConfigSets setIpPool(ConfigSetListResponseBodyConfigSetsIpPool ipPool) {
            this.ipPool = ipPool;
            return this;
        }
        public ConfigSetListResponseBodyConfigSetsIpPool getIpPool() {
            return this.ipPool;
        }

        public ConfigSetListResponseBodyConfigSets setIsPublicChannelBackoff(Boolean isPublicChannelBackoff) {
            this.isPublicChannelBackoff = isPublicChannelBackoff;
            return this;
        }
        public Boolean getIsPublicChannelBackoff() {
            return this.isPublicChannelBackoff;
        }

        public ConfigSetListResponseBodyConfigSets setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ConfigSetListResponseBodyConfigSets setValidationOption(ConfigSetListResponseBodyConfigSetsValidationOption validationOption) {
            this.validationOption = validationOption;
            return this;
        }
        public ConfigSetListResponseBodyConfigSetsValidationOption getValidationOption() {
            return this.validationOption;
        }

    }

}
