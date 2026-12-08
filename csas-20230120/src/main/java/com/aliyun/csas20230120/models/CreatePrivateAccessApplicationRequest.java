// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class CreatePrivateAccessApplicationRequest extends TeaModel {
    /**
     * <p>The application address groups. This parameter is required when ConfigMode is set to Precise. This parameter cannot be specified when ConfigMode is set to an empty string.</p>
     */
    @NameInMap("AddressGroups")
    public java.util.List<AddressGroup> addressGroups;

    /**
     * <p>The collection of private access application addresses. You can enter up to 1,000 private access application addresses.</p>
     */
    @NameInMap("Addresses")
    public java.util.List<String> addresses;

    /**
     * <p>The browser access status of the private access application. After you enable this feature, you can access the private access application without a client. Default value: <strong>Disabled</strong>. Valid values:</p>
     * <ul>
     * <li><strong>Enabled</strong>: enabled.</li>
     * <li><strong>Disabled</strong>: disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Disabled</p>
     */
    @NameInMap("BrowserAccessStatus")
    public String browserAccessStatus;

    /**
     * <p>The configuration mode. Valid values:</p>
     * <ul>
     * <li>Empty string: the default mode.</li>
     * <li>Precise: the precise mode.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Precise</p>
     */
    @NameInMap("ConfigMode")
    public String configMode;

    /**
     * <p>The description of the private access application. The description must be 1 to 128 characters in length, and can contain Chinese characters, uppercase and lowercase letters, digits, periods (.), underscores (_), hyphens (-), and spaces.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a private access application</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The health check configuration. This parameter is required when HealthCheckMode is set to Continuous. This parameter cannot be specified when HealthCheckMode is set to OnAccess.</p>
     */
    @NameInMap("HealthCheckConfig")
    public HealthCheckConfig healthCheckConfig;

    /**
     * <p>The health check mode. Valid values:</p>
     * <ul>
     * <li>OnAccess: Checks upon access without proactive probing.</li>
     * <li>Continuous: Performs continuous checks and periodically probes based on the configurations in HealthCheckConfig.
     * If this parameter is left empty, the default value is OnAccess. If the application addresses include wildcard domain names or CIDR blocks, or if the number of application addresses exceeds 10, only OnAccess is supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OnAccess</p>
     */
    @NameInMap("HealthCheckMode")
    public String healthCheckMode;

    /**
     * <p>The application configuration in browser access mode.</p>
     */
    @NameInMap("L7Config")
    public PAL7Config l7Config;

    /**
     * <p>The prefix of the mapped proxy domain name in browser access mode. The prefix must be 3 to 20 characters in length, and can contain lowercase letters, digits, and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>app-sample</p>
     */
    @NameInMap("L7ProxyDomainAutomaticPrefix")
    public String l7ProxyDomainAutomaticPrefix;

    /**
     * <p>The custom proxy domain name in browser access mode. The value must be a valid domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>app1.example.com</p>
     */
    @NameInMap("L7ProxyDomainCustom")
    public String l7ProxyDomainCustom;

    /**
     * <p>The name of the private access application. The name must be 1 to 128 characters in length, and can contain Chinese characters, uppercase and lowercase letters, digits, periods (.), underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>private_access_application_name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The collection of port ranges for the private access application. You can enter up to 65,535 port ranges. Multiple port ranges cannot be duplicate or overlap.</p>
     */
    @NameInMap("PortRanges")
    public java.util.List<CreatePrivateAccessApplicationRequestPortRanges> portRanges;

    /**
     * <p>The display tags for the application portal by client type. If Web is selected, the application must be configured with only one address and one port.</p>
     */
    @NameInMap("PortalDisplay")
    public CreatePrivateAccessApplicationRequestPortalDisplay portalDisplay;

    /**
     * <p>The protocol of the private access application. Valid values:</p>
     * <ul>
     * <li><strong>All</strong>: all protocols.</li>
     * <li><strong>TCP</strong></li>
     * <li><strong>UDP</strong></li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>All</p>
     */
    @NameInMap("Protocol")
    public String protocol;

    /**
     * <p>The status of the private access application. Valid values:</p>
     * <ul>
     * <li><strong>Enabled</strong>: enabled.</li>
     * <li><strong>Disabled</strong>: disabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The collection of private access tag IDs. You can associate up to six custom private access tags with a single private access application.</p>
     */
    @NameInMap("TagIds")
    public java.util.List<String> tagIds;

    /**
     * <p>The configuration for unauthorized application access requests.</p>
     */
    @NameInMap("UnauthorizedAccessConfig")
    public PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig;

    public static CreatePrivateAccessApplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePrivateAccessApplicationRequest self = new CreatePrivateAccessApplicationRequest();
        return TeaModel.build(map, self);
    }

    public CreatePrivateAccessApplicationRequest setAddressGroups(java.util.List<AddressGroup> addressGroups) {
        this.addressGroups = addressGroups;
        return this;
    }
    public java.util.List<AddressGroup> getAddressGroups() {
        return this.addressGroups;
    }

    public CreatePrivateAccessApplicationRequest setAddresses(java.util.List<String> addresses) {
        this.addresses = addresses;
        return this;
    }
    public java.util.List<String> getAddresses() {
        return this.addresses;
    }

    public CreatePrivateAccessApplicationRequest setBrowserAccessStatus(String browserAccessStatus) {
        this.browserAccessStatus = browserAccessStatus;
        return this;
    }
    public String getBrowserAccessStatus() {
        return this.browserAccessStatus;
    }

    public CreatePrivateAccessApplicationRequest setConfigMode(String configMode) {
        this.configMode = configMode;
        return this;
    }
    public String getConfigMode() {
        return this.configMode;
    }

    public CreatePrivateAccessApplicationRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreatePrivateAccessApplicationRequest setHealthCheckConfig(HealthCheckConfig healthCheckConfig) {
        this.healthCheckConfig = healthCheckConfig;
        return this;
    }
    public HealthCheckConfig getHealthCheckConfig() {
        return this.healthCheckConfig;
    }

    public CreatePrivateAccessApplicationRequest setHealthCheckMode(String healthCheckMode) {
        this.healthCheckMode = healthCheckMode;
        return this;
    }
    public String getHealthCheckMode() {
        return this.healthCheckMode;
    }

    public CreatePrivateAccessApplicationRequest setL7Config(PAL7Config l7Config) {
        this.l7Config = l7Config;
        return this;
    }
    public PAL7Config getL7Config() {
        return this.l7Config;
    }

    public CreatePrivateAccessApplicationRequest setL7ProxyDomainAutomaticPrefix(String l7ProxyDomainAutomaticPrefix) {
        this.l7ProxyDomainAutomaticPrefix = l7ProxyDomainAutomaticPrefix;
        return this;
    }
    public String getL7ProxyDomainAutomaticPrefix() {
        return this.l7ProxyDomainAutomaticPrefix;
    }

    public CreatePrivateAccessApplicationRequest setL7ProxyDomainCustom(String l7ProxyDomainCustom) {
        this.l7ProxyDomainCustom = l7ProxyDomainCustom;
        return this;
    }
    public String getL7ProxyDomainCustom() {
        return this.l7ProxyDomainCustom;
    }

    public CreatePrivateAccessApplicationRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreatePrivateAccessApplicationRequest setPortRanges(java.util.List<CreatePrivateAccessApplicationRequestPortRanges> portRanges) {
        this.portRanges = portRanges;
        return this;
    }
    public java.util.List<CreatePrivateAccessApplicationRequestPortRanges> getPortRanges() {
        return this.portRanges;
    }

    public CreatePrivateAccessApplicationRequest setPortalDisplay(CreatePrivateAccessApplicationRequestPortalDisplay portalDisplay) {
        this.portalDisplay = portalDisplay;
        return this;
    }
    public CreatePrivateAccessApplicationRequestPortalDisplay getPortalDisplay() {
        return this.portalDisplay;
    }

    public CreatePrivateAccessApplicationRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

    public CreatePrivateAccessApplicationRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CreatePrivateAccessApplicationRequest setTagIds(java.util.List<String> tagIds) {
        this.tagIds = tagIds;
        return this;
    }
    public java.util.List<String> getTagIds() {
        return this.tagIds;
    }

    public CreatePrivateAccessApplicationRequest setUnauthorizedAccessConfig(PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig) {
        this.unauthorizedAccessConfig = unauthorizedAccessConfig;
        return this;
    }
    public PAApplicationUnauthorizedAccessConfig getUnauthorizedAccessConfig() {
        return this.unauthorizedAccessConfig;
    }

    public static class CreatePrivateAccessApplicationRequestPortRanges extends TeaModel {
        /**
         * <p>The start port. The value must be less than or equal to the end port.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Begin")
        public Integer begin;

        /**
         * <p>The end port. The value must be greater than or equal to the start port.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("End")
        public Integer end;

        public static CreatePrivateAccessApplicationRequestPortRanges build(java.util.Map<String, ?> map) throws Exception {
            CreatePrivateAccessApplicationRequestPortRanges self = new CreatePrivateAccessApplicationRequestPortRanges();
            return TeaModel.build(map, self);
        }

        public CreatePrivateAccessApplicationRequestPortRanges setBegin(Integer begin) {
            this.begin = begin;
            return this;
        }
        public Integer getBegin() {
            return this.begin;
        }

        public CreatePrivateAccessApplicationRequestPortRanges setEnd(Integer end) {
            this.end = end;
            return this;
        }
        public Integer getEnd() {
            return this.end;
        }

    }

    public static class CreatePrivateAccessApplicationRequestPortalDisplay extends TeaModel {
        /**
         * <p>Specifies whether to display the application on the desktop client portal.</p>
         */
        @NameInMap("Client")
        public Boolean client;

        /**
         * <p>Specifies whether to display the application on the mobile client portal.</p>
         */
        @NameInMap("Mobile")
        public Boolean mobile;

        /**
         * <p>Specifies whether to display the application on the web portal.</p>
         */
        @NameInMap("Web")
        public Boolean web;

        public static CreatePrivateAccessApplicationRequestPortalDisplay build(java.util.Map<String, ?> map) throws Exception {
            CreatePrivateAccessApplicationRequestPortalDisplay self = new CreatePrivateAccessApplicationRequestPortalDisplay();
            return TeaModel.build(map, self);
        }

        public CreatePrivateAccessApplicationRequestPortalDisplay setClient(Boolean client) {
            this.client = client;
            return this;
        }
        public Boolean getClient() {
            return this.client;
        }

        public CreatePrivateAccessApplicationRequestPortalDisplay setMobile(Boolean mobile) {
            this.mobile = mobile;
            return this;
        }
        public Boolean getMobile() {
            return this.mobile;
        }

        public CreatePrivateAccessApplicationRequestPortalDisplay setWeb(Boolean web) {
            this.web = web;
            return this;
        }
        public Boolean getWeb() {
            return this.web;
        }

    }

}
