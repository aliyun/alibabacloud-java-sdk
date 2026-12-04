// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221.models;

import com.aliyun.tea.*;

public class DescribeInstancesRequest extends TeaModel {
    /**
     * <p>The list of sold instance IDs. This parameter is used to specify the instances for the current operation.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The maximum number of entries to return per query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the paged query. Leave this parameter empty for the first query. For subsequent queries, pass the NextToken value returned in the previous response as is. Do not construct or decode the value.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAV3MpHK1AP0pfERHZN5pu6k=</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>Specifies whether to query only instances that are not associated with a business resource ID. Valid values:</p>
     * <ul>
     * <li>true: Queries only unassociated instances.</li>
     * <li>false or not specified: Does not filter by this condition.</li>
     * </ul>
     */
    @NameInMap("NoResourceId")
    public Boolean noResourceId;

    /**
     * <p>The list of instance property names for filtering.</p>
     */
    @NameInMap("PropertyKeyList")
    public java.util.List<String> propertyKeyList;

    /**
     * <p>The list of associated business resource IDs.</p>
     */
    @NameInMap("ResourceIds")
    public java.util.List<String> resourceIds;

    /**
     * <p>The resource type. For example, CorePackage indicates a core-hour package. The value must be the same as the resource type of the target instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CreditPackage</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The list of instance statuses for filtering. Valid values: NORMAL, DELETED, PENDING, EXPIRED, and ARCHIVED. ARCHIVED indicates the historical archived status.</p>
     */
    @NameInMap("StateList")
    public java.util.List<String> stateList;

    public static DescribeInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstancesRequest self = new DescribeInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInstancesRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public DescribeInstancesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeInstancesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeInstancesRequest setNoResourceId(Boolean noResourceId) {
        this.noResourceId = noResourceId;
        return this;
    }
    public Boolean getNoResourceId() {
        return this.noResourceId;
    }

    public DescribeInstancesRequest setPropertyKeyList(java.util.List<String> propertyKeyList) {
        this.propertyKeyList = propertyKeyList;
        return this;
    }
    public java.util.List<String> getPropertyKeyList() {
        return this.propertyKeyList;
    }

    public DescribeInstancesRequest setResourceIds(java.util.List<String> resourceIds) {
        this.resourceIds = resourceIds;
        return this;
    }
    public java.util.List<String> getResourceIds() {
        return this.resourceIds;
    }

    public DescribeInstancesRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public DescribeInstancesRequest setStateList(java.util.List<String> stateList) {
        this.stateList = stateList;
        return this;
    }
    public java.util.List<String> getStateList() {
        return this.stateList;
    }

}
