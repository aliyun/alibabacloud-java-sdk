// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetOperatorTaskResponseBody extends TeaModel {
    @NameInMap("Data")
    public GetOperatorTaskResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetOperatorTaskResponseBody self = new GetOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetOperatorTaskResponseBody setData(GetOperatorTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetOperatorTaskResponseBodyData getData() {
        return this.data;
    }

    public GetOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetOperatorTaskResponseBodyData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2026-12-22T11:15:00+08:00</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <strong>example:</strong>
         * <p>{&quot;Code&quot;:&quot;INVALID_ARGUMENT&quot;,&quot;Message&quot;:&quot;unknown item_ids for task &quot;op_4d5e6f708192a3b4c5d6e7f89f1c2b3a&quot;&quot;}</p>
         */
        @NameInMap("Error")
        public Object error;

        /**
         * <strong>example:</strong>
         * <p>[
         *       {
         *         &quot;Id&quot;: &quot;item_0&quot;, &quot;Status&quot;: &quot;SUCCEEDED&quot;, &quot;PolicyOutcome&quot;: &quot;ALLOW&quot;,
         *         &quot;Artifacts&quot;: [{&quot;Kind&quot;:&quot;image&quot;,&quot;Uri&quot;:&quot;oss://bucket/mmkb-out/op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8/item_0.png&quot;,&quot;Format&quot;:&quot;png&quot;,&quot;Sha256&quot;:&quot;3b1f2c8d9e0a4b5c6d7e8f90a1b2c3d4e5f60718293a4b5c6d7e8f9012345678&quot;,&quot;SizeBytes&quot;:18432}],
         *         &quot;Data&quot;: {&quot;width&quot;:150,&quot;height&quot;:100,&quot;format&quot;:&quot;png&quot;}, &quot;ElapsedMs&quot;: 1200
         *       },
         *       {
         *         &quot;Id&quot;: &quot;item_b&quot;, &quot;Status&quot;: &quot;SUCCEEDED&quot;, &quot;PolicyOutcome&quot;: &quot;ALLOW&quot;,
         *         &quot;Artifacts&quot;: [{&quot;Kind&quot;:&quot;image&quot;,&quot;Uri&quot;:&quot;oss://bucket/mmkb-out/op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8/item_b.png&quot;,&quot;Format&quot;:&quot;png&quot;,&quot;Sha256&quot;:&quot;a1b2c3d4e5f60718293a4b5c6d7e8f903b1f2c8d9e0a4b5c6d7e8f9012345678&quot;,&quot;SizeBytes&quot;:16200}],
         *         &quot;Data&quot;: {&quot;width&quot;:150,&quot;height&quot;:90,&quot;format&quot;:&quot;png&quot;}, &quot;ElapsedMs&quot;: 1080
         *       }
         *     ]</p>
         */
        @NameInMap("Items")
        public Object items;

        /**
         * <strong>example:</strong>
         * <p>resize_image</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Success")
        public Boolean success;

        /**
         * <strong>example:</strong>
         * <p>{&quot;Total&quot;:2,&quot;Pending&quot;:0,&quot;Running&quot;:0,&quot;Succeeded&quot;:2,&quot;Failed&quot;:0,&quot;Cancelled&quot;:0,&quot;Held&quot;:0}</p>
         */
        @NameInMap("Summary")
        public Object summary;

        /**
         * <strong>example:</strong>
         * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <strong>example:</strong>
         * <p>tr_1a2b3c4d5e6f</p>
         */
        @NameInMap("TraceId")
        public String traceId;

        /**
         * <strong>example:</strong>
         * <p>2026-12-22T11:15:03+08:00</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        /**
         * <strong>example:</strong>
         * <p>{&quot;ModelCalls&quot;:0,&quot;PromptTokens&quot;:0,&quot;CompletionTokens&quot;:0}</p>
         */
        @NameInMap("Usage")
        public Object usage;

        /**
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetOperatorTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetOperatorTaskResponseBodyData self = new GetOperatorTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetOperatorTaskResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetOperatorTaskResponseBodyData setError(Object error) {
            this.error = error;
            return this;
        }
        public Object getError() {
            return this.error;
        }

        public GetOperatorTaskResponseBodyData setItems(Object items) {
            this.items = items;
            return this;
        }
        public Object getItems() {
            return this.items;
        }

        public GetOperatorTaskResponseBodyData setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public GetOperatorTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetOperatorTaskResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

        public GetOperatorTaskResponseBodyData setSummary(Object summary) {
            this.summary = summary;
            return this;
        }
        public Object getSummary() {
            return this.summary;
        }

        public GetOperatorTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetOperatorTaskResponseBodyData setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }
        public String getTraceId() {
            return this.traceId;
        }

        public GetOperatorTaskResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetOperatorTaskResponseBodyData setUsage(Object usage) {
            this.usage = usage;
            return this;
        }
        public Object getUsage() {
            return this.usage;
        }

        public GetOperatorTaskResponseBodyData setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
