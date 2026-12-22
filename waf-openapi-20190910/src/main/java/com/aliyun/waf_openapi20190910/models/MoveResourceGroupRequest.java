// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class MoveResourceGroupRequest extends TeaModel {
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
     * <p>The ID of the resource group to which you want to move the WAF resource.</p>
     * <p>After you create a resource group in Resource Management, a unique identifier is generated for the resource group, which is the resource group ID (ResourceGroupId).</p>
     * <p>You can view all resource group IDs on the <strong>Resource Group</strong> page in the <a href="https://resourcemanager.console.aliyun.com/resource-groups">Resource Management console</a>, or call the <a href="https://help.aliyun.com/document_detail/158855.html">ListResourceGroups</a> operation provided by Resource Management to query all resource group IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-atstuj3rtop****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The ID of the WAF resource to move.</p>
     * <p>After you configure a Website Config for a domain name in WAF, the domain name represents a WAF resource. A WAF resource uses a resource ID (ResourceId) as its unique identity in Resource Management. The resource ID of a WAF resource is in the format of <code>&lt;InstanceId&gt;~&lt;Domain&gt;</code>:</p>
     * <ul>
     * <li><p><code>&lt;InstanceId&gt;</code> specifies the ID of the current WAF instance. You can invoke the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation in the WAF API to query the ID of the current WAF instance.</p>
     * </li>
     * <li><p><code>&lt;Domain&gt;</code> specifies the website domain name that is added to the WAF instance for protection. You can invoke the <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> operation in the WAF API to query all domain names added to the WAF instance for protection.</p>
     * </li>
     * <li><p><code>&lt;InstanceId&gt;</code> and <code>&lt;Domain&gt;</code> are connected by <code>~</code> to form the resource ID of the WAF domain name resource.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-09k1rd5****~<a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>The type of the WAF resource. Set the value to <strong>domain</strong>, which indicates that the WAF resource type is domain name only.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>domain</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    public static MoveResourceGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        MoveResourceGroupRequest self = new MoveResourceGroupRequest();
        return TeaModel.build(map, self);
    }

    public MoveResourceGroupRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public MoveResourceGroupRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public MoveResourceGroupRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public MoveResourceGroupRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

}
