// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeResourceGroupsRequest extends TeaModel {
    /**
     * <p>The agent subtype of the DesktopAgent resource group. Valid values: JVSClaw and HermesAgent.</p>
     * 
     * <strong>example:</strong>
     * <p>JVSClaw</p>
     */
    @NameInMap("AgentType")
    public String agentType;

    /**
     * <p>The cloud platform resource group IDs.</p>
     */
    @NameInMap("AliyunResourceGroupIds")
    public java.util.List<String> aliyunResourceGroupIds;

    /**
     * <p>The channel tag.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <blockquote>
     * <p>This parameter is not available for public use.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("NeedContainResourceGroupWithOfficeSite")
    public Long needContainResourceGroupWithOfficeSite;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <blockquote>
     * <p>Fixed value: AliyunConsole.</p>
     * <ul>
     * <li>For Wuying Workspace Enterprise Edition, always pass AliyunConsole. Other platforms are not currently available for public use.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>AliyunConsole</p>
     */
    @NameInMap("Platform")
    public String platform;

    /**
     * <p>The resource classification in the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>Default</p>
     */
    @NameInMap("ResourceClassification")
    public String resourceClassification;

    /**
     * <p>The list of resource group IDs.</p>
     */
    @NameInMap("ResourceGroupIds")
    public java.util.List<String> resourceGroupIds;

    /**
     * <p>The name of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>Department A resource group</p>
     */
    @NameInMap("ResourceGroupName")
    public String resourceGroupName;

    public static DescribeResourceGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeResourceGroupsRequest self = new DescribeResourceGroupsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeResourceGroupsRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public DescribeResourceGroupsRequest setAliyunResourceGroupIds(java.util.List<String> aliyunResourceGroupIds) {
        this.aliyunResourceGroupIds = aliyunResourceGroupIds;
        return this;
    }
    public java.util.List<String> getAliyunResourceGroupIds() {
        return this.aliyunResourceGroupIds;
    }

    public DescribeResourceGroupsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DescribeResourceGroupsRequest setNeedContainResourceGroupWithOfficeSite(Long needContainResourceGroupWithOfficeSite) {
        this.needContainResourceGroupWithOfficeSite = needContainResourceGroupWithOfficeSite;
        return this;
    }
    public Long getNeedContainResourceGroupWithOfficeSite() {
        return this.needContainResourceGroupWithOfficeSite;
    }

    public DescribeResourceGroupsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeResourceGroupsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeResourceGroupsRequest setPlatform(String platform) {
        this.platform = platform;
        return this;
    }
    public String getPlatform() {
        return this.platform;
    }

    public DescribeResourceGroupsRequest setResourceClassification(String resourceClassification) {
        this.resourceClassification = resourceClassification;
        return this;
    }
    public String getResourceClassification() {
        return this.resourceClassification;
    }

    public DescribeResourceGroupsRequest setResourceGroupIds(java.util.List<String> resourceGroupIds) {
        this.resourceGroupIds = resourceGroupIds;
        return this;
    }
    public java.util.List<String> getResourceGroupIds() {
        return this.resourceGroupIds;
    }

    public DescribeResourceGroupsRequest setResourceGroupName(String resourceGroupName) {
        this.resourceGroupName = resourceGroupName;
        return this;
    }
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

}
