// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAttackSurfacePathEventRequest extends TeaModel {
    /**
     * <p>The region ID of the asset. This parameter is actually required. If it is left empty, an invalid parameter error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("AssetRegionId")
    public String assetRegionId;

    /**
     * <p>The subtype encoding of the cloud service asset, which is interpreted together with AssetType. Valid values:</p>
     * <ul>
     * <li>When AssetType is <strong>0</strong> (ECS): <strong>100</strong>.</li>
     * <li>When AssetType is <strong>1</strong> (load balancing): <strong>0</strong> for CLB, <strong>1</strong> for ALB, and <strong>3</strong> for NLB.</li>
     * <li>When AssetType is <strong>9</strong> (VPC): <strong>0</strong> for NAT and <strong>1</strong> for EIP.
     * This parameter is required.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("AssetSubType")
    public Integer assetSubType;

    /**
     * <p>The asset type encoding of the cloud service asset in the cloud asset platform encoding system. This parameter forms a triplet with Vendor and AssetSubType to locate the asset type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: ECS.</li>
     * <li><strong>1</strong>: load balancing (CLB/ALB/NLB).</li>
     * <li><strong>3</strong>: ApsaraDB RDS.</li>
     * <li><strong>4</strong>: ApsaraDB for MongoDB.</li>
     * <li><strong>5</strong>: ApsaraDB for Redis.</li>
     * <li><strong>9</strong>: VPC (NAT/EIP).</li>
     * <li><strong>12</strong>: Alibaba Cloud CDN.</li>
     * <li><strong>13</strong>: Certificate.</li>
     * <li><strong>17</strong>: WAF.</li>
     * <li><strong>18</strong>: OSS.</li>
     * <li><strong>30</strong>: API Gateway.</li>
     * <li><strong>38</strong>: ECI.</li>
     * <li><strong>40</strong>: Function Compute.</li>
     * <li><strong>50</strong>: Domain name.</li>
     * <li><strong>53</strong>: PAI.</li>
     * <li><strong>71</strong>: ApsaraDB for Memcache.
     * This parameter is required and used together with Vendor, AssetSubType, region, and instance ID to locate the destination asset.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AssetType")
    public Integer assetType;

    /**
     * <p>The advanced filter conditions in JSON string format. The structure is {&quot;combinator&quot;:&quot;AND or OR&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;filter key&quot;,&quot;operator&quot;:&quot;operator&quot;,&quot;value&quot;:&quot;filter value&quot;}]}. The rules can be nested. Supported filter keys:</p>
     * <ul>
     * <li><strong>pathName</strong>: Fuzzy match by path name description.</li>
     * <li><strong>pathVerifyStatus</strong>: The path verification status. If the operator is <strong>NE</strong>, it means not equal to; otherwise, it means equal to. Valid values: <strong>NOT_TRIGGERED</strong> (verification not triggered), <strong>PROCESSING</strong> (verifying), <strong>COMPLETED</strong> (completed), <strong>FAILED</strong> (failed), and <strong>TIMEOUT</strong> (timed out).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;combinator&quot;:&quot;AND&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;pathVerifyStatus&quot;,&quot;operator&quot;:&quot;NE&quot;,&quot;value&quot;:&quot;NOT_TRIGGERED&quot;}]}</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The page number of the returned page. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The instance ID of the destination asset. This parameter is actually required. If it is left empty, an invalid parameter error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1g6wxdwps7s9dz****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The rendering language for the path name and path type descriptions. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return on each page during paging in a paged query. Default value: <strong>10</strong>. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The vendor code of the cloud service asset. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Alibaba Cloud.</li>
     * <li><strong>3</strong>: Tencent Cloud.</li>
     * <li><strong>4</strong>: Huawei Cloud.</li>
     * <li><strong>5</strong>: Azure.</li>
     * <li><strong>7</strong>: AWS.</li>
     * <li><strong>14</strong>: Volcengine.</li>
     * <li><strong>16</strong>: GCP.
     * This parameter is required and used to locate the destination asset of the path.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Vendor")
    public Integer vendor;

    public static ListAttackSurfacePathEventRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAttackSurfacePathEventRequest self = new ListAttackSurfacePathEventRequest();
        return TeaModel.build(map, self);
    }

    public ListAttackSurfacePathEventRequest setAssetRegionId(String assetRegionId) {
        this.assetRegionId = assetRegionId;
        return this;
    }
    public String getAssetRegionId() {
        return this.assetRegionId;
    }

    public ListAttackSurfacePathEventRequest setAssetSubType(Integer assetSubType) {
        this.assetSubType = assetSubType;
        return this;
    }
    public Integer getAssetSubType() {
        return this.assetSubType;
    }

    public ListAttackSurfacePathEventRequest setAssetType(Integer assetType) {
        this.assetType = assetType;
        return this;
    }
    public Integer getAssetType() {
        return this.assetType;
    }

    public ListAttackSurfacePathEventRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public ListAttackSurfacePathEventRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListAttackSurfacePathEventRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListAttackSurfacePathEventRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAttackSurfacePathEventRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAttackSurfacePathEventRequest setVendor(Integer vendor) {
        this.vendor = vendor;
        return this;
    }
    public Integer getVendor() {
        return this.vendor;
    }

}
