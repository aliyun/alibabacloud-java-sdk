// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateK8sAccessInfoRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayApiName")
    @Deprecated
    public String aliyunYundunGatewayApiName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayPopName")
    @Deprecated
    public String aliyunYundunGatewayPopName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayProjectName")
    @Deprecated
    public String aliyunYundunGatewayProjectName;

    /**
     * <p>The SLS Logstore for the audit log.</p>
     * 
     * <strong>example:</strong>
     * <p>audit-cf6baf6afa106eca665296fdf68b65bf</p>
     */
    @NameInMap("AuditLogStore")
    public String auditLogStore;

    /**
     * <p>The Simple Log Service (SLS) project for the audit log.</p>
     * 
     * <strong>example:</strong>
     * <p>k8s-log-custom-huxintest1018-2</p>
     */
    @NameInMap("AuditProject")
    public String auditProject;

    /**
     * <p>The region of the audit log.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("AuditRegionId")
    public String auditRegionId;

    /**
     * <p>The multi-cloud cluster ID generated and synchronized by the server. This parameter is optional. If provided, the cluster must belong to the current trusted tenant and remain valid.</p>
     * 
     * <strong>example:</strong>
     * <p>cf3824769c85441b4bf3****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the Kubernetes cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The CPU architecture, which can be the ARM architecture or the x86 architecture.</p>
     * 
     * <strong>example:</strong>
     * <p>arm</p>
     */
    @NameInMap("CpuArch")
    public String cpuArch;

    /**
     * <p>The expected deployment profiles. The server re-verifies the authorization, directory, and actual capabilities.</p>
     */
    @NameInMap("DeploymentProfileCodes")
    public java.util.List<String> deploymentProfileCodes;

    /**
     * <p>The expiration time for container access. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1711951508388</p>
     */
    @NameInMap("ExpireDate")
    public Long expireDate;

    /**
     * <p>The ID of the host group.</p>
     * 
     * <strong>example:</strong>
     * <p>11341690</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>The new multi-cloud policy cloud-k8s-install-v2. If this parameter is omitted, the historical behavior is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud-k8s-install-v2</p>
     */
    @NameInMap("InstallPolicyVersion")
    public String installPolicyVersion;

    /**
     * <p>The cloud asset provider. Valid values:</p>
     * <ul>
     * <li><strong>Tencent</strong></li>
     * <li><strong>HUAWEICLOUD</strong></li>
     * <li><strong>Azure</strong></li>
     * <li><strong>AWS</strong> </li>
     * <li><strong>Other cloud assets</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Tencent</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static GenerateK8sAccessInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateK8sAccessInfoRequest self = new GenerateK8sAccessInfoRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public GenerateK8sAccessInfoRequest setAliyunYundunGatewayApiName(String aliyunYundunGatewayApiName) {
        this.aliyunYundunGatewayApiName = aliyunYundunGatewayApiName;
        return this;
    }
    public String getAliyunYundunGatewayApiName() {
        return this.aliyunYundunGatewayApiName;
    }

    @Deprecated
    public GenerateK8sAccessInfoRequest setAliyunYundunGatewayPopName(String aliyunYundunGatewayPopName) {
        this.aliyunYundunGatewayPopName = aliyunYundunGatewayPopName;
        return this;
    }
    public String getAliyunYundunGatewayPopName() {
        return this.aliyunYundunGatewayPopName;
    }

    @Deprecated
    public GenerateK8sAccessInfoRequest setAliyunYundunGatewayProjectName(String aliyunYundunGatewayProjectName) {
        this.aliyunYundunGatewayProjectName = aliyunYundunGatewayProjectName;
        return this;
    }
    public String getAliyunYundunGatewayProjectName() {
        return this.aliyunYundunGatewayProjectName;
    }

    public GenerateK8sAccessInfoRequest setAuditLogStore(String auditLogStore) {
        this.auditLogStore = auditLogStore;
        return this;
    }
    public String getAuditLogStore() {
        return this.auditLogStore;
    }

    public GenerateK8sAccessInfoRequest setAuditProject(String auditProject) {
        this.auditProject = auditProject;
        return this;
    }
    public String getAuditProject() {
        return this.auditProject;
    }

    public GenerateK8sAccessInfoRequest setAuditRegionId(String auditRegionId) {
        this.auditRegionId = auditRegionId;
        return this;
    }
    public String getAuditRegionId() {
        return this.auditRegionId;
    }

    public GenerateK8sAccessInfoRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public GenerateK8sAccessInfoRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public GenerateK8sAccessInfoRequest setCpuArch(String cpuArch) {
        this.cpuArch = cpuArch;
        return this;
    }
    public String getCpuArch() {
        return this.cpuArch;
    }

    public GenerateK8sAccessInfoRequest setDeploymentProfileCodes(java.util.List<String> deploymentProfileCodes) {
        this.deploymentProfileCodes = deploymentProfileCodes;
        return this;
    }
    public java.util.List<String> getDeploymentProfileCodes() {
        return this.deploymentProfileCodes;
    }

    public GenerateK8sAccessInfoRequest setExpireDate(Long expireDate) {
        this.expireDate = expireDate;
        return this;
    }
    public Long getExpireDate() {
        return this.expireDate;
    }

    public GenerateK8sAccessInfoRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public GenerateK8sAccessInfoRequest setInstallPolicyVersion(String installPolicyVersion) {
        this.installPolicyVersion = installPolicyVersion;
        return this;
    }
    public String getInstallPolicyVersion() {
        return this.installPolicyVersion;
    }

    public GenerateK8sAccessInfoRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
