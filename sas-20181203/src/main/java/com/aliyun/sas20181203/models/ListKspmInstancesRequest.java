// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListKspmInstancesRequest extends TeaModel {
    /**
     * <p>The list of asset type information for Kubernetes assets.</p>
     */
    @NameInMap("CloudAssetTypes")
    public java.util.List<ListKspmInstancesRequestCloudAssetTypes> cloudAssetTypes;

    /**
     * <p>Sets the conditions for searching assets. This parameter is in JSON format and is case-sensitive. It includes the following fields:</p>
     * <ul>
     * <li><strong>name</strong>: the search field.</li>
     * <li><strong>value</strong>: the value of the search field.</li>
     * <li><strong>logicalExp</strong>: the logical relationship between multiple search conditions. Valid values:<ul>
     * <li><strong>OR</strong>: The conditions are connected by the OR operator.</li>
     * <li><strong>AND</strong>: The conditions are connected by the AND operator.<blockquote>
     * <p>You can search for assets by region, instance name, instance ID, alert status, risk status, and tag.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;vulStatus&quot;,&quot;value&quot;:&quot;YES&quot;,&quot;logicalExp&quot;:&quot;AND&quot;}]</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The page number of the page to return. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Sets the logical relationship between multiple search conditions. Valid values:</p>
     * <ul>
     * <li><strong>OR</strong>: The conditions are connected by the OR operator.</li>
     * <li><strong>AND</strong>: The conditions are connected by the AND operator.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OR</p>
     */
    @NameInMap("LogicalExp")
    public String logicalExp;

    /**
     * <p>The maximum number of entries to return on each page for paging in a paged query. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the region where the instance resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the member accounts of the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListKspmInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListKspmInstancesRequest self = new ListKspmInstancesRequest();
        return TeaModel.build(map, self);
    }

    public ListKspmInstancesRequest setCloudAssetTypes(java.util.List<ListKspmInstancesRequestCloudAssetTypes> cloudAssetTypes) {
        this.cloudAssetTypes = cloudAssetTypes;
        return this;
    }
    public java.util.List<ListKspmInstancesRequestCloudAssetTypes> getCloudAssetTypes() {
        return this.cloudAssetTypes;
    }

    public ListKspmInstancesRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public ListKspmInstancesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListKspmInstancesRequest setLogicalExp(String logicalExp) {
        this.logicalExp = logicalExp;
        return this;
    }
    public String getLogicalExp() {
        return this.logicalExp;
    }

    public ListKspmInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListKspmInstancesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListKspmInstancesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class ListKspmInstancesRequestCloudAssetTypes extends TeaModel {
        /**
         * <p>The subtype of the asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Workload<ul>
         * <li><strong>0</strong>: Pod</li>
         * <li><strong>1</strong>: DaemonSet</li>
         * <li><strong>2</strong>: StatefulSet</li>
         * </ul>
         * </li>
         * <li><strong>1</strong>: Service<ul>
         * <li><strong>0</strong>: Service</li>
         * </ul>
         * </li>
         * <li><strong>2</strong>: Namespace<ul>
         * <li><strong>0</strong>: Namespace</li>
         * </ul>
         * </li>
         * <li><strong>3</strong>: Authorization<ul>
         * <li><strong>0</strong>: Role</li>
         * <li><strong>1</strong>: ClusterRole</li>
         * <li><strong>2</strong>: ClusterRoleBinding</li>
         * <li><strong>3</strong>: RoleBinding</li>
         * <li><strong>4</strong>: ServiceAccount</li>
         * </ul>
         * </li>
         * <li><strong>4</strong>: Storage<ul>
         * <li><strong>0</strong>: PersistentVolume</li>
         * <li><strong>1</strong>: PersistentVolumeClaim</li>
         * <li><strong>2</strong>: StorageClass</li>
         * </ul>
         * </li>
         * <li><strong>5</strong>: Container<ul>
         * <li><strong>0</strong>: Image</li>
         * </ul>
         * </li>
         * <li><strong>6</strong>: Network<ul>
         * <li><strong>0</strong>: Route</li>
         * <li><strong>0</strong>: Ingress</li>
         * </ul>
         * </li>
         * <li><strong>7</strong>: Configuration<ul>
         * <li><strong>0</strong>: ConfigMap</li>
         * </ul>
         * </li>
         * <li><strong>8</strong>: Policies<ul>
         * <li><strong>0</strong>: LimitRanges</li>
         * <li><strong>1</strong>: ResourceQuota</li>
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
         * <p>The type of the asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Workload</li>
         * <li><strong>1</strong>: Service</li>
         * <li><strong>2</strong>: Namespace</li>
         * <li><strong>3</strong>: Authorization</li>
         * <li><strong>4</strong>: Storage</li>
         * <li><strong>5</strong>: Container</li>
         * <li><strong>6</strong>: Network</li>
         * <li><strong>7</strong>: Configuration</li>
         * <li><strong>8</strong>: Policies</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The vendor of the asset. Set the value to <strong>200</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListKspmInstancesRequestCloudAssetTypes build(java.util.Map<String, ?> map) throws Exception {
            ListKspmInstancesRequestCloudAssetTypes self = new ListKspmInstancesRequestCloudAssetTypes();
            return TeaModel.build(map, self);
        }

        public ListKspmInstancesRequestCloudAssetTypes setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListKspmInstancesRequestCloudAssetTypes setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListKspmInstancesRequestCloudAssetTypes setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

}
