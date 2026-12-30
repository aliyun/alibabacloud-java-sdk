// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CancelOperatorTaskResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Success&quot;: true,
     *     &quot;TraceId&quot;: &quot;tr_1f2e3d4c5b6a&quot;,
     *     &quot;TaskId&quot;: &quot;op_4d5e6f708192a3b4c5d6e7f89f1c2b3a&quot;,
     *     &quot;Status&quot;: &quot;RUNNING&quot;,
     *     &quot;Results&quot;: [
     *       {&quot;Id&quot;:&quot;item_0&quot;,&quot;CancelResult&quot;:&quot;CANCELLED&quot;},
     *       {&quot;Id&quot;:&quot;item_1&quot;,&quot;CancelResult&quot;:&quot;TOO_LATE&quot;},
     *       {&quot;Id&quot;:&quot;item_2&quot;,&quot;CancelResult&quot;:&quot;ALREADY_TERMINAL&quot;}
     *     ]
     *   }</p>
     */
    @NameInMap("Data")
    public CancelOperatorTaskResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CancelOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelOperatorTaskResponseBody self = new CancelOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelOperatorTaskResponseBody setData(CancelOperatorTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CancelOperatorTaskResponseBodyData getData() {
        return this.data;
    }

    public CancelOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CancelOperatorTaskResponseBodyData extends TeaModel {
        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Code&quot;:&quot;INVALID_ARGUMENT&quot;,&quot;Message&quot;:&quot;unknown item_ids for task &quot;op_4d5e6f708192a3b4c5d6e7f89f1c2b3a&quot;&quot;}</p>
         */
        @NameInMap("Error")
        public Object error;

        /**
         * <p>The list of cancellation results.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *       {&quot;Id&quot;:&quot;item_0&quot;,&quot;CancelResult&quot;:&quot;CANCELLED&quot;},
         *       {&quot;Id&quot;:&quot;item_1&quot;,&quot;CancelResult&quot;:&quot;TOO_LATE&quot;},
         *       {&quot;Id&quot;:&quot;item_2&quot;,&quot;CancelResult&quot;:&quot;ALREADY_TERMINAL&quot;}
         *     ]</p>
         */
        @NameInMap("Results")
        public Object results;

        /**
         * <p>The recalculated aggregated status of the task after cancellation. Valid values: PENDING, RUNNING, SUCCEEDED, PARTIAL, FAILED, and CANCELLED. If there are still pending or running items, the value is RUNNING. If all items are canceled, the value is CANCELLED. If there is a mix of terminal states, the value is PARTIAL. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>PARTIAL</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Indicates whether the business operation is successful. If the value is true, the cancellation results for individual items are returned. If the value is false, a business error envelope is returned. In this case, Data contains only Success, TraceId, and Error, and the HTTP status code remains 200. The failure to cancel a single item does not count as a business failure and is indicated by Results[].CancelResult.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <p>The ID of the task, in the format of op_ followed by a 32-character hexadecimal string, totaling 35 characters. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The backend Tracing Analysis ID, in the format of tr_ followed by a 12-character hexadecimal string. It is returned for both successful and failed business operations.</p>
         * 
         * <strong>example:</strong>
         * <p>tr_1a2b3c4d5e6f</p>
         */
        @NameInMap("TraceId")
        public String traceId;

        public static CancelOperatorTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CancelOperatorTaskResponseBodyData self = new CancelOperatorTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CancelOperatorTaskResponseBodyData setError(Object error) {
            this.error = error;
            return this;
        }
        public Object getError() {
            return this.error;
        }

        public CancelOperatorTaskResponseBodyData setResults(Object results) {
            this.results = results;
            return this;
        }
        public Object getResults() {
            return this.results;
        }

        public CancelOperatorTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CancelOperatorTaskResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public CancelOperatorTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CancelOperatorTaskResponseBodyData setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }
        public String getTraceId() {
            return this.traceId;
        }

    }

}
