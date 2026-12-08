// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListProtectionPolicyApplicationsRequest extends TeaModel {
    /**
     * <p>The application status. Valid values:</p>
     * 
     * <strong>example:</strong>
     * <p>FAILED</p>
     */
    @NameInMap("ApplyStatus")
    public String applyStatus;

    /**
     * <p>The maximum number of records to return in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. If there is a next page, this field has a return value. If this parameter returns data, there is a next page. You can use the returned NextToken as a request parameter to retrieve the next page of data until the return value is Null, which indicates that all data has been retrieved.</p>
     * 
     * <strong>example:</strong>
     * <p>cae**********699</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The resource type. Valid values:</p>
     * 
     * <strong>example:</strong>
     * <p>ACS::ECS::Instance</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The type of the sub-protection policy.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS_AUTO_SNAPSHOT_POLICY</p>
     */
    @NameInMap("SubProtectionPolicyType")
    public String subProtectionPolicyType;

    /**
     * <p>The task ID. You can call DescribeTasks to query the task ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>t-0004d9ctt1ii********</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static ListProtectionPolicyApplicationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListProtectionPolicyApplicationsRequest self = new ListProtectionPolicyApplicationsRequest();
        return TeaModel.build(map, self);
    }

    public ListProtectionPolicyApplicationsRequest setApplyStatus(String applyStatus) {
        this.applyStatus = applyStatus;
        return this;
    }
    public String getApplyStatus() {
        return this.applyStatus;
    }

    public ListProtectionPolicyApplicationsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListProtectionPolicyApplicationsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListProtectionPolicyApplicationsRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public ListProtectionPolicyApplicationsRequest setSubProtectionPolicyType(String subProtectionPolicyType) {
        this.subProtectionPolicyType = subProtectionPolicyType;
        return this;
    }
    public String getSubProtectionPolicyType() {
        return this.subProtectionPolicyType;
    }

    public ListProtectionPolicyApplicationsRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
