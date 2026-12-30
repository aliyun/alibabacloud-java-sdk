// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class GetWorkspaceOperationResponseBody extends TeaModel {
    /**
     * <p>The workspace operation details.</p>
     */
    @NameInMap("operation")
    public GetWorkspaceOperationResponseBodyOperation operation;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetWorkspaceOperationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceOperationResponseBody self = new GetWorkspaceOperationResponseBody();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceOperationResponseBody setOperation(GetWorkspaceOperationResponseBodyOperation operation) {
        this.operation = operation;
        return this;
    }
    public GetWorkspaceOperationResponseBodyOperation getOperation() {
        return this.operation;
    }

    public GetWorkspaceOperationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetWorkspaceOperationResponseBodyOperationStateChangeReason extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE_EXHAUSTED</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>cu is out of range</p>
         */
        @NameInMap("message")
        public String message;

        public static GetWorkspaceOperationResponseBodyOperationStateChangeReason build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceOperationResponseBodyOperationStateChangeReason self = new GetWorkspaceOperationResponseBodyOperationStateChangeReason();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceOperationResponseBodyOperationStateChangeReason setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceOperationResponseBodyOperationStateChangeReason setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class GetWorkspaceOperationResponseBodyOperation extends TeaModel {
        /**
         * <p>The description of the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>for create workspace</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The end time of the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1689055247375</p>
         */
        @NameInMap("endTime")
        public Long endTime;

        /**
         * <p>The failure reason.</p>
         * 
         * <strong>example:</strong>
         * <p>cu is out of range</p>
         */
        @NameInMap("failReason")
        public String failReason;

        /**
         * <p>The operation details.</p>
         * 
         * <strong>example:</strong>
         * <p>others</p>
         */
        @NameInMap("operationData")
        public String operationData;

        /**
         * <p>The operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>op-******</p>
         */
        @NameInMap("operationId")
        public String operationId;

        /**
         * <p>The operation type.</p>
         * 
         * <strong>example:</strong>
         * <p>create_workspace</p>
         */
        @NameInMap("operationType")
        public String operationType;

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        /**
         * <p>The start time of the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1689055247375</p>
         */
        @NameInMap("startTime")
        public Long startTime;

        /**
         * <p>The reason for the status change.</p>
         */
        @NameInMap("stateChangeReason")
        public GetWorkspaceOperationResponseBodyOperationStateChangeReason stateChangeReason;

        /**
         * <p>The status of the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>w-******</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetWorkspaceOperationResponseBodyOperation build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceOperationResponseBodyOperation self = new GetWorkspaceOperationResponseBodyOperation();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceOperationResponseBodyOperation setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetWorkspaceOperationResponseBodyOperation setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public GetWorkspaceOperationResponseBodyOperation setFailReason(String failReason) {
            this.failReason = failReason;
            return this;
        }
        public String getFailReason() {
            return this.failReason;
        }

        public GetWorkspaceOperationResponseBodyOperation setOperationData(String operationData) {
            this.operationData = operationData;
            return this;
        }
        public String getOperationData() {
            return this.operationData;
        }

        public GetWorkspaceOperationResponseBodyOperation setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public GetWorkspaceOperationResponseBodyOperation setOperationType(String operationType) {
            this.operationType = operationType;
            return this;
        }
        public String getOperationType() {
            return this.operationType;
        }

        public GetWorkspaceOperationResponseBodyOperation setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetWorkspaceOperationResponseBodyOperation setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public GetWorkspaceOperationResponseBodyOperation setStateChangeReason(GetWorkspaceOperationResponseBodyOperationStateChangeReason stateChangeReason) {
            this.stateChangeReason = stateChangeReason;
            return this;
        }
        public GetWorkspaceOperationResponseBodyOperationStateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        public GetWorkspaceOperationResponseBodyOperation setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetWorkspaceOperationResponseBodyOperation setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
