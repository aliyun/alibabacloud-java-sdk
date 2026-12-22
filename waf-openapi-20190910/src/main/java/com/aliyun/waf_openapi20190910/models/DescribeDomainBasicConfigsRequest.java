// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainBasicConfigsRequest extends TeaModel {
    /**
     * <p>The access mode of the domain name. This parameter is used to query domain configurations that are added to WAF for protection by using the specified access mode. Valid values:</p>
     * <ul>
     * <li><strong>waf-cloud-dns</strong>: CNAME access.</li>
     * <li><strong>waf-cloud-native</strong>: transparent access.</li>
     * </ul>
     * <p>If you do not specify this parameter, all domain configurations are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cloud-dns</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <p>The origin server type. This parameter is used to query domain configurations that are added to WAF for protection in transparent access mode by using the specified origin server type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: ECS instance.</li>
     * <li><strong>1</strong>: CLB instance.</li>
     * <li><strong>2</strong>: ALB instance.</li>
     * </ul>
     * <p>If you do not specify this parameter, all domain configurations are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("CloudNativeProductId")
    public Integer cloudNativeProductId;

    /**
     * <p>The keyword of the domain name. This parameter is used to query domain configurations that contain the specified keyword.</p>
     * <p>If you do not specify this parameter, all domain configurations are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyundoc</p>
     */
    @NameInMap("DomainKey")
    public String domainKey;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-tl32ast****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page number for a paging query. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page for a paging query. Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the website domain belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeDomainBasicConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainBasicConfigsRequest self = new DescribeDomainBasicConfigsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDomainBasicConfigsRequest setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public DescribeDomainBasicConfigsRequest setCloudNativeProductId(Integer cloudNativeProductId) {
        this.cloudNativeProductId = cloudNativeProductId;
        return this;
    }
    public Integer getCloudNativeProductId() {
        return this.cloudNativeProductId;
    }

    public DescribeDomainBasicConfigsRequest setDomainKey(String domainKey) {
        this.domainKey = domainKey;
        return this;
    }
    public String getDomainKey() {
        return this.domainKey;
    }

    public DescribeDomainBasicConfigsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeDomainBasicConfigsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDomainBasicConfigsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDomainBasicConfigsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeDomainBasicConfigsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
