// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboard extends TeaModel {
    /**
     * <p>实例创建时间，采用 RFC 3339 格式</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T00:00:00Z</p>
     */
    @NameInMap("CreationTime")
    public String creationTime;

    /**
     * <p>实例创建人的用户 ID</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("CreatorId")
    public String creatorId;

    /**
     * <p>托管 Dashboard 实例 ID</p>
     * 
     * <strong>example:</strong>
     * <p>pdb0123456789abc</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>用户指定的实例名称</p>
     * 
     * <strong>example:</strong>
     * <p>training-dashboard</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>是否申请开启公网写入；不等同于公网入口已就绪</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnablePublicIngest")
    public Boolean enablePublicIngest;

    /**
     * <p>实例操作或资源准备失败的原因，有失败时返回</p>
     * 
     * <strong>example:</strong>
     * <p>Insufficient quota</p>
     */
    @NameInMap("FailureReason")
    public String failureReason;

    /**
     * <p>仅 GetPaiDashboard 返回白名单明细。空数组关闭路径导入。</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/mnt/imports/a1b2c3d4e5f6/experiments/2026&quot;]</p>
     */
    @NameInMap("ImportAllowlist")
    public java.util.List<String> importAllowlist;

    /**
     * <strong>example:</strong>
     * <p>The imported dataset version is not published yet.</p>
     */
    @NameInMap("ImportFailureReason")
    public String importFailureReason;

    /**
     * <p>包含数量、存储类型和发布状态。</p>
     */
    @NameInMap("ImportMountSummary")
    public PaiDashboardImportMountSummary importMountSummary;

    /**
     * <p>仅 GetPaiDashboard 返回挂载明细。</p>
     */
    @NameInMap("ImportMounts")
    public java.util.List<PaiDashboardImportMount> importMounts;

    /**
     * <p>Published 表示配置已向工作负载发布。</p>
     * 
     * <strong>example:</strong>
     * <p>Published</p>
     */
    @NameInMap("ImportStatus")
    public String importStatus;

    /**
     * <p>列表中的实例记录更新时间，采用 RFC 3339 格式</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-21T00:00:00Z</p>
     */
    @NameInMap("ModifiedTime")
    public String modifiedTime;

    /**
     * <p>工作空间内用于持久化的 NAS 数据源 ID</p>
     * 
     * <strong>example:</strong>
     * <p>d-nasexample</p>
     */
    @NameInMap("NasDataSourceId")
    public String nasDataSourceId;

    /**
     * <p>NAS 内专供该实例使用的绝对子目录</p>
     * 
     * <strong>example:</strong>
     * <p>/dashboards/training-dashboard</p>
     */
    @NameInMap("NasPath")
    public String nasPath;

    /**
     * <p>主目录使用 URI 直挂时，由 GetPaiDashboard 返回。</p>
     * 
     * <strong>example:</strong>
     * <p>nas://0b7974854d.cn-hangzhou/training/</p>
     */
    @NameInMap("NasUri")
    public String nasUri;

    /**
     * <p>单个 Pod 的资源配置</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Cpu&quot;:2,&quot;MemoryGiB&quot;:4,&quot;Gpu&quot;:0}</p>
     */
    @NameInMap("PodResources")
    public PaiDashboardPodResources podResources;

    /**
     * <p>Dashboard 的 Quota 队列优先级，取值 1–9。未设置的实例使用 9。</p>
     * 
     * <strong>example:</strong>
     * <p>9</p>
     */
    @NameInMap("Priority")
    public Integer priority;

    /**
     * <p>当前实例用户 VPC 网卡 IP，可随 Pod 重建变化</p>
     * 
     * <strong>example:</strong>
     * <p>192.0.2.10</p>
     */
    @NameInMap("PrivateIp")
    public String privateIp;

    /**
     * <p>NAT 模式下的弹性公网 IP ID</p>
     * 
     * <strong>example:</strong>
     * <p>eip-bp1example</p>
     */
    @NameInMap("PublicEipId")
    public String publicEipId;

    /**
     * <p>配置的 NAT 网关或公网 NLB ID</p>
     * 
     * <strong>example:</strong>
     * <p>ngw-bp1example</p>
     */
    @NameInMap("PublicGatewayId")
    public String publicGatewayId;

    /**
     * <p>公网接入方式 NAT 或 NLB，未配置时默认为 NLB</p>
     * 
     * <strong>example:</strong>
     * <p>NAT</p>
     */
    @NameInMap("PublicGatewayType")
    public String publicGatewayType;

    /**
     * <p>已验证的公网转发地址：NAT 公网 IP 或 NLB 域名，供排查使用</p>
     * 
     * <strong>example:</strong>
     * <p>sdk.example.com</p>
     */
    @NameInMap("PublicIngestEndpoint")
    public String publicIngestEndpoint;

    /**
     * <p>已生效的实际公网访问端口，包含自动分配结果</p>
     * 
     * <strong>example:</strong>
     * <p>32097</p>
     */
    @NameInMap("PublicIngestPort")
    public Integer publicIngestPort;

    /**
     * <p>公网写入状态的补充说明，可用于定位未就绪原因</p>
     * 
     * <strong>example:</strong>
     * <p>Listener is being prepared</p>
     */
    @NameInMap("PublicIngestReason")
    public String publicIngestReason;

    /**
     * <p>公网写入状态：Disabled、Pending、Invalid 或 Ready</p>
     * 
     * <strong>example:</strong>
     * <p>Ready</p>
     */
    @NameInMap("PublicIngestStatus")
    public String publicIngestStatus;

    /**
     * <p>仅当公网监听、证书、来源限制和路由均就绪时返回完整 HTTPS 地址</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://sdk.example.com:32097/">https://sdk.example.com:32097/</a></p>
     */
    @NameInMap("PublicIngestUrl")
    public String publicIngestUrl;

    /**
     * <p>配置中要求的公网端口，0 表示自动分配</p>
     * 
     * <strong>example:</strong>
     * <p>32097</p>
     */
    @NameInMap("PublicPort")
    public Integer publicPort;

    /**
     * <p>实例使用的 quota ID</p>
     * 
     * <strong>example:</strong>
     * <p>quota-example01</p>
     */
    @NameInMap("QuotaId")
    public String quotaId;

    /**
     * <p>实例配置版本，写入前从详情获取最新值</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("Revision")
    public Long revision;

    /**
     * <p>Dashboard SDK 容器监听端口，默认 8197</p>
     * 
     * <strong>example:</strong>
     * <p>8197</p>
     */
    @NameInMap("SdkPort")
    public Integer sdkPort;

    /**
     * <p>SDK 服务名称，默认 Dashboard SDK</p>
     * 
     * <strong>example:</strong>
     * <p>Dashboard SDK</p>
     */
    @NameInMap("SdkServiceName")
    public String sdkServiceName;

    /**
     * <p>实例使用的安全组 ID</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp1example</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    /**
     * <p>实例当前的生命周期状态</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>实例使用的交换机 ID</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1example</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>实例运行且私网 DNS 就绪时返回，供用户 VPC 内的 SDK 写入数据。</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://pdb0123456789abc-sdk.pai.internal:8197">http://pdb0123456789abc-sdk.pai.internal:8197</a></p>
     */
    @NameInMap("VpcDomainIngestUrl")
    public String vpcDomainIngestUrl;

    /**
     * <p>实例所属专有网络 ID</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1example</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>VPC SDK 写入的完整 HTTPS 地址</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://sdk-internal.example.com/">https://sdk-internal.example.com/</a></p>
     */
    @NameInMap("VpcIngestUrl")
    public String vpcIngestUrl;

    /**
     * <p>PAI 网页代理的后端端口，不对训练客户端暴露</p>
     * 
     * <strong>example:</strong>
     * <p>8196</p>
     */
    @NameInMap("WebPort")
    public Integer webPort;

    /**
     * <p>需要 PAI 登录和工作空间授权的网页地址</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://dashboard.example.com/">https://dashboard.example.com/</a></p>
     */
    @NameInMap("WebUrl")
    public String webUrl;

    /**
     * <p>实例所属工作空间 ID</p>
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

    public PaiDashboard setCreationTime(String creationTime) {
        this.creationTime = creationTime;
        return this;
    }
    public String getCreationTime() {
        return this.creationTime;
    }

    public PaiDashboard setCreatorId(String creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    public String getCreatorId() {
        return this.creatorId;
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

    public PaiDashboard setModifiedTime(String modifiedTime) {
        this.modifiedTime = modifiedTime;
        return this;
    }
    public String getModifiedTime() {
        return this.modifiedTime;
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
