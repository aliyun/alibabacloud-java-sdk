// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class SubmitOperatorTaskResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Success&quot;: true,
     *     &quot;TraceId&quot;: &quot;tr_1a2b3c4d5e6f&quot;,
     *     &quot;TaskId&quot;: &quot;op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8&quot;,
     *     &quot;Operator&quot;: &quot;resize_image&quot;,
     *     &quot;Version&quot;: &quot;v1&quot;,
     *     &quot;Status&quot;: &quot;PENDING&quot;,
     *     &quot;Summary&quot;: {&quot;Total&quot;:2,&quot;Pending&quot;:2,&quot;Running&quot;:0,&quot;Succeeded&quot;:0,&quot;Failed&quot;:0,&quot;Cancelled&quot;:0,&quot;Held&quot;:0},
     *     &quot;Items&quot;: [{&quot;Id&quot;:&quot;item_0&quot;,&quot;Status&quot;:&quot;PENDING&quot;},{&quot;Id&quot;:&quot;item_b&quot;,&quot;Status&quot;:&quot;PENDING&quot;}],
     *     &quot;Usage&quot;: {&quot;ModelCalls&quot;:0,&quot;PromptTokens&quot;:0,&quot;CompletionTokens&quot;:0},
     *     &quot;CreatedAt&quot;: &quot;2026-12-24T11:15:00+08:00&quot;,
     *     &quot;UpdatedAt&quot;: &quot;2026-12-24T11:15:00+08:00&quot;
     *   }</p>
     */
    @NameInMap("Data")
    public SubmitOperatorTaskResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitOperatorTaskResponseBody self = new SubmitOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitOperatorTaskResponseBody setData(SubmitOperatorTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitOperatorTaskResponseBodyData getData() {
        return this.data;
    }

    public SubmitOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitOperatorTaskResponseBodyData extends TeaModel {
        /**
         * <p>The time when the task was created. The time is in ISO 8601 format with second precision and in the UTC+8 time zone. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-22T11:15:00+08:00</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;Code&quot;: &quot;OPERATOR_DISABLED&quot;,
         *       &quot;Message&quot;: &quot;operator &quot;render_sensitive_image@v1&quot; is not enabled on the current cluster version&quot;,
         *       &quot;Retryable&quot;: false
         *     }</p>
         */
        @NameInMap("Error")
        public Object error;

        /**
         * <p>The list data.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Id&quot;:&quot;item_0&quot;,&quot;Status&quot;:&quot;PENDING&quot;},{&quot;Id&quot;:&quot;item_b&quot;,&quot;Status&quot;:&quot;PENDING&quot;}]</p>
         */
        @NameInMap("Items")
        public Object items;

        /**
         * <p>The name of the operator accepted for the task. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>resize_image</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The aggregated status of the task. PENDING indicates that all items are waiting to be processed. RUNNING indicates that there are still items waiting to be processed or running. SUCCEEDED, FAILED, and CANCELLED indicate that all items are successful, failed, and canceled, respectively. PARTIAL indicates other mixed terminal states. The terminal states are SUCCEEDED, PARTIAL, FAILED, and CANCELLED. The acceptance response is usually PENDING.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Indicates whether the business operation is successful. If the value is true, the task snapshot is returned. If the value is false, a business error envelope is returned, and Data only contains Success, TraceId, and Error. The HTTP status code remains 200.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <p>The summary.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Total&quot;:2,&quot;Pending&quot;:2,&quot;Running&quot;:0,&quot;Succeeded&quot;:0,&quot;Failed&quot;:0,&quot;Cancelled&quot;:0,&quot;Held&quot;:0}</p>
         */
        @NameInMap("Summary")
        public Object summary;

        /**
         * <p>The task ID. The format is an opaque random value of op_ followed by 32 hexadecimal characters (35 characters in total). This ID is used for subsequent progress queries and cancellations. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The backend Tracing Analysis ID. The format is tr_ followed by 12 hexadecimal characters. It is returned for both successful and failed business operations.</p>
         * 
         * <strong>example:</strong>
         * <p>tr_1a2b3c4d5e6f</p>
         */
        @NameInMap("TraceId")
        public String traceId;

        /**
         * <p>The time when the task was last updated. The value is the maximum update time of the task and all items. The time is in ISO 8601 format with second precision and in the UTC+8 time zone. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-22T11:15:00+08:00</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        /**
         * <p>The usage statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ModelCalls&quot;:0,&quot;PromptTokens&quot;:0,&quot;CompletionTokens&quot;:0}</p>
         */
        @NameInMap("Usage")
        public Object usage;

        /**
         * <p>The version of the operator accepted for the task. It is returned only when the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("Version")
        public String version;

        public static SubmitOperatorTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitOperatorTaskResponseBodyData self = new SubmitOperatorTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitOperatorTaskResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public SubmitOperatorTaskResponseBodyData setError(Object error) {
            this.error = error;
            return this;
        }
        public Object getError() {
            return this.error;
        }

        public SubmitOperatorTaskResponseBodyData setItems(Object items) {
            this.items = items;
            return this;
        }
        public Object getItems() {
            return this.items;
        }

        public SubmitOperatorTaskResponseBodyData setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public SubmitOperatorTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitOperatorTaskResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public SubmitOperatorTaskResponseBodyData setSummary(Object summary) {
            this.summary = summary;
            return this;
        }
        public Object getSummary() {
            return this.summary;
        }

        public SubmitOperatorTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public SubmitOperatorTaskResponseBodyData setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }
        public String getTraceId() {
            return this.traceId;
        }

        public SubmitOperatorTaskResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public SubmitOperatorTaskResponseBodyData setUsage(Object usage) {
            this.usage = usage;
            return this;
        }
        public Object getUsage() {
            return this.usage;
        }

        public SubmitOperatorTaskResponseBodyData setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
