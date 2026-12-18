// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ExecuteDashboardQueriesResponseBody extends TeaModel {
    /**
     * <p>The list of execution receipts corresponding to each target query.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;QueryId&quot;:&quot;q_revenue_daily&quot;,&quot;ExecutionId&quot;:&quot;dqe_exampleOpaqueExecutionToken01&quot;,&quot;Status&quot;:&quot;QUEUED&quot;}]</p>
     */
    @NameInMap("Executions")
    public java.util.List<ExecuteDashboardQueriesResponseBodyExecutions> executions;

    /**
     * <p>The unique identity of the request. It is used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ExecuteDashboardQueriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExecuteDashboardQueriesResponseBody self = new ExecuteDashboardQueriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ExecuteDashboardQueriesResponseBody setExecutions(java.util.List<ExecuteDashboardQueriesResponseBodyExecutions> executions) {
        this.executions = executions;
        return this;
    }
    public java.util.List<ExecuteDashboardQueriesResponseBodyExecutions> getExecutions() {
        return this.executions;
    }

    public ExecuteDashboardQueriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ExecuteDashboardQueriesResponseBodyExecutions extends TeaModel {
        /**
         * <p>The query execution ID generated or reused for this submission. It is used to query the progress, read the results, or cancel the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>dqe_exampleOpaqueExecutionToken01</p>
         */
        @NameInMap("ExecutionId")
        public String executionId;

        /**
         * <p>The target logical query ID.</p>
         * 
         * <strong>example:</strong>
         * <p>q_revenue_daily</p>
         */
        @NameInMap("QueryId")
        public String queryId;

        /**
         * <p>The status of the submission receipt. Valid values: <code>QUEUED</code> (queued for execution) and <code>REUSED</code> (reuses an existing successful result, no waiting required).</p>
         * 
         * <strong>example:</strong>
         * <p>QUEUED</p>
         */
        @NameInMap("Status")
        public String status;

        public static ExecuteDashboardQueriesResponseBodyExecutions build(java.util.Map<String, ?> map) throws Exception {
            ExecuteDashboardQueriesResponseBodyExecutions self = new ExecuteDashboardQueriesResponseBodyExecutions();
            return TeaModel.build(map, self);
        }

        public ExecuteDashboardQueriesResponseBodyExecutions setExecutionId(String executionId) {
            this.executionId = executionId;
            return this;
        }
        public String getExecutionId() {
            return this.executionId;
        }

        public ExecuteDashboardQueriesResponseBodyExecutions setQueryId(String queryId) {
            this.queryId = queryId;
            return this;
        }
        public String getQueryId() {
            return this.queryId;
        }

        public ExecuteDashboardQueriesResponseBodyExecutions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
