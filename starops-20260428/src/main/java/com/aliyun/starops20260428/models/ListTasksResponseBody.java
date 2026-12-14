// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListTasksResponseBody extends TeaModel {
    /**
     * <p>The actual maximum number of records returned per page for this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor token for the next page. This field is empty if no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The summary of task counts by status for tasks that meet the filter conditions.</p>
     */
    @NameInMap("statusCounts")
    public ListTasksResponseBodyStatusCounts statusCounts;

    /**
     * <p>The list of task details, sorted in descending order of trigger time.</p>
     */
    @NameInMap("tasks")
    public java.util.List<ListTasksResponseBodyTasks> tasks;

    /**
     * <p>The total number of tasks that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTasksResponseBody self = new ListTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTasksResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTasksResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTasksResponseBody setStatusCounts(ListTasksResponseBodyStatusCounts statusCounts) {
        this.statusCounts = statusCounts;
        return this;
    }
    public ListTasksResponseBodyStatusCounts getStatusCounts() {
        return this.statusCounts;
    }

    public ListTasksResponseBody setTasks(java.util.List<ListTasksResponseBodyTasks> tasks) {
        this.tasks = tasks;
        return this;
    }
    public java.util.List<ListTasksResponseBodyTasks> getTasks() {
        return this.tasks;
    }

    public ListTasksResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListTasksResponseBodyStatusCounts extends TeaModel {
        /**
         * <p>The number of tasks in the canceled status.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("cancelled")
        public Long cancelled;

        /**
         * <p>The number of tasks in the completed status.</p>
         * 
         * <strong>example:</strong>
         * <p>35</p>
         */
        @NameInMap("completed")
        public Long completed;

        /**
         * <p>The number of tasks in the failed status.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("failed")
        public Long failed;

        /**
         * <p>The number of tasks in the ready status.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ready")
        public Long ready;

        /**
         * <p>The number of tasks in the running status.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("running")
        public Long running;

        /**
         * <p>The number of tasks in the suspended status.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("suspended")
        public Long suspended;

        /**
         * <p>The number of tasks in the timeout status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("timeout")
        public Long timeout;

        public static ListTasksResponseBodyStatusCounts build(java.util.Map<String, ?> map) throws Exception {
            ListTasksResponseBodyStatusCounts self = new ListTasksResponseBodyStatusCounts();
            return TeaModel.build(map, self);
        }

        public ListTasksResponseBodyStatusCounts setCancelled(Long cancelled) {
            this.cancelled = cancelled;
            return this;
        }
        public Long getCancelled() {
            return this.cancelled;
        }

        public ListTasksResponseBodyStatusCounts setCompleted(Long completed) {
            this.completed = completed;
            return this;
        }
        public Long getCompleted() {
            return this.completed;
        }

        public ListTasksResponseBodyStatusCounts setFailed(Long failed) {
            this.failed = failed;
            return this;
        }
        public Long getFailed() {
            return this.failed;
        }

        public ListTasksResponseBodyStatusCounts setReady(Long ready) {
            this.ready = ready;
            return this;
        }
        public Long getReady() {
            return this.ready;
        }

        public ListTasksResponseBodyStatusCounts setRunning(Long running) {
            this.running = running;
            return this;
        }
        public Long getRunning() {
            return this.running;
        }

        public ListTasksResponseBodyStatusCounts setSuspended(Long suspended) {
            this.suspended = suspended;
            return this;
        }
        public Long getSuspended() {
            return this.suspended;
        }

        public ListTasksResponseBodyStatusCounts setTimeout(Long timeout) {
            this.timeout = timeout;
            return this;
        }
        public Long getTimeout() {
            return this.timeout;
        }

    }

    public static class ListTasksResponseBodyTasks extends TeaModel {
        /**
         * <p>The list of artifacts produced by the task, in JSON array string format. Each item contains fields such as path and kind. This field is an empty string or an empty array if no artifacts are produced.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;path&quot;:&quot;missions/daily-ops-mission/artifacts/report.md&quot;,&quot;kind&quot;:&quot;add&quot;}]</p>
         */
        @NameInMap("artifacts")
        public String artifacts;

        /**
         * <p>The ID of the blueprint that triggered the task.</p>
         * 
         * <strong>example:</strong>
         * <p>cron-daily-check</p>
         */
        @NameInMap("blueprintId")
        public String blueprintId;

        /**
         * <p>The type of the blueprint that triggered the task. Valid values:</p>
         * <ul>
         * <li>cron: Scheduled trigger.</li>
         * <li>calendar: Calendar trigger.</li>
         * <li>event: Event trigger.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cron</p>
         */
        @NameInMap("blueprintType")
        public String blueprintType;

        /**
         * <p>The time when the task finished execution, in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This field is empty if the task has not finished.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:02:15Z</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>The error message when the task fails or encounters an exception. This field is empty if the task succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>Execution timed out</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The name of the mission to which the task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-ops-mission</p>
         */
        @NameInMap("missionName")
        public String missionName;

        /**
         * <p>The ID of the region where the task is executed.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The time when the task started execution, in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ). This field is empty if the task has not started.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:02Z</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>The current status of the task. Valid values:</p>
         * <ul>
         * <li>ready: Pending.</li>
         * <li>running: Running.</li>
         * <li>completed: Completed.</li>
         * <li>failed: Failed.</li>
         * <li>cancelled: Canceled.</li>
         * <li>timeout: Timed out.</li>
         * <li>suspended: Suspended.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The unique identifier of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>v1_a1b2c3d4e5f678901234567890ab</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The ID of the thread associated with the task.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-1a2b3c4d5e6f</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>The title of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily inspection report</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the task was triggered, in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T08:00:00Z</p>
         */
        @NameInMap("triggerTime")
        public String triggerTime;

        public static ListTasksResponseBodyTasks build(java.util.Map<String, ?> map) throws Exception {
            ListTasksResponseBodyTasks self = new ListTasksResponseBodyTasks();
            return TeaModel.build(map, self);
        }

        public ListTasksResponseBodyTasks setArtifacts(String artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public String getArtifacts() {
            return this.artifacts;
        }

        public ListTasksResponseBodyTasks setBlueprintId(String blueprintId) {
            this.blueprintId = blueprintId;
            return this;
        }
        public String getBlueprintId() {
            return this.blueprintId;
        }

        public ListTasksResponseBodyTasks setBlueprintType(String blueprintType) {
            this.blueprintType = blueprintType;
            return this;
        }
        public String getBlueprintType() {
            return this.blueprintType;
        }

        public ListTasksResponseBodyTasks setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListTasksResponseBodyTasks setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListTasksResponseBodyTasks setMissionName(String missionName) {
            this.missionName = missionName;
            return this;
        }
        public String getMissionName() {
            return this.missionName;
        }

        public ListTasksResponseBodyTasks setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListTasksResponseBodyTasks setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListTasksResponseBodyTasks setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListTasksResponseBodyTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListTasksResponseBodyTasks setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

        public ListTasksResponseBodyTasks setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public ListTasksResponseBodyTasks setTriggerTime(String triggerTime) {
            this.triggerTime = triggerTime;
            return this;
        }
        public String getTriggerTime() {
            return this.triggerTime;
        }

    }

}
