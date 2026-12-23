// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanExecutionsResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success. If the request fails, a backend error code such as ERR.* or InvalidParameter.* is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The list of execution records.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;taskKey&quot;:&quot;SCAN-20261214-0123456789ab&quot;,&quot;name&quot;:&quot;Weekly feedback analysis&quot;,&quot;analysisType&quot;:&quot;CUSTOM_ANALYSIS&quot;,&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;status&quot;:&quot;SUCCESS&quot;}]</p>
     */
    @NameInMap("items")
    public java.util.List<ListSessionScanExecutionsResponseBodyItems> items;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records that are visible based on the current permissions and filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListSessionScanExecutionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanExecutionsResponseBody self = new ListSessionScanExecutionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSessionScanExecutionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListSessionScanExecutionsResponseBody setItems(java.util.List<ListSessionScanExecutionsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListSessionScanExecutionsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListSessionScanExecutionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSessionScanExecutionsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListSessionScanExecutionsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSessionScanExecutionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSessionScanExecutionsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListSessionScanExecutionsResponseBodyItems extends TeaModel {
        /**
         * <p>The analysis type. Valid values: SEMANTIC for semantic optimization, and CUSTOM_ANALYSIS for custom analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_ANALYSIS</p>
         */
        @NameInMap("analysisType")
        public String analysisType;

        /**
         * <p>The time when the record was created. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The task definition ID, which is returned by the create operation or the task list. The value is a string representing a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("definitionId")
        public String definitionId;

        /**
         * <p>The scheduling and delivery status. This status changes asynchronously after the task is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("dispatchStatus")
        public String dispatchStatus;

        /**
         * <p>The execution end time. The time is displayed in UTC. This parameter is empty if the task has not ended.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:01:00Z</p>
         */
        @NameInMap("endedAt")
        public String endedAt;

        /**
         * <p>The execution mode. Valid values: MANUAL for manual execution, and SCHEDULED for scheduled execution.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        @NameInMap("executionMode")
        public String executionMode;

        /**
         * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly feedback analysis</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The analysis scenario. Valid values: GENERAL for general analysis (default), FEEDBACK for like and dislike analysis, and CREDIT for actual deduction analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        @NameInMap("scenario")
        public String scenario;

        /**
         * <p>The actual start time. The time is displayed in UTC. This parameter is empty if the task has not started.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:01Z</p>
         */
        @NameInMap("startedAt")
        public String startedAt;

        /**
         * <p>The scan status. Valid values: QUEUED for queued, RUNNING for running, SUCCESS for successful, FAILED for failed, and CANCELLED for canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The execution ID of a scan. This ID is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        @NameInMap("taskKey")
        public String taskKey;

        /**
         * <p>The trigger source of the current execution.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL_START</p>
         */
        @NameInMap("triggerType")
        public String triggerType;

        /**
         * <p>The end time of the current scan window, exclusive. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-13T00:00:00Z</p>
         */
        @NameInMap("windowEnd")
        public String windowEnd;

        /**
         * <p>The start time of the current scan window, inclusive. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-12T00:00:00Z</p>
         */
        @NameInMap("windowStart")
        public String windowStart;

        public static ListSessionScanExecutionsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanExecutionsResponseBodyItems self = new ListSessionScanExecutionsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListSessionScanExecutionsResponseBodyItems setAnalysisType(String analysisType) {
            this.analysisType = analysisType;
            return this;
        }
        public String getAnalysisType() {
            return this.analysisType;
        }

        public ListSessionScanExecutionsResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListSessionScanExecutionsResponseBodyItems setDefinitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }
        public String getDefinitionId() {
            return this.definitionId;
        }

        public ListSessionScanExecutionsResponseBodyItems setDispatchStatus(String dispatchStatus) {
            this.dispatchStatus = dispatchStatus;
            return this;
        }
        public String getDispatchStatus() {
            return this.dispatchStatus;
        }

        public ListSessionScanExecutionsResponseBodyItems setEndedAt(String endedAt) {
            this.endedAt = endedAt;
            return this;
        }
        public String getEndedAt() {
            return this.endedAt;
        }

        public ListSessionScanExecutionsResponseBodyItems setExecutionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }
        public String getExecutionMode() {
            return this.executionMode;
        }

        public ListSessionScanExecutionsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSessionScanExecutionsResponseBodyItems setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public ListSessionScanExecutionsResponseBodyItems setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public ListSessionScanExecutionsResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListSessionScanExecutionsResponseBodyItems setTaskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }
        public String getTaskKey() {
            return this.taskKey;
        }

        public ListSessionScanExecutionsResponseBodyItems setTriggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }
        public String getTriggerType() {
            return this.triggerType;
        }

        public ListSessionScanExecutionsResponseBodyItems setWindowEnd(String windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }
        public String getWindowEnd() {
            return this.windowEnd;
        }

        public ListSessionScanExecutionsResponseBodyItems setWindowStart(String windowStart) {
            this.windowStart = windowStart;
            return this;
        }
        public String getWindowStart() {
            return this.windowStart;
        }

    }

}
