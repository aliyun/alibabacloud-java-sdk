// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCloudAssetSchemasRequest extends TeaModel {
    /**
     * <p>Specifies whether to filter properties that can be associated with other assets.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AssociatedDataOnly")
    public Boolean associatedDataOnly;

    /**
     * <p>The list of asset type information for cloud assets.</p>
     */
    @NameInMap("CloudAssetTypes")
    public java.util.List<ListCloudAssetSchemasRequestCloudAssetTypes> cloudAssetTypes;

    /**
     * <p>The page number of the current page in paging queries. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The list of asset data names.</p>
     */
    @NameInMap("DataNames")
    public java.util.List<String> dataNames;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of whitelist rules to display on each page in paging queries. Default value: <strong>10</strong>, which indicates that 10 whitelist rules are displayed on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListCloudAssetSchemasRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCloudAssetSchemasRequest self = new ListCloudAssetSchemasRequest();
        return TeaModel.build(map, self);
    }

    public ListCloudAssetSchemasRequest setAssociatedDataOnly(Boolean associatedDataOnly) {
        this.associatedDataOnly = associatedDataOnly;
        return this;
    }
    public Boolean getAssociatedDataOnly() {
        return this.associatedDataOnly;
    }

    public ListCloudAssetSchemasRequest setCloudAssetTypes(java.util.List<ListCloudAssetSchemasRequestCloudAssetTypes> cloudAssetTypes) {
        this.cloudAssetTypes = cloudAssetTypes;
        return this;
    }
    public java.util.List<ListCloudAssetSchemasRequestCloudAssetTypes> getCloudAssetTypes() {
        return this.cloudAssetTypes;
    }

    public ListCloudAssetSchemasRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListCloudAssetSchemasRequest setDataNames(java.util.List<String> dataNames) {
        this.dataNames = dataNames;
        return this;
    }
    public java.util.List<String> getDataNames() {
        return this.dataNames;
    }

    public ListCloudAssetSchemasRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListCloudAssetSchemasRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCloudAssetSchemasRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class ListCloudAssetSchemasRequestCloudAssetTypes extends TeaModel {
        /**
         * <p>The subtype of the cloud service asset. Format: Asset type - subtype. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: ECS server <ul>
         * <li><strong>1</strong>: Cloud disk</li>
         * <li><strong>2</strong>: Security group</li>
         * <li><strong>100</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>1</strong>: load balancing<ul>
         * <li><strong>0</strong>: load balancing</li>
         * <li><strong>1</strong>: Application Load Balancer (ALB)</li>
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
         * <li><strong>5</strong>: ApsaraDB Tair (Redis OSS-Compatible)<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>6</strong>: Container Registry<ul>
         * <li><strong>1</strong>: Enterprise Edition</li>
         * <li><strong>2</strong>: Personal Edition</li>
         * </ul>
         * </li>
         * <li><strong>8</strong>: Container Service for Kubernetes<ul>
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
         * <li><strong>14</strong>: Yunxiao<ul>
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
         * <li><strong>23</strong>: Data Security Center<ul>
         * <li><strong>0</strong>: Instance</li>
         * </ul>
         * </li>
         * <li><strong>24</strong>: Elastic IP Address (EIP)<ul>
         * <li><strong>0</strong>: Anycast EIP</li>
         * </ul>
         * </li>
         * <li><strong>25</strong>: EIAM<ul>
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
         * <p>0</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The asset type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: ECS server</li>
         * <li><strong>1</strong>: load balancing</li>
         * <li><strong>3</strong>: ApsaraDB RDS</li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB</li>
         * <li><strong>5</strong>: ApsaraDB Tair (Redis OSS-Compatible)</li>
         * <li><strong>6</strong>: Container Registry</li>
         * <li><strong>8</strong>: Container Service for Kubernetes</li>
         * <li><strong>9</strong>: Virtual Private Cloud (VPC)</li>
         * <li><strong>11</strong>: ActionTrail</li>
         * <li><strong>12</strong>: Alibaba Cloud CDN</li>
         * <li><strong>13</strong>: Certificate Management Service</li>
         * <li><strong>14</strong>: Yunxiao</li>
         * <li><strong>16</strong>: Anti-DDoS</li>
         * <li><strong>17</strong>: Web Application Firewall (WAF)</li>
         * <li><strong>18</strong>: Object Storage Service (OSS)</li>
         * <li><strong>19</strong>: PolarDB</li>
         * <li><strong>20</strong>: ApsaraDB for PostgreSQL</li>
         * <li><strong>21</strong>: Microservices Engine</li>
         * <li><strong>22</strong>: File Storage NAS</li>
         * <li><strong>23</strong>: Data Security Center</li>
         * <li><strong>24</strong>: Elastic IP Address (EIP)</li>
         * <li><strong>25</strong>: EIAM</li>
         * <li><strong>26</strong>: PolarDB-X</li>
         * <li><strong>27</strong>: Elasticsearch</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The server vendor. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Alibaba Cloud</li>
         * <li><strong>1</strong>: Off-cloud asset</li>
         * <li><strong>2</strong>: IDC asset</li>
         * <li><strong>3</strong>, <strong>4</strong>, <strong>5</strong>, <strong>7</strong>: Other cloud assets</li>
         * <li><strong>8</strong>: Lightweight asset</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListCloudAssetSchemasRequestCloudAssetTypes build(java.util.Map<String, ?> map) throws Exception {
            ListCloudAssetSchemasRequestCloudAssetTypes self = new ListCloudAssetSchemasRequestCloudAssetTypes();
            return TeaModel.build(map, self);
        }

        public ListCloudAssetSchemasRequestCloudAssetTypes setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListCloudAssetSchemasRequestCloudAssetTypes setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListCloudAssetSchemasRequestCloudAssetTypes setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

}
