// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListEmbodiedOperatorTasksResponseBody extends TeaModel {
    /**
     * <p>The list of task summaries that match the filter conditions for the current tenant. For specific fields, refer to the additional response parameter descriptions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TaskId&quot;:&quot;opt_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;qc-demo-task&quot;,&quot;OperatorId&quot;:&quot;embodied_precheck_mc&quot;,&quot;ResolvedVersion&quot;:&quot;v1.0.0&quot;,&quot;State&quot;:&quot;succeeded&quot;,&quot;CancelRequested&quot;:false,&quot;CreatedAt&quot;:1797590000000,&quot;UpdatedAt&quot;:1797590120000,&quot;ResultStatus&quot;:&quot;available&quot;,&quot;ErrorCode&quot;:null}]</p>
     */
    @NameInMap("Items")
    public java.util.List<ListEmbodiedOperatorTasksResponseBodyItems> items;

    /**
     * <p>The actual page size used for the current page. Valid values: <code>1</code> to <code>100</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. The value is <code>null</code> if the current page is the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the operation is successful. A value of <code>true</code> indicates success. If the operation fails, an error response is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListEmbodiedOperatorTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEmbodiedOperatorTasksResponseBody self = new ListEmbodiedOperatorTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEmbodiedOperatorTasksResponseBody setItems(java.util.List<ListEmbodiedOperatorTasksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListEmbodiedOperatorTasksResponseBodyItems> getItems() {
        return this.items;
    }

    public ListEmbodiedOperatorTasksResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEmbodiedOperatorTasksResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEmbodiedOperatorTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEmbodiedOperatorTasksResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListEmbodiedOperatorTasksResponseBodyItems extends TeaModel {
        /**
         * <p>Indicates whether a cancellation request has been accepted. A value of <code>true</code> does not mean that the remote execution has stopped.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CancelRequested")
        public Boolean cancelRequested;

        /**
         * <p>The acceptance time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1797590000000</p>
         */
        @NameInMap("CreatedAt")
        public Long createdAt;

        /**
         * <p>The public error code for the task failure reason. The value is <code>null</code> if no task error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>TaskTimeout</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The display name of the task. If Name is not specified during creation, TaskId is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>qc-demo-task</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The unique identifier of the operator used by the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>embodied_precheck_mc</p>
         */
        @NameInMap("OperatorId")
        public String operatorId;

        /**
         * <p>The operator version fixed at the time of acceptance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        @NameInMap("ResolvedVersion")
        public String resolvedVersion;

        /**
         * <p>The readiness status of the artifact, which is independent of the execution status. Valid values: <code>pending</code> (waiting for results), <code>available</code> (readable), <code>unavailable</code> (no available artifacts), and <code>failed</code> (archiving failed).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>available</p>
         */
        @NameInMap("ResultStatus")
        public String resultStatus;

        /**
         * <p>The execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The last update time of the task status. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1797590120000</p>
         */
        @NameInMap("UpdatedAt")
        public Long updatedAt;

        public static ListEmbodiedOperatorTasksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListEmbodiedOperatorTasksResponseBodyItems self = new ListEmbodiedOperatorTasksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setCancelRequested(Boolean cancelRequested) {
            this.cancelRequested = cancelRequested;
            return this;
        }
        public Boolean getCancelRequested() {
            return this.cancelRequested;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setCreatedAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public Long getCreatedAt() {
            return this.createdAt;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setOperatorId(String operatorId) {
            this.operatorId = operatorId;
            return this;
        }
        public String getOperatorId() {
            return this.operatorId;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setResolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setResultStatus(String resultStatus) {
            this.resultStatus = resultStatus;
            return this;
        }
        public String getResultStatus() {
            return this.resultStatus;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListEmbodiedOperatorTasksResponseBodyItems setUpdatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Long getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
