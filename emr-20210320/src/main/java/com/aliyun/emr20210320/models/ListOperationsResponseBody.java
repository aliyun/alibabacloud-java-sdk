// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListOperationsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that indicates the position of the next read. An empty value indicates that all data has been read.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The list of operations.</p>
     */
    @NameInMap("Operations")
    public java.util.List<Operations> operations;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records that meet the conditions of the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListOperationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListOperationsResponseBody self = new ListOperationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListOperationsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListOperationsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListOperationsResponseBody setOperations(java.util.List<Operations> operations) {
        this.operations = operations;
        return this;
    }
    public java.util.List<Operations> getOperations() {
        return this.operations;
    }

    public ListOperationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListOperationsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class Operations extends TeaModel {
        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C-C95F0A39D8FF****</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The time consumed by the operation, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("CostTime")
        public Long costTime;

        /**
         * <p>The time when the operation was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>start</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The time when the operation ended. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The ID of the user who performed the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>170906468757****</p>
         */
        @NameInMap("OperateUserId")
        public String operateUserId;

        /**
         * <p>The cluster operation data.</p>
         */
        @NameInMap("OperationData")
        public OperationData operationData;

        /**
         * <p>The operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
         */
        @NameInMap("OperationId")
        public String operationId;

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
         * <p>The operation status. Valid values:</p>
         * <ul>
         * <li>HUMAN_PROCESSING</li>
         * <li>COMPLETED</li>
         * <li>FAILED</li>
         * <li>IN_PROGRESS</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("OperationStatus")
        @Deprecated
        public String operationStatus;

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
         * <p>The current progress of the operation in percentage. Valid values: 0 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The time when the operation started. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The reason for the failure.</p>
         */
        @NameInMap("StateChangeReason")
        public StateChangeReason stateChangeReason;

        /**
         * <p>The additional information about the operation status. For example, if a failed task exists, the value is EXIST_FAILED_TASK.</p>
         * 
         * <strong>example:</strong>
         * <p>EXIST_FAILED_TASK</p>
         */
        @NameInMap("StatusSummary")
        public String statusSummary;

        /**
         * <p>The list of supported operations.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;RETRY&quot;]</p>
         */
        @NameInMap("SupportActions")
        public java.util.List<String> supportActions;

        /**
         * <p>The resource instances.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;c-62096565bc9d****&quot;]</p>
         */
        @NameInMap("TargetResourceIds")
        public String targetResourceIds;

        /**
         * <p>The target resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster</p>
         */
        @NameInMap("TargetResourceType")
        public String targetResourceType;

        public static Operations build(java.util.Map<String, ?> map) throws Exception {
            Operations self = new Operations();
            return TeaModel.build(map, self);
        }

        public Operations setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public Operations setCostTime(Long costTime) {
            this.costTime = costTime;
            return this;
        }
        public Long getCostTime() {
            return this.costTime;
        }

        public Operations setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public Operations setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public Operations setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public Operations setOperateUserId(String operateUserId) {
            this.operateUserId = operateUserId;
            return this;
        }
        public String getOperateUserId() {
            return this.operateUserId;
        }

        public Operations setOperationData(OperationData operationData) {
            this.operationData = operationData;
            return this;
        }
        public OperationData getOperationData() {
            return this.operationData;
        }

        public Operations setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public Operations setOperationState(String operationState) {
            this.operationState = operationState;
            return this;
        }
        public String getOperationState() {
            return this.operationState;
        }

        @Deprecated
        public Operations setOperationStatus(String operationStatus) {
            this.operationStatus = operationStatus;
            return this;
        }
        public String getOperationStatus() {
            return this.operationStatus;
        }

        public Operations setOperationType(String operationType) {
            this.operationType = operationType;
            return this;
        }
        public String getOperationType() {
            return this.operationType;
        }

        public Operations setParentActivityId(String parentActivityId) {
            this.parentActivityId = parentActivityId;
            return this;
        }
        public String getParentActivityId() {
            return this.parentActivityId;
        }

        public Operations setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public Operations setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public Operations setStateChangeReason(StateChangeReason stateChangeReason) {
            this.stateChangeReason = stateChangeReason;
            return this;
        }
        public StateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        public Operations setStatusSummary(String statusSummary) {
            this.statusSummary = statusSummary;
            return this;
        }
        public String getStatusSummary() {
            return this.statusSummary;
        }

        public Operations setSupportActions(java.util.List<String> supportActions) {
            this.supportActions = supportActions;
            return this;
        }
        public java.util.List<String> getSupportActions() {
            return this.supportActions;
        }

        public Operations setTargetResourceIds(String targetResourceIds) {
            this.targetResourceIds = targetResourceIds;
            return this;
        }
        public String getTargetResourceIds() {
            return this.targetResourceIds;
        }

        public Operations setTargetResourceType(String targetResourceType) {
            this.targetResourceType = targetResourceType;
            return this;
        }
        public String getTargetResourceType() {
            return this.targetResourceType;
        }

    }

}
