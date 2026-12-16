// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCreateWorkflowInstancesResultResponseBody extends TeaModel {
    /**
     * <p>The request ID. You can use this ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>22C97E95-F023-56B5-8852-B1A77A17XXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The workflow instance creation results.</p>
     */
    @NameInMap("Result")
    public GetCreateWorkflowInstancesResultResponseBodyResult result;

    public static GetCreateWorkflowInstancesResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCreateWorkflowInstancesResultResponseBody self = new GetCreateWorkflowInstancesResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCreateWorkflowInstancesResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCreateWorkflowInstancesResultResponseBody setResult(GetCreateWorkflowInstancesResultResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public GetCreateWorkflowInstancesResultResponseBodyResult getResult() {
        return this.result;
    }

    public static class GetCreateWorkflowInstancesResultResponseBodyResult extends TeaModel {
        /**
         * <p>The reason for the creation failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid Param xxx</p>
         */
        @NameInMap("FailureMessage")
        public String failureMessage;

        /**
         * <p>The creation status. Valid values:</p>
         * <ul>
         * <li>Creating: The creation is in progress.</li>
         * <li>Created: The creation succeeded.</li>
         * <li>CreateFailure: The creation failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Created</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The unified workflow instance IDs. The value of this field is the same for all task instances within a specific business date for a single trigger. This field is returned after the creation succeeds.</p>
         */
        @NameInMap("UnifiedWorkflowInstanceIds")
        public java.util.List<Long> unifiedWorkflowInstanceIds;

        /**
         * <p>The IDs of the successfully created workflow instances. You can pass an ID to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetWorkflowInstance">GetWorkflowInstance</a> to query the instance details.</p>
         */
        @NameInMap("WorkflowInstanceIds")
        public java.util.List<Long> workflowInstanceIds;

        /**
         * <p>The IDs of the task instances associated with the workflows. The IDs correspond to the values in <code>WorkflowInstanceIds</code> in sequence. This parameter is returned when the creation succeeds.</p>
         */
        @NameInMap("WorkflowTaskInstanceIds")
        public java.util.List<Long> workflowTaskInstanceIds;

        public static GetCreateWorkflowInstancesResultResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            GetCreateWorkflowInstancesResultResponseBodyResult self = new GetCreateWorkflowInstancesResultResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public GetCreateWorkflowInstancesResultResponseBodyResult setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public GetCreateWorkflowInstancesResultResponseBodyResult setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetCreateWorkflowInstancesResultResponseBodyResult setUnifiedWorkflowInstanceIds(java.util.List<Long> unifiedWorkflowInstanceIds) {
            this.unifiedWorkflowInstanceIds = unifiedWorkflowInstanceIds;
            return this;
        }
        public java.util.List<Long> getUnifiedWorkflowInstanceIds() {
            return this.unifiedWorkflowInstanceIds;
        }

        public GetCreateWorkflowInstancesResultResponseBodyResult setWorkflowInstanceIds(java.util.List<Long> workflowInstanceIds) {
            this.workflowInstanceIds = workflowInstanceIds;
            return this;
        }
        public java.util.List<Long> getWorkflowInstanceIds() {
            return this.workflowInstanceIds;
        }

        public GetCreateWorkflowInstancesResultResponseBodyResult setWorkflowTaskInstanceIds(java.util.List<Long> workflowTaskInstanceIds) {
            this.workflowTaskInstanceIds = workflowTaskInstanceIds;
            return this;
        }
        public java.util.List<Long> getWorkflowTaskInstanceIds() {
            return this.workflowTaskInstanceIds;
        }

    }

}
