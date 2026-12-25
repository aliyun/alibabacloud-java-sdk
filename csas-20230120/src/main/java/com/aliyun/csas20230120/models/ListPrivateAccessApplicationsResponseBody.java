// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class ListPrivateAccessApplicationsResponseBody extends TeaModel {
    /**
     * <p>The list of private access applications.</p>
     */
    @NameInMap("Applications")
    public java.util.List<ListPrivateAccessApplicationsResponseBodyApplications> applications;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>748CFDC7-1EB6-5B8B-9405-DA76ED5BB60D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of private access applications.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalNum")
    public Integer totalNum;

    public static ListPrivateAccessApplicationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPrivateAccessApplicationsResponseBody self = new ListPrivateAccessApplicationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPrivateAccessApplicationsResponseBody setApplications(java.util.List<ListPrivateAccessApplicationsResponseBodyApplications> applications) {
        this.applications = applications;
        return this;
    }
    public java.util.List<ListPrivateAccessApplicationsResponseBodyApplications> getApplications() {
        return this.applications;
    }

    public ListPrivateAccessApplicationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPrivateAccessApplicationsResponseBody setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
        return this;
    }
    public Integer getTotalNum() {
        return this.totalNum;
    }

    public static class ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges extends TeaModel {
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

        public static ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges build(java.util.Map<String, ?> map) throws Exception {
            ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges self = new ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges();
            return TeaModel.build(map, self);
        }

        public ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges setBegin(Integer begin) {
            this.begin = begin;
            return this;
        }
        public Integer getBegin() {
            return this.begin;
        }

        public ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges setEnd(Integer end) {
            this.end = end;
            return this;
        }
        public Integer getEnd() {
            return this.end;
        }

    }

    public static class ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay extends TeaModel {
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

        public static ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay build(java.util.Map<String, ?> map) throws Exception {
            ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay self = new ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay();
            return TeaModel.build(map, self);
        }

        public ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay setClient(Boolean client) {
            this.client = client;
            return this;
        }
        public Boolean getClient() {
            return this.client;
        }

        public ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay setMobile(Boolean mobile) {
            this.mobile = mobile;
            return this;
        }
        public Boolean getMobile() {
            return this.mobile;
        }

        public ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay setWeb(Boolean web) {
            this.web = web;
            return this;
        }
        public Boolean getWeb() {
            return this.web;
        }

    }

    public static class ListPrivateAccessApplicationsResponseBodyApplications extends TeaModel {
        /**
         * <p>The application address groups. This parameter is returned when ConfigMode is set to Precise, and is empty when ConfigMode is an empty string.</p>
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
         * <p>Specifies whether the application is created by automatic creation. Valid values:</p>
         * <ul>
         * <li>0: The application is manually created.</li>
         * <li>1: The application is automatically created.</li>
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
         * <li>Empty string: The default mode.</li>
         * <li>Precise: The precise mode.</li>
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
         * <p>2022-12-16 15:03:42</p>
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
         * <p>The health check configuration. This parameter contains valid configurations only when the health check mode is Continuous.</p>
         */
        @NameInMap("HealthCheckConfig")
        public HealthCheckConfig healthCheckConfig;

        /**
         * <p>The health check mode. Valid values:</p>
         * <ul>
         * <li>OnAccess: checks upon access.</li>
         * <li>Continuous: continuous checks.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OnAccess</p>
         */
        @NameInMap("HealthCheckMode")
        public String healthCheckMode;

        /**
         * <p>The mapped proxy domain name for the browser access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>app1-xxx.at.cloudssecsase.com</p>
         */
        @NameInMap("L7ProxyDomainAutomatic")
        public String l7ProxyDomainAutomatic;

        /**
         * <p>The custom proxy domain name for the browser access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>app1.example.com</p>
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
         * <p>The port ranges of the private access application. Multiple port ranges cannot overlap or be duplicates.</p>
         */
        @NameInMap("PortRanges")
        public java.util.List<ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges> portRanges;

        /**
         * <p>The application portal display flag.</p>
         */
        @NameInMap("PortalDisplay")
        public ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay portalDisplay;

        /**
         * <p>The protocol of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>All</strong>: all protocols.</li>
         * <li><strong>TCP</strong></li>
         * <li><strong>UDP</strong></li>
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

        public static ListPrivateAccessApplicationsResponseBodyApplications build(java.util.Map<String, ?> map) throws Exception {
            ListPrivateAccessApplicationsResponseBodyApplications self = new ListPrivateAccessApplicationsResponseBodyApplications();
            return TeaModel.build(map, self);
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setAddressGroups(java.util.List<AddressGroup> addressGroups) {
            this.addressGroups = addressGroups;
            return this;
        }
        public java.util.List<AddressGroup> getAddressGroups() {
            return this.addressGroups;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setAddresses(java.util.List<String> addresses) {
            this.addresses = addresses;
            return this;
        }
        public java.util.List<String> getAddresses() {
            return this.addresses;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setAutoGenerated(Integer autoGenerated) {
            this.autoGenerated = autoGenerated;
            return this;
        }
        public Integer getAutoGenerated() {
            return this.autoGenerated;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setBrowserAccessStatus(String browserAccessStatus) {
            this.browserAccessStatus = browserAccessStatus;
            return this;
        }
        public String getBrowserAccessStatus() {
            return this.browserAccessStatus;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setConfigMode(String configMode) {
            this.configMode = configMode;
            return this;
        }
        public String getConfigMode() {
            return this.configMode;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setConnectorIds(java.util.List<String> connectorIds) {
            this.connectorIds = connectorIds;
            return this;
        }
        public java.util.List<String> getConnectorIds() {
            return this.connectorIds;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setDownloadControlPolicyIds(java.util.List<String> downloadControlPolicyIds) {
            this.downloadControlPolicyIds = downloadControlPolicyIds;
            return this;
        }
        public java.util.List<String> getDownloadControlPolicyIds() {
            return this.downloadControlPolicyIds;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setHealthCheckConfig(HealthCheckConfig healthCheckConfig) {
            this.healthCheckConfig = healthCheckConfig;
            return this;
        }
        public HealthCheckConfig getHealthCheckConfig() {
            return this.healthCheckConfig;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setHealthCheckMode(String healthCheckMode) {
            this.healthCheckMode = healthCheckMode;
            return this;
        }
        public String getHealthCheckMode() {
            return this.healthCheckMode;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setL7ProxyDomainAutomatic(String l7ProxyDomainAutomatic) {
            this.l7ProxyDomainAutomatic = l7ProxyDomainAutomatic;
            return this;
        }
        public String getL7ProxyDomainAutomatic() {
            return this.l7ProxyDomainAutomatic;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setL7ProxyDomainCustom(String l7ProxyDomainCustom) {
            this.l7ProxyDomainCustom = l7ProxyDomainCustom;
            return this;
        }
        public String getL7ProxyDomainCustom() {
            return this.l7ProxyDomainCustom;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setPolicyIds(java.util.List<String> policyIds) {
            this.policyIds = policyIds;
            return this;
        }
        public java.util.List<String> getPolicyIds() {
            return this.policyIds;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setPortRanges(java.util.List<ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges> portRanges) {
            this.portRanges = portRanges;
            return this;
        }
        public java.util.List<ListPrivateAccessApplicationsResponseBodyApplicationsPortRanges> getPortRanges() {
            return this.portRanges;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setPortalDisplay(ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay portalDisplay) {
            this.portalDisplay = portalDisplay;
            return this;
        }
        public ListPrivateAccessApplicationsResponseBodyApplicationsPortalDisplay getPortalDisplay() {
            return this.portalDisplay;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListPrivateAccessApplicationsResponseBodyApplications setTagIds(java.util.List<String> tagIds) {
            this.tagIds = tagIds;
            return this;
        }
        public java.util.List<String> getTagIds() {
            return this.tagIds;
        }

    }

}
