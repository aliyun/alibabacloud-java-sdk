// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTasksResponseBody extends TeaModel {
    /**
     * <p>The maximum number of tasks returned per page in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. An empty string indicates that no more pages are available. To query the next page, pass this value as is to the nextToken parameter in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>cmF3LW90cy1uZXh0LXRva2Vu</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the API request, which is used to locate the request.</p>
     * 
     * <strong>example:</strong>
     * <p>test-request-id</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The number of tasks that match the filter conditions, counted by status, covering all pages of the matched results.</p>
     */
    @NameInMap("statusCounts")
    public ListTasksResponseBodyStatusCounts statusCounts;

    /**
     * <p>The list of execution tasks on the current page, sorted by trigger time in descending order.</p>
     */
    @NameInMap("tasks")
    public java.util.List<ListTasksResponseBodyTasks> tasks;

    /**
     * <p>The total number of tasks that meet the filter conditions, covering all pages of the matched results.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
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
         * <p>The number of tasks that match the filter conditions and are in the cancelled status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("cancelled")
        public Long cancelled;

        /**
         * <p>The number of tasks that match the filter conditions and are in the completed status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("completed")
        public Long completed;

        /**
         * <p>The number of tasks that match the filter conditions and are in the failed status.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("failed")
        public Long failed;

        /**
         * <p>The number of tasks that match the filter conditions and are in the ready status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ready")
        public Long ready;

        /**
         * <p>The number of tasks that match the filter conditions and are in the running status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("running")
        public Long running;

        /**
         * <p>The number of tasks that match the filter conditions and are in the suspended status.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("suspended")
        public Long suspended;

        /**
         * <p>The number of tasks that match the filter conditions and are in the timeout status.</p>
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
         * <p>The artifact information of the task, returned as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("artifacts")
        public String artifacts;

        /**
         * <p>The ID of the blueprint corresponding to the task.</p>
         * 
         * <strong>example:</strong>
         * <p>ca</p>
         */
        @NameInMap("blueprintId")
        public String blueprintId;

        /**
         * <p>The type of the blueprint corresponding to the task. Valid values: <code>cron</code> (Cron scheduling), <code>calendar</code> (calendar scheduling), and <code>event</code> (event triggering).</p>
         * 
         * <strong>example:</strong>
         * <p>calendar</p>
         */
        @NameInMap("blueprintType")
        public String blueprintType;

        /**
         * <p>The time when the task finished execution, in ISO 8601 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-20T01:02:10Z</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>The execution error message of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Task execution failed</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The name of the mission to which the task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>test-mission</p>
         */
        @NameInMap("missionName")
        public String missionName;

        /**
         * <p>The region ID in the task record.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The time when the task started execution, in ISO 8601 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-20T01:00:05Z</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>The current status of the task. Common values include <code>ready</code> (pending), <code>running</code> (running), <code>completed</code> (completed), <code>failed</code> (failed), <code>cancelled</code> (cancelled), <code>timeout</code> (timed out), and <code>suspended</code> (suspended).</p>
         * 
         * <strong>example:</strong>
         * <p>failed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the execution task, which is used to identify the task.</p>
         * 
         * <strong>example:</strong>
         * <p>q7_3m18p04b62957nr3180d462hcv9k</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The ID of the session associated with the task.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-t951g0-2lh8stq6</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>The title of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health check</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The time when the task was triggered, returned in ISO 8601 format in UTC.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-20T01:00:00Z</p>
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
