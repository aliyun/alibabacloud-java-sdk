// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListRcaTasksResponseBody extends TeaModel {
    /**
     * <p>The maxResults Settings value returned for the current paged query when paging is used. If you query a single node by taskId, 1 is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor for the next page. If a value is returned, pass it as the nextToken parameter in the next request.</p>
     * 
     * <strong>example:</strong>
     * <p>cmNhLXBhZ2UtMi1zYW1wbGU=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3FA85F64-5717-4562-B3FC-2C963F66AFA6</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of root cause analysis tasks returned in the current query. Each element represents a task.</p>
     */
    @NameInMap("taskList")
    public java.util.List<ListRcaTasksResponseBodyTaskList> taskList;

    /**
     * <p>The total number of tasks that meet the query conditions. If you query a task by taskId and the task is found, the value 1 is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListRcaTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListRcaTasksResponseBody self = new ListRcaTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListRcaTasksResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListRcaTasksResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListRcaTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListRcaTasksResponseBody setTaskList(java.util.List<ListRcaTasksResponseBodyTaskList> taskList) {
        this.taskList = taskList;
        return this;
    }
    public java.util.List<ListRcaTasksResponseBodyTaskList> getTaskList() {
        return this.taskList;
    }

    public ListRcaTasksResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListRcaTasksResponseBodyTaskList extends TeaModel {
        /**
         * <p>The alert identifier associated with the task that is directly triggered by an alert. The format is alert rule ID:alert flow ID. This field is empty in incident scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>71f046c8-5e2b-4d93-8a1c-c457957a8f0c:6a9c1ce2d8f54a83b073e9d44f</p>
         */
        @NameInMap("alertId")
        public String alertId;

        /**
         * <p>The summary of the root cause analysis results, returned as a JSON string. The hasDiagnosisReport field indicates whether a diagnostic report is included. The notificationContent field is returned when text is available, and the content is the diagnostic report or analysis text.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:1,&quot;hasDiagnosisReport&quot;:false,&quot;notificationContent&quot;:&quot;Alert context check completed.&quot;}</p>
         */
        @NameInMap("analysisResult")
        public String analysisResult;

        /**
         * <p>The name of the digital employee that executes the root cause analysis task.</p>
         * 
         * <strong>example:</strong>
         * <p>apsara-ops</p>
         */
        @NameInMap("digitalEmployeeName")
        public String digitalEmployeeName;

        /**
         * <p>The error message recorded when the root cause analysis task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>RCA analysis timed out: The task ran for 21 minutes, exceeding the maximum duration of 20 minutes. Try analyzing again</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The incident identifier associated with the task. For tasks directly triggered by alerts, the associated identifier is in the format of alert-<alert rule ID>:<alert flow ID>.</p>
         * 
         * <strong>example:</strong>
         * <p>alert-71f046c8-5e2b-4d93-8a1c-c457957a8f0c:6a9c1ce2d8f54a83b073e9d44f</p>
         */
        @NameInMap("incidentUuid")
        public String incidentUuid;

        /**
         * <p>The region ID of the root cause analysis task.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The status of the root cause analysis task. Valid values:</p>
         * <ul>
         * <li>pending: The task is pending.</li>
         * <li>analyzing: The task is being analyzed.</li>
         * <li>completed: The task is completed.</li>
         * <li>failed: The task failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>failed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the root cause analysis task. You can use this value as the taskId request parameter to query the task.</p>
         * 
         * <strong>example:</strong>
         * <p>8c61dd4f-3a27-4d54-b2a7-329b33d2617c</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The ID of the session used by the digital employee to perform root cause analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-ab12cd-e3f45a6b7c8d9</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>The time when the task was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797559200000</p>
         */
        @NameInMap("time")
        public Long time;

        /**
         * <p>The trigger method of the task. Valid values:</p>
         * <ul>
         * <li>manual: The task is manually triggered.</li>
         * <li>auto: The task is automatically triggered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("triggerSource")
        public String triggerSource;

        /**
         * <p>The name of the workspace to which the root cause analysis task belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>test-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListRcaTasksResponseBodyTaskList build(java.util.Map<String, ?> map) throws Exception {
            ListRcaTasksResponseBodyTaskList self = new ListRcaTasksResponseBodyTaskList();
            return TeaModel.build(map, self);
        }

        public ListRcaTasksResponseBodyTaskList setAlertId(String alertId) {
            this.alertId = alertId;
            return this;
        }
        public String getAlertId() {
            return this.alertId;
        }

        public ListRcaTasksResponseBodyTaskList setAnalysisResult(String analysisResult) {
            this.analysisResult = analysisResult;
            return this;
        }
        public String getAnalysisResult() {
            return this.analysisResult;
        }

        public ListRcaTasksResponseBodyTaskList setDigitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
        }

        public ListRcaTasksResponseBodyTaskList setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListRcaTasksResponseBodyTaskList setIncidentUuid(String incidentUuid) {
            this.incidentUuid = incidentUuid;
            return this;
        }
        public String getIncidentUuid() {
            return this.incidentUuid;
        }

        public ListRcaTasksResponseBodyTaskList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListRcaTasksResponseBodyTaskList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListRcaTasksResponseBodyTaskList setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListRcaTasksResponseBodyTaskList setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

        public ListRcaTasksResponseBodyTaskList setTime(Long time) {
            this.time = time;
            return this;
        }
        public Long getTime() {
            return this.time;
        }

        public ListRcaTasksResponseBodyTaskList setTriggerSource(String triggerSource) {
            this.triggerSource = triggerSource;
            return this;
        }
        public String getTriggerSource() {
            return this.triggerSource;
        }

        public ListRcaTasksResponseBodyTaskList setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
