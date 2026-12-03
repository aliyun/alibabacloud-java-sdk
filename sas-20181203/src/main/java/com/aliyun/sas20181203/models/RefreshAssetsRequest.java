// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class RefreshAssetsRequest extends TeaModel {
    /**
     * <p>The asset type for synchronization. Default value: <strong>ecs</strong>. Valid values:</p>
     * <ul>
     * <li><strong>cloud_product</strong>: Cloud service</li>
     * <li><strong>ecs</strong>: Server</li>
     * <li><strong>container_image</strong>: Container image</li>
     * <li><strong>cloud_k8s</strong>: Multi-cloud Kubernetes clusters and nodes. If you specify this value, you must also specify Vendor and ClientToken. The API only accepts asynchronous tasks. You can call the GetCloudK8sSyncTask operation to query the result.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cloud_product</p>
     */
    @NameInMap("AssetType")
    public String assetType;

    /**
     * <p>The IDs of the authorization records. You can specify up to 1,000 IDs. This parameter is only used when AssetType is set to cloud_k8s. If you do not specify this parameter or specify an empty array, all available authorizations for the specified cloud provider under the current tenant are selected.</p>
     */
    @NameInMap("AuthIds")
    public java.util.List<Long> authIds;

    /**
     * <p>The idempotency key that is 1 to 128 characters in length. This parameter is required when AssetType is set to cloud_k8s. For other asset types, this parameter is optional and validated by the backend based on specific conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud-k8s-sync-example-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The subtype of the cloud service.</p>
     * <blockquote>
     * <p>For more information about valid values, see the following list.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("CloudAssetSubType")
    public Integer cloudAssetSubType;

    /**
     * <p>The type of the cloud service. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Elastic Compute Service (ECS) server</li>
     * <li><strong>1</strong>: Server Load Balancer (SLB)</li>
     * <li><strong>3</strong>: ApsaraDB RDS</li>
     * <li><strong>4</strong>: ApsaraDB for MongoDB</li>
     * <li><strong>5</strong>: Tair (Redis® OSS-Compatible)</li>
     * <li><strong>6</strong>: Container Registry</li>
     * <li><strong>8</strong>: Container Service for Kubernetes (ACK)</li>
     * <li><strong>9</strong>: Virtual Private Cloud (VPC)</li>
     * <li><strong>11</strong>: ActionTrail</li>
     * <li><strong>12</strong>: Content Delivery Network (CDN)</li>
     * <li><strong>13</strong>: SSL Certificates Service</li>
     * <li><strong>14</strong>: Apsara DevOps</li>
     * <li><strong>15</strong>: Resource Access Management (RAM)</li>
     * <li><strong>16</strong>: Anti-DDoS</li>
     * <li><strong>17</strong>: Web Application Firewall (WAF)</li>
     * <li><strong>18</strong>: Object Storage Service (OSS)</li>
     * <li><strong>19</strong>: PolarDB</li>
     * <li><strong>20</strong>: ApsaraDB RDS for PostgreSQL</li>
     * <li><strong>21</strong>: Microservices Engine (MSE)</li>
     * <li><strong>22</strong>: Apsara File Storage NAS</li>
     * <li><strong>23</strong>: Data Security Center (DSC)</li>
     * <li><strong>24</strong>: Elastic IP Address (EIP)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("CloudAssetType")
    public Integer cloudAssetType;

    /**
     * <p>The locators of the cloud provider clusters. You can specify up to 1,000 locators. This parameter is only used when AssetType is set to cloud_k8s. If you do not specify this parameter or specify an empty array, it indicates full coverage of the region.</p>
     */
    @NameInMap("ClusterIds")
    public java.util.List<String> clusterIds;

    /**
     * <p>The ID of the Alibaba Cloud account that is one of the resource directory member accounts.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The regions of the cloud provider. You can specify up to 1,000 regions. This parameter is only used when AssetType is set to cloud_k8s. If you do not specify this parameter or specify an empty array, the regions are expanded by using the region API.</p>
     */
    @NameInMap("ScopeIds")
    public java.util.List<String> scopeIds;

    /**
     * <p>The cloud provider of the server. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Alibaba Cloud assets</li>
     * <li><strong>1</strong>: Assets outside Alibaba Cloud</li>
     * <li><strong>2</strong>: IDC assets</li>
     * <li><strong>3</strong>, <strong>4</strong>, <strong>5</strong>, and <strong>7</strong>: Assets on other cloud platforms</li>
     * <li><strong>8</strong>: Simple Application Server assets</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Vendor")
    public Integer vendor;

    public static RefreshAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshAssetsRequest self = new RefreshAssetsRequest();
        return TeaModel.build(map, self);
    }

    public RefreshAssetsRequest setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public RefreshAssetsRequest setAuthIds(java.util.List<Long> authIds) {
        this.authIds = authIds;
        return this;
    }
    public java.util.List<Long> getAuthIds() {
        return this.authIds;
    }

    public RefreshAssetsRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RefreshAssetsRequest setCloudAssetSubType(Integer cloudAssetSubType) {
        this.cloudAssetSubType = cloudAssetSubType;
        return this;
    }
    public Integer getCloudAssetSubType() {
        return this.cloudAssetSubType;
    }

    public RefreshAssetsRequest setCloudAssetType(Integer cloudAssetType) {
        this.cloudAssetType = cloudAssetType;
        return this;
    }
    public Integer getCloudAssetType() {
        return this.cloudAssetType;
    }

    public RefreshAssetsRequest setClusterIds(java.util.List<String> clusterIds) {
        this.clusterIds = clusterIds;
        return this;
    }
    public java.util.List<String> getClusterIds() {
        return this.clusterIds;
    }

    public RefreshAssetsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public RefreshAssetsRequest setScopeIds(java.util.List<String> scopeIds) {
        this.scopeIds = scopeIds;
        return this;
    }
    public java.util.List<String> getScopeIds() {
        return this.scopeIds;
    }

    public RefreshAssetsRequest setVendor(Integer vendor) {
        this.vendor = vendor;
        return this;
    }
    public Integer getVendor() {
        return this.vendor;
    }

}
