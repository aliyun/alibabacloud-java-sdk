// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCloudAssetCriteriaRequest extends TeaModel {
    /**
     * <p>The list of asset type information for cloud assets.</p>
     */
    @NameInMap("CloudAssetTypes")
    public java.util.List<GetCloudAssetCriteriaRequestCloudAssetTypes> cloudAssetTypes;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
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
     * <p>The fuzzy match value entered when querying cloud assets.</p>
     * 
     * <strong>example:</strong>
     * <p>testwww</p>
     */
    @NameInMap("Value")
    public String value;

    public static GetCloudAssetCriteriaRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCloudAssetCriteriaRequest self = new GetCloudAssetCriteriaRequest();
        return TeaModel.build(map, self);
    }

    public GetCloudAssetCriteriaRequest setCloudAssetTypes(java.util.List<GetCloudAssetCriteriaRequestCloudAssetTypes> cloudAssetTypes) {
        this.cloudAssetTypes = cloudAssetTypes;
        return this;
    }
    public java.util.List<GetCloudAssetCriteriaRequestCloudAssetTypes> getCloudAssetTypes() {
        return this.cloudAssetTypes;
    }

    public GetCloudAssetCriteriaRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetCloudAssetCriteriaRequest setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

    public static class GetCloudAssetCriteriaRequestCloudAssetTypes extends TeaModel {
        /**
         * <p>The subtype of the cloud service. The asset type and subtype. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: cloud server ECS <ul>
         * <li><strong>1</strong>: Disk (storage)</li>
         * <li><strong>2</strong>: Security group</li>
         * <li><strong>100</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>1</strong>: Server Load Balancer<ul>
         * <li><strong>0</strong>: Server Load Balancer</li>
         * <li><strong>1</strong>: Application Load Balancer</li>
         * </ul>
         * </li>
         * <li><strong>3</strong>: ApsaraDB RDS<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>5</strong>: Tair (Redis® OSS-Compatible)<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>6</strong>: Container Registry<ul>
         * <li><strong>1</strong>: Enterprise Edition</li>
         * <li><strong>2</strong>: Personal Edition</li>
         * </ul>
         * </li>
         * <li><strong>8</strong>: Container Service for Kubernetes (ACK)<ul>
         * <li><strong>0</strong>: Cluster</li>
         * </ul>
         * </li>
         * <li><strong>9</strong>: Virtual Private Cloud (VPC)<ul>
         * <li><strong>0</strong>: NAT gateway</li>
         * <li><strong>1</strong>: EIP</li>
         * <li><strong>2</strong>: VPN</li>
         * <li><strong>3</strong>: Flow log</li>
         * </ul>
         * </li>
         * <li><strong>11</strong>: ActionTrail<ul>
         * <li><strong>0</strong>: Trail</li>
         * </ul>
         * </li>
         * <li><strong>12</strong>: Alibaba Cloud CDN<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>13</strong>: Certificate Management Service<ul>
         * <li><strong>0</strong>: Certificate</li>
         * </ul>
         * </li>
         * <li><strong>14</strong>: Apsara DevOps<ul>
         * <li><strong>0</strong>: Organization</li>
         * </ul>
         * </li>
         * <li><strong>16</strong>: Anti-DDoS<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>17</strong>: Web Application Firewall (WAF)<ul>
         * <li><strong>0</strong>: Domain name</li>
         * </ul>
         * </li>
         * <li><strong>18</strong>: Object Storage Service (OSS)<ul>
         * <li><strong>0</strong>: Bucket</li>
         * </ul>
         * </li>
         * <li><strong>19</strong>: PolarDB<ul>
         * <li><strong>0</strong>: Cluster</li>
         * </ul>
         * </li>
         * <li><strong>20</strong>: ApsaraDB for PostgreSQL<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>21</strong>: Microservices Engine<ul>
         * <li><strong>0</strong>: Cluster</li>
         * </ul>
         * </li>
         * <li><strong>22</strong>: File Storage NAS<ul>
         * <li><strong>0</strong>: File system</li>
         * </ul>
         * </li>
         * <li><strong>23</strong>: Data Security Center (DSC)<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>24</strong>: Elastic IP Address (EIP)<ul>
         * <li><strong>0</strong>: Anycast EIP</li>
         * </ul>
         * </li>
         * <li><strong>25</strong>: Identity as a Service (IDaaS) EIAM<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>26</strong>: PolarDB-X<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>27</strong>: Elasticsearch<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: cloud server ECS</li>
         * <li><strong>1</strong>: Server Load Balancer</li>
         * <li><strong>3</strong>: ApsaraDB RDS</li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB</li>
         * <li><strong>5</strong>: Tair (Redis® OSS-Compatible)</li>
         * <li><strong>6</strong>: Container Registry</li>
         * <li><strong>8</strong>: Container Service for Kubernetes (ACK)</li>
         * <li><strong>9</strong>: Virtual Private Cloud (VPC)</li>
         * <li><strong>11</strong>: ActionTrail</li>
         * <li><strong>12</strong>: Alibaba Cloud CDN</li>
         * <li><strong>13</strong>: Certificate Management Service</li>
         * <li><strong>14</strong>: Apsara DevOps</li>
         * <li><strong>16</strong>: Anti-DDoS</li>
         * <li><strong>17</strong>: Web Application Firewall (WAF)</li>
         * <li><strong>18</strong>: Object Storage Service (OSS)</li>
         * <li><strong>19</strong>: PolarDB</li>
         * <li><strong>20</strong>: ApsaraDB for PostgreSQL</li>
         * <li><strong>21</strong>: Microservices Engine</li>
         * <li><strong>22</strong>: File Storage NAS</li>
         * <li><strong>23</strong>: Data Security Center (DSC)</li>
         * <li><strong>24</strong>: Elastic IP Address (EIP)</li>
         * <li><strong>25</strong>: Identity as a Service (IDaaS) EIAM</li>
         * <li><strong>26</strong>: PolarDB-X</li>
         * <li><strong>27</strong>: Elasticsearch</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        public static GetCloudAssetCriteriaRequestCloudAssetTypes build(java.util.Map<String, ?> map) throws Exception {
            GetCloudAssetCriteriaRequestCloudAssetTypes self = new GetCloudAssetCriteriaRequestCloudAssetTypes();
            return TeaModel.build(map, self);
        }

        public GetCloudAssetCriteriaRequestCloudAssetTypes setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public GetCloudAssetCriteriaRequestCloudAssetTypes setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

    }

}
