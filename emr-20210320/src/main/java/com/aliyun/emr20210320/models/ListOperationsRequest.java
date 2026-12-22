// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListOperationsRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>C-C95F0A39D8FF****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1628589439114</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The maximum number of records to return in a single call. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that specifies the start position for the query. Leave this parameter empty to start from the beginning.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>170906468757****</p>
     */
    @NameInMap("OperateUserId")
    public String operateUserId;

    /**
     * <p>The list of operation IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;op-123231&quot;]</p>
     */
    @NameInMap("OperationIds")
    public java.util.List<String> operationIds;

    /**
     * <p>The operation status. Valid values:</p>
     * <ul>
     * <li>HUMAN_PROCESSING: Pending manual processing.</li>
     * <li>COMPLETED: Completed.</li>
     * <li>FAILED: Failed.</li>
     * <li>IN_PROGRESS: In progress.</li>
     * <li>RUNNING: Running.</li>
     * <li>TERMINATED: Terminated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>COMPLETED</p>
     */
    @NameInMap("OperationState")
    public String operationState;

    /**
     * <p>The list of operation statuses.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;COMPLETED&quot;]</p>
     */
    @NameInMap("OperationStates")
    public java.util.List<String> operationStates;

    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li>RELEASE_CLUSTER</li>
     * <li>CREATE_CLUSTER</li>
     * <li>DEPLOY_SERVICE_FOR_CREATE_CLUSTER</li>
     * <li>RESIZE_CLUSTER</li>
     * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP_GRACEFULLY</li>
     * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP</li>
     * <li>REPLACE_DISK</li>
     * <li>MODIFY_CLUSTER_SERVICE_CONFIG</li>
     * <li>CLUSTER_SERVICE_ACTION</li>
     * <li>REPLACE_DISK_FOR_ADMIN</li>
     * <li>RESTART_CLUSTER_HOST_GROUP</li>
     * <li>RESTART_CLUSTER_HOST</li>
     * <li>RESIZE_CLUSTER_DISK</li>
     * <li>RESIZE_HOST_DISK</li>
     * <li>CREATE_ORDER</li>
     * <li>QUERY_PRICE</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CREATE_CLUSTER</p>
     */
    @NameInMap("OperationType")
    public String operationType;

    /**
     * <p>The ID of the parent activity.</p>
     * 
     * <strong>example:</strong>
     * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
     */
    @NameInMap("ParentActivityId")
    public String parentActivityId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1628589439114</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The additional information about the activity status. For example, if a failed task exists, the value is EXIST_FAILED_TASK.</p>
     * 
     * <strong>example:</strong>
     * <p>EXIST_FAILED_TASK</p>
     */
    @NameInMap("StatusSummary")
    public String statusSummary;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<Tag> tags;

    /**
     * <p>The target resource type.</p>
     * 
     * <strong>example:</strong>
     * <p>cluster</p>
     */
    @NameInMap("TargetResourceType")
    public String targetResourceType;

    public static ListOperationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOperationsRequest self = new ListOperationsRequest();
        return TeaModel.build(map, self);
    }

    public ListOperationsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListOperationsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListOperationsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListOperationsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListOperationsRequest setOperateUserId(String operateUserId) {
        this.operateUserId = operateUserId;
        return this;
    }
    public String getOperateUserId() {
        return this.operateUserId;
    }

    public ListOperationsRequest setOperationIds(java.util.List<String> operationIds) {
        this.operationIds = operationIds;
        return this;
    }
    public java.util.List<String> getOperationIds() {
        return this.operationIds;
    }

    public ListOperationsRequest setOperationState(String operationState) {
        this.operationState = operationState;
        return this;
    }
    public String getOperationState() {
        return this.operationState;
    }

    public ListOperationsRequest setOperationStates(java.util.List<String> operationStates) {
        this.operationStates = operationStates;
        return this;
    }
    public java.util.List<String> getOperationStates() {
        return this.operationStates;
    }

    public ListOperationsRequest setOperationType(String operationType) {
        this.operationType = operationType;
        return this;
    }
    public String getOperationType() {
        return this.operationType;
    }

    public ListOperationsRequest setParentActivityId(String parentActivityId) {
        this.parentActivityId = parentActivityId;
        return this;
    }
    public String getParentActivityId() {
        return this.parentActivityId;
    }

    public ListOperationsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListOperationsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListOperationsRequest setStatusSummary(String statusSummary) {
        this.statusSummary = statusSummary;
        return this;
    }
    public String getStatusSummary() {
        return this.statusSummary;
    }

    public ListOperationsRequest setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public ListOperationsRequest setTargetResourceType(String targetResourceType) {
        this.targetResourceType = targetResourceType;
        return this;
    }
    public String getTargetResourceType() {
        return this.targetResourceType;
    }

}
