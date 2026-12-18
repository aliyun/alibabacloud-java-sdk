// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboard extends TeaModel {
    /**
     * <p>The ID of the managed Dashboard instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pdb0123456789abc</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The user-specified name of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>training-dashboard</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>Specifies whether to request enabling public network write access. This does not mean that the public network endpoint is ready.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnablePublicIngest")
    public Boolean enablePublicIngest;

    /**
     * <p>The reason for the instance operation or resource preparation failure. This is returned only when a failure occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>Insufficient quota</p>
     */
    @NameInMap("FailureReason")
    public String failureReason;

    /**
     * <p>The server-side import path whitelist. Whitelist details are returned only by GetPaiDashboard. An empty array disables path import.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/mnt/imports/a1b2c3d4e5f6/experiments/2026&quot;]</p>
     */
    @NameInMap("ImportAllowlist")
    public java.util.List<String> importAllowlist;

    /**
     * <p>The reason why the import configuration is incomplete or rolled back.</p>
     * 
     * <strong>example:</strong>
     * <p>The imported dataset version is not published yet.</p>
     */
    @NameInMap("ImportFailureReason")
    public String importFailureReason;

    /**
     * <p>The import mount summary, including the count, storage type, and publish status.</p>
     */
    @NameInMap("ImportMountSummary")
    public PaiDashboardImportMountSummary importMountSummary;

    /**
     * <p>The read-only mounts and container paths. Mount details are returned only by GetPaiDashboard.</p>
     */
    @NameInMap("ImportMounts")
    public java.util.List<PaiDashboardImportMount> importMounts;

    /**
     * <p>The import configuration status. A value of Published indicates that the configuration has been published to the workload.</p>
     * 
     * <strong>example:</strong>
     * <p>Published</p>
     */
    @NameInMap("ImportStatus")
    public String importStatus;

    /**
     * <p>The ID of the NAS data source used for persistence in the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>d-nasexample</p>
     */
    @NameInMap("NasDataSourceId")
    public String nasDataSourceId;

    /**
     * <p>The absolute subdirectory in NAS dedicated to the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>/dashboards/training-dashboard</p>
     */
    @NameInMap("NasPath")
    public String nasPath;

    /**
     * <p>The direct mount URI for the home directory. This is returned by GetPaiDashboard when URI direct mounting is used.</p>
     * 
     * <strong>example:</strong>
     * <p>nas://0b7974854d.cn-hangzhou/training/</p>
     */
    @NameInMap("NasUri")
    public String nasUri;

    /**
     * <p>The resource configuration for a single pod.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Cpu&quot;:2,&quot;MemoryGiB&quot;:4,&quot;Gpu&quot;:0}</p>
     */
    @NameInMap("PodResources")
    public PaiDashboardPodResources podResources;

    /**
     * <p>The quota queue priority of the Dashboard. Valid values: 1 to 9. Default value: 9.</p>
     * 
     * <strong>example:</strong>
     * <p>9</p>
     */
    @NameInMap("Priority")
    public Integer priority;

    /**
     * <p>The private IP address of the current instance in the user VPC. This may change when the pod is rebuilt.</p>
     * 
     * <strong>example:</strong>
     * <p>192.0.2.10</p>
     */
    @NameInMap("PrivateIp")
    public String privateIp;

    /**
     * <p>The ID of the elastic IP address (EIP) in NAT mode.</p>
     * 
     * <strong>example:</strong>
     * <p>eip-bp1example</p>
     */
    @NameInMap("PublicEipId")
    public String publicEipId;

    /**
     * <p>The ID of the configured NAT gateway or public NLB.</p>
     * 
     * <strong>example:</strong>
     * <p>ngw-bp1example</p>
     */
    @NameInMap("PublicGatewayId")
    public String publicGatewayId;

    /**
     * <p>The public network access method, which can be NAT or NLB. Default value: NLB.</p>
     * 
     * <strong>example:</strong>
     * <p>NAT</p>
     */
    @NameInMap("PublicGatewayType")
    public String publicGatewayType;

    /**
     * <p>The verified public network forwarding endpoint, which can be the public IP address of the NAT gateway or the NLB domain name. This is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>sdk.example.com</p>
     */
    @NameInMap("PublicIngestEndpoint")
    public String publicIngestEndpoint;

    /**
     * <p>The effective public network access port, including the automatically allocated port.</p>
     * 
     * <strong>example:</strong>
     * <p>32097</p>
     */
    @NameInMap("PublicIngestPort")
    public Integer publicIngestPort;

    /**
     * <p>The supplementary description of the public network write status, which can be used to troubleshoot the cause of the not-ready state.</p>
     * 
     * <strong>example:</strong>
     * <p>Listener is being prepared</p>
     */
    @NameInMap("PublicIngestReason")
    public String publicIngestReason;

    /**
     * <p>The public network write status. Valid values: Disabled, Pending, Invalid, and Ready.</p>
     * 
     * <strong>example:</strong>
     * <p>Ready</p>
     */
    @NameInMap("PublicIngestStatus")
    public String publicIngestStatus;

    /**
     * <p>The full HTTPS URL for public network access. This is returned only when the public network listener, certificate, source restrictions, and routing are all ready.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://sdk.example.com:32097/">https://sdk.example.com:32097/</a></p>
     */
    @NameInMap("PublicIngestUrl")
    public String publicIngestUrl;

    /**
     * <p>The requested public port in the configuration. A value of 0 indicates automatic allocation.</p>
     * 
     * <strong>example:</strong>
     * <p>32097</p>
     */
    @NameInMap("PublicPort")
    public Integer publicPort;

    /**
     * <p>The ID of the quota used by the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>quota-example01</p>
     */
    @NameInMap("QuotaId")
    public String quotaId;

    /**
     * <p>The configuration version of the instance. Obtain the latest value from the details before writing.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("Revision")
    public Long revision;

    /**
     * <p>The listening port of the Dashboard SDK container. Default value: 8197.</p>
     * 
     * <strong>example:</strong>
     * <p>8197</p>
     */
    @NameInMap("SdkPort")
    public Integer sdkPort;

    /**
     * <p>The SDK service name. Default value: Dashboard SDK.</p>
     * 
     * <strong>example:</strong>
     * <p>Dashboard SDK</p>
     */
    @NameInMap("SdkServiceName")
    public String sdkServiceName;

    /**
     * <p>The ID of the security group used by the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp1example</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>The current lifecycle status of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the vSwitch used by the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1example</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The private DNS write URL for the Dashboard SDK. This is returned when the instance is running and the private DNS is ready, allowing SDKs in the user VPC to write data.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://pdb0123456789abc-sdk.pai.internal:8197">http://pdb0123456789abc-sdk.pai.internal:8197</a></p>
     */
    @NameInMap("VpcDomainIngestUrl")
    public String vpcDomainIngestUrl;

    /**
     * <p>The ID of the virtual private cloud (VPC) to which the instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1example</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The full HTTPS URL for VPC SDK write access.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://sdk-internal.example.com/">https://sdk-internal.example.com/</a></p>
     */
    @NameInMap("VpcIngestUrl")
    public String vpcIngestUrl;

    /**
     * <p>The backend port of the PAI web proxy, which is not exposed to training clients.</p>
     * 
     * <strong>example:</strong>
     * <p>8196</p>
     */
    @NameInMap("WebPort")
    public Integer webPort;

    /**
     * <p>The web URL that requires PAI logon and workspace authorization.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://dashboard.example.com/">https://dashboard.example.com/</a></p>
     */
    @NameInMap("WebUrl")
    public String webUrl;

    /**
     * <p>The ID of the workspace to which the instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static PaiDashboard build(java.util.Map<String, ?> map) throws Exception {
        PaiDashboard self = new PaiDashboard();
        return TeaModel.build(map, self);
    }

    public PaiDashboard setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public PaiDashboard setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public PaiDashboard setEnablePublicIngest(Boolean enablePublicIngest) {
        this.enablePublicIngest = enablePublicIngest;
        return this;
    }
    public Boolean getEnablePublicIngest() {
        return this.enablePublicIngest;
    }

    public PaiDashboard setFailureReason(String failureReason) {
        this.failureReason = failureReason;
        return this;
    }
    public String getFailureReason() {
        return this.failureReason;
    }

    public PaiDashboard setImportAllowlist(java.util.List<String> importAllowlist) {
        this.importAllowlist = importAllowlist;
        return this;
    }
    public java.util.List<String> getImportAllowlist() {
        return this.importAllowlist;
    }

    public PaiDashboard setImportFailureReason(String importFailureReason) {
        this.importFailureReason = importFailureReason;
        return this;
    }
    public String getImportFailureReason() {
        return this.importFailureReason;
    }

    public PaiDashboard setImportMountSummary(PaiDashboardImportMountSummary importMountSummary) {
        this.importMountSummary = importMountSummary;
        return this;
    }
    public PaiDashboardImportMountSummary getImportMountSummary() {
        return this.importMountSummary;
    }

    public PaiDashboard setImportMounts(java.util.List<PaiDashboardImportMount> importMounts) {
        this.importMounts = importMounts;
        return this;
    }
    public java.util.List<PaiDashboardImportMount> getImportMounts() {
        return this.importMounts;
    }

    public PaiDashboard setImportStatus(String importStatus) {
        this.importStatus = importStatus;
        return this;
    }
    public String getImportStatus() {
        return this.importStatus;
    }

    public PaiDashboard setNasDataSourceId(String nasDataSourceId) {
        this.nasDataSourceId = nasDataSourceId;
        return this;
    }
    public String getNasDataSourceId() {
        return this.nasDataSourceId;
    }

    public PaiDashboard setNasPath(String nasPath) {
        this.nasPath = nasPath;
        return this;
    }
    public String getNasPath() {
        return this.nasPath;
    }

    public PaiDashboard setNasUri(String nasUri) {
        this.nasUri = nasUri;
        return this;
    }
    public String getNasUri() {
        return this.nasUri;
    }

    public PaiDashboard setPodResources(PaiDashboardPodResources podResources) {
        this.podResources = podResources;
        return this;
    }
    public PaiDashboardPodResources getPodResources() {
        return this.podResources;
    }

    public PaiDashboard setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public PaiDashboard setPrivateIp(String privateIp) {
        this.privateIp = privateIp;
        return this;
    }
    public String getPrivateIp() {
        return this.privateIp;
    }

    public PaiDashboard setPublicEipId(String publicEipId) {
        this.publicEipId = publicEipId;
        return this;
    }
    public String getPublicEipId() {
        return this.publicEipId;
    }

    public PaiDashboard setPublicGatewayId(String publicGatewayId) {
        this.publicGatewayId = publicGatewayId;
        return this;
    }
    public String getPublicGatewayId() {
        return this.publicGatewayId;
    }

    public PaiDashboard setPublicGatewayType(String publicGatewayType) {
        this.publicGatewayType = publicGatewayType;
        return this;
    }
    public String getPublicGatewayType() {
        return this.publicGatewayType;
    }

    public PaiDashboard setPublicIngestEndpoint(String publicIngestEndpoint) {
        this.publicIngestEndpoint = publicIngestEndpoint;
        return this;
    }
    public String getPublicIngestEndpoint() {
        return this.publicIngestEndpoint;
    }

    public PaiDashboard setPublicIngestPort(Integer publicIngestPort) {
        this.publicIngestPort = publicIngestPort;
        return this;
    }
    public Integer getPublicIngestPort() {
        return this.publicIngestPort;
    }

    public PaiDashboard setPublicIngestReason(String publicIngestReason) {
        this.publicIngestReason = publicIngestReason;
        return this;
    }
    public String getPublicIngestReason() {
        return this.publicIngestReason;
    }

    public PaiDashboard setPublicIngestStatus(String publicIngestStatus) {
        this.publicIngestStatus = publicIngestStatus;
        return this;
    }
    public String getPublicIngestStatus() {
        return this.publicIngestStatus;
    }

    public PaiDashboard setPublicIngestUrl(String publicIngestUrl) {
        this.publicIngestUrl = publicIngestUrl;
        return this;
    }
    public String getPublicIngestUrl() {
        return this.publicIngestUrl;
    }

    public PaiDashboard setPublicPort(Integer publicPort) {
        this.publicPort = publicPort;
        return this;
    }
    public Integer getPublicPort() {
        return this.publicPort;
    }

    public PaiDashboard setQuotaId(String quotaId) {
        this.quotaId = quotaId;
        return this;
    }
    public String getQuotaId() {
        return this.quotaId;
    }

    public PaiDashboard setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public PaiDashboard setSdkPort(Integer sdkPort) {
        this.sdkPort = sdkPort;
        return this;
    }
    public Integer getSdkPort() {
        return this.sdkPort;
    }

    public PaiDashboard setSdkServiceName(String sdkServiceName) {
        this.sdkServiceName = sdkServiceName;
        return this;
    }
    public String getSdkServiceName() {
        return this.sdkServiceName;
    }

    public PaiDashboard setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public PaiDashboard setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public PaiDashboard setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public PaiDashboard setVpcDomainIngestUrl(String vpcDomainIngestUrl) {
        this.vpcDomainIngestUrl = vpcDomainIngestUrl;
        return this;
    }
    public String getVpcDomainIngestUrl() {
        return this.vpcDomainIngestUrl;
    }

    public PaiDashboard setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public PaiDashboard setVpcIngestUrl(String vpcIngestUrl) {
        this.vpcIngestUrl = vpcIngestUrl;
        return this;
    }
    public String getVpcIngestUrl() {
        return this.vpcIngestUrl;
    }

    public PaiDashboard setWebPort(Integer webPort) {
        this.webPort = webPort;
        return this;
    }
    public Integer getWebPort() {
        return this.webPort;
    }

    public PaiDashboard setWebUrl(String webUrl) {
        this.webUrl = webUrl;
        return this;
    }
    public String getWebUrl() {
        return this.webUrl;
    }

    public PaiDashboard setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
