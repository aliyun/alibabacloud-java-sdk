// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersShrinkRequest extends TeaModel {
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of usernames (EndUserId) for exact match.</p>
     */
    @NameInMap("EndUserIds")
    public java.util.List<String> endUserIds;

    /**
     * <p>The list of usernames (EndUserId) to exclude by exact match.</p>
     */
    @NameInMap("ExcludeEndUserIds")
    public java.util.List<String> excludeEndUserIds;

    /**
     * <p>Excludes convenience accounts that belong to the specified user group.</p>
     * 
     * <strong>example:</strong>
     * <p>ug-12341234****</p>
     */
    @NameInMap("ExcludeGroupId")
    public String excludeGroupId;

    /**
     * <p>The fuzzy search string. This parameter supports matching usernames (EndUserId) and email addresses (Email). Wildcards (*) are supported. For example, if you set this parameter to <code>a*m</code>, all results where the username or email address starts with <code>a</code> and ends with <code>m</code> are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>a*m</p>
     */
    @NameInMap("Filter")
    public String filter;

    /**
     * <p>The fuzzy match condition map for user information. This parameter supports matching usernames, nicknames, phone numbers, email addresses, remarks, and employee IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;nameFilter&quot;:&quot;alice&quot;}</p>
     */
    @NameInMap("FilterMap")
    public String filterMapShrink;

    /**
     * <p>Filters users based on the assignment relationship of specified resources. The mapping key is the resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;App&quot;:&quot;aig-example123456****&quot;}</p>
     */
    @NameInMap("FilterWithAssignedResource")
    public String filterWithAssignedResourceShrink;

    /**
     * <p>Filters users based on whether cloud resources are assigned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DesktopGroup&quot;:true}</p>
     */
    @NameInMap("FilterWithAssignedResources")
    public String filterWithAssignedResourcesShrink;

    /**
     * <p>The user group ID for exact match. Queries the list of accounts that belong to the specified user group.</p>
     * 
     * <strong>example:</strong>
     * <p>ug-12341234****</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>Specifies whether to query users in sub-organizations.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsQueryAllSubOrgs")
    public Boolean isQueryAllSubOrgs;

    /**
     * <p>The number of entries to return per page for paging.  </p>
     * <ul>
     * <li>Valid values: 1 to 500.  </li>
     * <li>Default value: 200.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Long maxResults;

    /**
     * <p>The pagination token for the next query. You do not need to specify this parameter for the first call. If the response does not contain all results, a non-empty NextToken is returned. You can use the returned NextToken in subsequent queries to retrieve the remaining results.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The organization ID for exact match. Queries the list of accounts that belong to the specified organization.</p>
     * 
     * <strong>example:</strong>
     * <p>org-4mdgc1cocc59z****</p>
     */
    @NameInMap("OrgId")
    public String orgId;

    /**
     * <p>The extended user information to query.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ResourcesCount&quot;:true}</p>
     */
    @NameInMap("ShowExtras")
    public String showExtrasShrink;

    @NameInMap("SolutionId")
    public String solutionId;

    /**
     * <p>The status.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static DescribeUsersShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersShrinkRequest self = new DescribeUsersShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUsersShrinkRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public DescribeUsersShrinkRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DescribeUsersShrinkRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public DescribeUsersShrinkRequest setExcludeEndUserIds(java.util.List<String> excludeEndUserIds) {
        this.excludeEndUserIds = excludeEndUserIds;
        return this;
    }
    public java.util.List<String> getExcludeEndUserIds() {
        return this.excludeEndUserIds;
    }

    public DescribeUsersShrinkRequest setExcludeGroupId(String excludeGroupId) {
        this.excludeGroupId = excludeGroupId;
        return this;
    }
    public String getExcludeGroupId() {
        return this.excludeGroupId;
    }

    public DescribeUsersShrinkRequest setFilter(String filter) {
        this.filter = filter;
        return this;
    }
    public String getFilter() {
        return this.filter;
    }

    public DescribeUsersShrinkRequest setFilterMapShrink(String filterMapShrink) {
        this.filterMapShrink = filterMapShrink;
        return this;
    }
    public String getFilterMapShrink() {
        return this.filterMapShrink;
    }

    public DescribeUsersShrinkRequest setFilterWithAssignedResourceShrink(String filterWithAssignedResourceShrink) {
        this.filterWithAssignedResourceShrink = filterWithAssignedResourceShrink;
        return this;
    }
    public String getFilterWithAssignedResourceShrink() {
        return this.filterWithAssignedResourceShrink;
    }

    public DescribeUsersShrinkRequest setFilterWithAssignedResourcesShrink(String filterWithAssignedResourcesShrink) {
        this.filterWithAssignedResourcesShrink = filterWithAssignedResourcesShrink;
        return this;
    }
    public String getFilterWithAssignedResourcesShrink() {
        return this.filterWithAssignedResourcesShrink;
    }

    public DescribeUsersShrinkRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeUsersShrinkRequest setIsQueryAllSubOrgs(Boolean isQueryAllSubOrgs) {
        this.isQueryAllSubOrgs = isQueryAllSubOrgs;
        return this;
    }
    public Boolean getIsQueryAllSubOrgs() {
        return this.isQueryAllSubOrgs;
    }

    public DescribeUsersShrinkRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public DescribeUsersShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeUsersShrinkRequest setOrgId(String orgId) {
        this.orgId = orgId;
        return this;
    }
    public String getOrgId() {
        return this.orgId;
    }

    public DescribeUsersShrinkRequest setShowExtrasShrink(String showExtrasShrink) {
        this.showExtrasShrink = showExtrasShrink;
        return this;
    }
    public String getShowExtrasShrink() {
        return this.showExtrasShrink;
    }

    public DescribeUsersShrinkRequest setSolutionId(String solutionId) {
        this.solutionId = solutionId;
        return this;
    }
    public String getSolutionId() {
        return this.solutionId;
    }

    public DescribeUsersShrinkRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
