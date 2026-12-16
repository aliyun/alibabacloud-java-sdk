// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListRiskAttackSurfaceAssetsResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListRiskAttackSurfaceAssetsResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3956048F-9D73-5EDB-834B-4827BB48****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of risky assets. Each item represents an attack surface risk record where the cloud asset serves as the endpoint.</p>
     */
    @NameInMap("RiskAssets")
    public java.util.List<ListRiskAttackSurfaceAssetsResponseBodyRiskAssets> riskAssets;

    public static ListRiskAttackSurfaceAssetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListRiskAttackSurfaceAssetsResponseBody self = new ListRiskAttackSurfaceAssetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListRiskAttackSurfaceAssetsResponseBody setPageInfo(ListRiskAttackSurfaceAssetsResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListRiskAttackSurfaceAssetsResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListRiskAttackSurfaceAssetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListRiskAttackSurfaceAssetsResponseBody setRiskAssets(java.util.List<ListRiskAttackSurfaceAssetsResponseBodyRiskAssets> riskAssets) {
        this.riskAssets = riskAssets;
        return this;
    }
    public java.util.List<ListRiskAttackSurfaceAssetsResponseBodyRiskAssets> getRiskAssets() {
        return this.riskAssets;
    }

    public static class ListRiskAttackSurfaceAssetsResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries returned on the current page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number returned in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of risky assets that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListRiskAttackSurfaceAssetsResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListRiskAttackSurfaceAssetsResponseBodyPageInfo self = new ListRiskAttackSurfaceAssetsResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListRiskAttackSurfaceAssetsResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics extends TeaModel {
        /**
         * <p>The number of high-risk paths. A path is considered high-risk if its score is not lower than the high-risk threshold. The default threshold is 80 and can be configured on the server.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HighCnt")
        public Integer highCnt;

        /**
         * <p>The number of low-risk paths. A path is considered low-risk if its score is lower than the medium-risk threshold. The default threshold is 50 and can be configured on the server.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LowCnt")
        public Integer lowCnt;

        /**
         * <p>The number of medium-risk paths. A path is considered medium-risk if its score is not lower than the medium-risk threshold (default: 50) and lower than the high-risk threshold (default: 80). The thresholds can be configured on the server.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("MediumCnt")
        public Integer mediumCnt;

        public static ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics build(java.util.Map<String, ?> map) throws Exception {
            ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics self = new ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics();
            return TeaModel.build(map, self);
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics setHighCnt(Integer highCnt) {
            this.highCnt = highCnt;
            return this;
        }
        public Integer getHighCnt() {
            return this.highCnt;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics setLowCnt(Integer lowCnt) {
            this.lowCnt = lowCnt;
            return this;
        }
        public Integer getLowCnt() {
            return this.lowCnt;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics setMediumCnt(Integer mediumCnt) {
            this.mediumCnt = mediumCnt;
            return this;
        }
        public Integer getMediumCnt() {
            return this.mediumCnt;
        }

    }

    public static class ListRiskAttackSurfaceAssetsResponseBodyRiskAssets extends TeaModel {
        /**
         * <p>The asset subtype code of the cloud service asset. This parameter is interpreted together with AssetType. Known valid values:</p>
         * <ul>
         * <li>When AssetType is 0 (ECS): <strong>100</strong>.</li>
         * <li>When AssetType is 1 (Load balancing): <strong>0</strong> indicates CLB, <strong>1</strong> indicates ALB, and <strong>3</strong> indicates NLB.</li>
         * <li>When AssetType is 9 (VPC): <strong>0</strong> indicates NAT gateway, and <strong>1</strong> indicates EIP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The asset type code of the cloud service asset in the cloud asset platform coding system. This parameter, together with Vendor and AssetSubType, forms a triplet to locate the asset type. Known valid values:</p>
         * <ul>
         * <li><strong>0</strong>: ECS.</li>
         * <li><strong>1</strong>: Load balancing (CLB, ALB, or NLB).</li>
         * <li><strong>3</strong>: ApsaraDB RDS.</li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB.</li>
         * <li><strong>5</strong>: ApsaraDB for Redis.</li>
         * <li><strong>9</strong>: VPC (NAT gateway or EIP).</li>
         * <li><strong>12</strong>: CDN.</li>
         * <li><strong>13</strong>: Certificate.</li>
         * <li><strong>17</strong>: WAF.</li>
         * <li><strong>18</strong>: OSS.</li>
         * <li><strong>30</strong>: API Gateway.</li>
         * <li><strong>38</strong>: ECI.</li>
         * <li><strong>40</strong>: Function Compute.</li>
         * <li><strong>50</strong>: Domain name.</li>
         * <li><strong>53</strong>: PAI.</li>
         * <li><strong>71</strong>: ApsaraDB for Memcache.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The ID of the risky asset record. This ID can be used as the value for the id filter key in Criteria.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The instance ID of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1g6wxdwps7s9dz****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name. For ECS assets, the value is the machine name from the basic asset information in Security Center. For non-ECS assets, the value is the instance name from the cloud asset details. If the instance name cannot be obtained, the instance ID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>abc_centos7.2_005</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The public IP address of the server. This field is returned only for ECS assets. For non-ECS assets, this field is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>116.12.XX.XX</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address of the server. This field is returned only for ECS assets. For non-ECS assets, this field is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XX.XX</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The number of reachable attack paths that end at this asset. If the value is empty, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PathCnt")
        public Integer pathCnt;

        /**
         * <p>The statistics of risk levels for attack paths that end at this asset. The paths are counted in tiers based on path scores and thresholds.</p>
         */
        @NameInMap("PathStatistics")
        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics pathStatistics;

        /**
         * <p>The region ID of the asset.</p>
         * <blockquote>
         * <p>For the mappings between region IDs and region names, see <a href="https://help.aliyun.com/document_detail/40654.html">Regions and zones</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The list of asset risk tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<String> tags;

        /**
         * <p>The UUID of the asset. For ECS assets, the value is the UUID of the Security Center agent on the server. For non-ECS assets, the value is the cloud service instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dd803d9e-a337-4add-9c5b-7d503e08****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The vendor code of the cloud service asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Alibaba Cloud.</li>
         * <li><strong>3</strong>: Tencent Cloud.</li>
         * <li><strong>4</strong>: Huawei Cloud.</li>
         * <li><strong>5</strong>: Azure.</li>
         * <li><strong>7</strong>: AWS.</li>
         * <li><strong>14</strong>: Volcengine.</li>
         * <li><strong>16</strong>: GCP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListRiskAttackSurfaceAssetsResponseBodyRiskAssets build(java.util.Map<String, ?> map) throws Exception {
            ListRiskAttackSurfaceAssetsResponseBodyRiskAssets self = new ListRiskAttackSurfaceAssetsResponseBodyRiskAssets();
            return TeaModel.build(map, self);
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setPathCnt(Integer pathCnt) {
            this.pathCnt = pathCnt;
            return this;
        }
        public Integer getPathCnt() {
            return this.pathCnt;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setPathStatistics(ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics pathStatistics) {
            this.pathStatistics = pathStatistics;
            return this;
        }
        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssetsPathStatistics getPathStatistics() {
            return this.pathStatistics;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public ListRiskAttackSurfaceAssetsResponseBodyRiskAssets setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

}
