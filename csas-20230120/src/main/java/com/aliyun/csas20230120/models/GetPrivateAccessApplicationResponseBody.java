// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class GetPrivateAccessApplicationResponseBody extends TeaModel {
    /**
     * <p>The private access application.</p>
     */
    @NameInMap("Application")
    public GetPrivateAccessApplicationResponseBodyApplication application;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3ACC5EDC-2B7D-5032-8C58-D7615D66C1D4</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetPrivateAccessApplicationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPrivateAccessApplicationResponseBody self = new GetPrivateAccessApplicationResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPrivateAccessApplicationResponseBody setApplication(GetPrivateAccessApplicationResponseBodyApplication application) {
        this.application = application;
        return this;
    }
    public GetPrivateAccessApplicationResponseBodyApplication getApplication() {
        return this.application;
    }

    public GetPrivateAccessApplicationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetPrivateAccessApplicationResponseBodyApplicationPortRanges extends TeaModel {
        /**
         * <p>The start port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Begin")
        public Integer begin;

        /**
         * <p>The end port.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("End")
        public Integer end;

        public static GetPrivateAccessApplicationResponseBodyApplicationPortRanges build(java.util.Map<String, ?> map) throws Exception {
            GetPrivateAccessApplicationResponseBodyApplicationPortRanges self = new GetPrivateAccessApplicationResponseBodyApplicationPortRanges();
            return TeaModel.build(map, self);
        }

        public GetPrivateAccessApplicationResponseBodyApplicationPortRanges setBegin(Integer begin) {
            this.begin = begin;
            return this;
        }
        public Integer getBegin() {
            return this.begin;
        }

        public GetPrivateAccessApplicationResponseBodyApplicationPortRanges setEnd(Integer end) {
            this.end = end;
            return this;
        }
        public Integer getEnd() {
            return this.end;
        }

    }

    public static class GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay extends TeaModel {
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
         * <p>Specifies whether to display the application on the portal website.</p>
         */
        @NameInMap("Web")
        public Boolean web;

        public static GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay build(java.util.Map<String, ?> map) throws Exception {
            GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay self = new GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay();
            return TeaModel.build(map, self);
        }

        public GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay setClient(Boolean client) {
            this.client = client;
            return this;
        }
        public Boolean getClient() {
            return this.client;
        }

        public GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay setMobile(Boolean mobile) {
            this.mobile = mobile;
            return this;
        }
        public Boolean getMobile() {
            return this.mobile;
        }

        public GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay setWeb(Boolean web) {
            this.web = web;
            return this;
        }
        public Boolean getWeb() {
            return this.web;
        }

    }

    public static class GetPrivateAccessApplicationResponseBodyApplication extends TeaModel {
        /**
         * <p>The application address groups. This parameter is required when ConfigMode is set to Precise and cannot be specified when ConfigMode is an empty string.</p>
         */
        @NameInMap("AddressGroups")
        public java.util.List<AddressGroup> addressGroups;

        /**
         * <p>The addresses of the private access application.</p>
         */
        @NameInMap("Addresses")
        public java.util.List<String> addresses;

        /**
         * <p>The ID of the private access application.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-application-e12860ef6c48****</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        /**
         * <p>Specifies whether the application is an automatic creation. Valid values:</p>
         * <ul>
         * <li>0: Manual creation.</li>
         * <li>1: Automatic creation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AutoGenerated")
        public Integer autoGenerated;

        /**
         * <p>The browser access mode. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("BrowserAccessStatus")
        public String browserAccessStatus;

        /**
         * <p>The configuration mode. Valid values:</p>
         * <ul>
         * <li>Empty string: Default mode.</li>
         * <li>Precise: Precise mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Precise</p>
         */
        @NameInMap("ConfigMode")
        public String configMode;

        /**
         * <p>The IDs of the connectors.</p>
         */
        @NameInMap("ConnectorIds")
        public java.util.List<String> connectorIds;

        /**
         * <p>The time when the private access application was created. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-08-30 16:50:32</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the private access application.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a private access application</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The list of download control policy IDs associated with the application.</p>
         */
        @NameInMap("DownloadControlPolicyIds")
        public java.util.List<String> downloadControlPolicyIds;

        /**
         * <p>The health check configuration. This parameter contains a valid configuration only when the health check mode is Continuous.</p>
         */
        @NameInMap("HealthCheckConfig")
        public HealthCheckConfig healthCheckConfig;

        /**
         * <p>The health check mode. Valid values:</p>
         * <ul>
         * <li>OnAccess: Checks upon access.</li>
         * <li>Continuous: Checks continuously.</li>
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
         * <p>The mapped proxy domain name in browser access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>app.example.com</p>
         */
        @NameInMap("L7ProxyDomainAutomatic")
        public String l7ProxyDomainAutomatic;

        /**
         * <p>The custom proxy domain name in browser access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>app.example.com</p>
         */
        @NameInMap("L7ProxyDomainCustom")
        public String l7ProxyDomainCustom;

        /**
         * <p>The name of the private access application.</p>
         * 
         * <strong>example:</strong>
         * <p>private_access_application_name</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The IDs of the private access policies.</p>
         */
        @NameInMap("PolicyIds")
        public java.util.List<String> policyIds;

        /**
         * <p>The port ranges of the private access application. Multiple port ranges cannot be duplicate or overlap.</p>
         */
        @NameInMap("PortRanges")
        public java.util.List<GetPrivateAccessApplicationResponseBodyApplicationPortRanges> portRanges;

        /**
         * <p>The application portal display flag.</p>
         */
        @NameInMap("PortalDisplay")
        public GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay portalDisplay;

        /**
         * <p>The protocol of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>All</strong>: All protocols.</li>
         * <li><strong>TCP</strong>: TCP.</li>
         * <li><strong>UDP</strong>: UDP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>All</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The status of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The IDs of the private access tags.</p>
         */
        @NameInMap("TagIds")
        public java.util.List<String> tagIds;

        /**
         * <p>The configuration for unauthorized application access requests.</p>
         */
        @NameInMap("UnauthorizedAccessConfig")
        public PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig;

        public static GetPrivateAccessApplicationResponseBodyApplication build(java.util.Map<String, ?> map) throws Exception {
            GetPrivateAccessApplicationResponseBodyApplication self = new GetPrivateAccessApplicationResponseBodyApplication();
            return TeaModel.build(map, self);
        }

        public GetPrivateAccessApplicationResponseBodyApplication setAddressGroups(java.util.List<AddressGroup> addressGroups) {
            this.addressGroups = addressGroups;
            return this;
        }
        public java.util.List<AddressGroup> getAddressGroups() {
            return this.addressGroups;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setAddresses(java.util.List<String> addresses) {
            this.addresses = addresses;
            return this;
        }
        public java.util.List<String> getAddresses() {
            return this.addresses;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setAutoGenerated(Integer autoGenerated) {
            this.autoGenerated = autoGenerated;
            return this;
        }
        public Integer getAutoGenerated() {
            return this.autoGenerated;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setBrowserAccessStatus(String browserAccessStatus) {
            this.browserAccessStatus = browserAccessStatus;
            return this;
        }
        public String getBrowserAccessStatus() {
            return this.browserAccessStatus;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setConfigMode(String configMode) {
            this.configMode = configMode;
            return this;
        }
        public String getConfigMode() {
            return this.configMode;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setConnectorIds(java.util.List<String> connectorIds) {
            this.connectorIds = connectorIds;
            return this;
        }
        public java.util.List<String> getConnectorIds() {
            return this.connectorIds;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setDownloadControlPolicyIds(java.util.List<String> downloadControlPolicyIds) {
            this.downloadControlPolicyIds = downloadControlPolicyIds;
            return this;
        }
        public java.util.List<String> getDownloadControlPolicyIds() {
            return this.downloadControlPolicyIds;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setHealthCheckConfig(HealthCheckConfig healthCheckConfig) {
            this.healthCheckConfig = healthCheckConfig;
            return this;
        }
        public HealthCheckConfig getHealthCheckConfig() {
            return this.healthCheckConfig;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setHealthCheckMode(String healthCheckMode) {
            this.healthCheckMode = healthCheckMode;
            return this;
        }
        public String getHealthCheckMode() {
            return this.healthCheckMode;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setL7Config(PAL7Config l7Config) {
            this.l7Config = l7Config;
            return this;
        }
        public PAL7Config getL7Config() {
            return this.l7Config;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setL7ProxyDomainAutomatic(String l7ProxyDomainAutomatic) {
            this.l7ProxyDomainAutomatic = l7ProxyDomainAutomatic;
            return this;
        }
        public String getL7ProxyDomainAutomatic() {
            return this.l7ProxyDomainAutomatic;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setL7ProxyDomainCustom(String l7ProxyDomainCustom) {
            this.l7ProxyDomainCustom = l7ProxyDomainCustom;
            return this;
        }
        public String getL7ProxyDomainCustom() {
            return this.l7ProxyDomainCustom;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setPolicyIds(java.util.List<String> policyIds) {
            this.policyIds = policyIds;
            return this;
        }
        public java.util.List<String> getPolicyIds() {
            return this.policyIds;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setPortRanges(java.util.List<GetPrivateAccessApplicationResponseBodyApplicationPortRanges> portRanges) {
            this.portRanges = portRanges;
            return this;
        }
        public java.util.List<GetPrivateAccessApplicationResponseBodyApplicationPortRanges> getPortRanges() {
            return this.portRanges;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setPortalDisplay(GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay portalDisplay) {
            this.portalDisplay = portalDisplay;
            return this;
        }
        public GetPrivateAccessApplicationResponseBodyApplicationPortalDisplay getPortalDisplay() {
            return this.portalDisplay;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setTagIds(java.util.List<String> tagIds) {
            this.tagIds = tagIds;
            return this;
        }
        public java.util.List<String> getTagIds() {
            return this.tagIds;
        }

        public GetPrivateAccessApplicationResponseBodyApplication setUnauthorizedAccessConfig(PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig) {
            this.unauthorizedAccessConfig = unauthorizedAccessConfig;
            return this;
        }
        public PAApplicationUnauthorizedAccessConfig getUnauthorizedAccessConfig() {
            return this.unauthorizedAccessConfig;
        }

    }

}
