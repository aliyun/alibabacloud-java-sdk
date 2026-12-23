// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanTasksResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The list of session scan tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;definitionId&quot;:&quot;1024&quot;,&quot;name&quot;:&quot;Weekly Feedback Analysis&quot;,&quot;analysisType&quot;:&quot;CUSTOM_ANALYSIS&quot;,&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;executionMode&quot;:&quot;MANUAL&quot;,&quot;version&quot;:1,&quot;scheduleEnabled&quot;:false}]</p>
     */
    @NameInMap("items")
    public java.util.List<ListSessionScanTasksResponseBodyItems> items;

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
     * <p>The total number of records visible based on the current permissions and filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Integer total;

    public static ListSessionScanTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanTasksResponseBody self = new ListSessionScanTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSessionScanTasksResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListSessionScanTasksResponseBody setItems(java.util.List<ListSessionScanTasksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListSessionScanTasksResponseBodyItems> getItems() {
        return this.items;
    }

    public ListSessionScanTasksResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSessionScanTasksResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListSessionScanTasksResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSessionScanTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSessionScanTasksResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class ListSessionScanTasksResponseBodyItems extends TeaModel {
        /**
         * <p>The analysis type. Valid values:</p>
         * <ul>
         * <li>SEMANTIC: semantic optimization.</li>
         * <li>CUSTOM_ANALYSIS: custom analysis.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_ANALYSIS</p>
         */
        @NameInMap("analysisType")
        public String analysisType;

        /**
         * <p>The task definition ID, which is returned when a task is created or listed. The value is a string representing a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("definitionId")
        public String definitionId;

        /**
         * <p>The execution mode. Valid values:</p>
         * <ul>
         * <li>MANUAL: manual.</li>
         * <li>SCHEDULED: scheduled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        @NameInMap("executionMode")
        public String executionMode;

        /**
         * <p>The task name. The length is 1 to 30 characters after leading and trailing spaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly Feedback Analysis</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The next scheduled execution time. The time is displayed in UTC. This parameter is empty if the scheduled plan is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21T01:00:00Z</p>
         */
        @NameInMap("nextRunAt")
        public String nextRunAt;

        /**
         * <p>The analysis scenario. Valid values:</p>
         * <ul>
         * <li>GENERAL: general analysis. This is the default value.</li>
         * <li>FEEDBACK: thumbs-up and thumbs-down analysis.</li>
         * <li>CREDIT: actual deduction analysis.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        @NameInMap("scenario")
        public String scenario;

        /**
         * <p>Indicates whether the scheduled plan is enabled. If disabled, scheduled execution is not triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("scheduleEnabled")
        public Boolean scheduleEnabled;

        /**
         * <p>The time when the configuration was last updated. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The current task version. Specify the version number returned by the latest query when you update the task.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public Integer version;

        public static ListSessionScanTasksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanTasksResponseBodyItems self = new ListSessionScanTasksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListSessionScanTasksResponseBodyItems setAnalysisType(String analysisType) {
            this.analysisType = analysisType;
            return this;
        }
        public String getAnalysisType() {
            return this.analysisType;
        }

        public ListSessionScanTasksResponseBodyItems setDefinitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }
        public String getDefinitionId() {
            return this.definitionId;
        }

        public ListSessionScanTasksResponseBodyItems setExecutionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }
        public String getExecutionMode() {
            return this.executionMode;
        }

        public ListSessionScanTasksResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSessionScanTasksResponseBodyItems setNextRunAt(String nextRunAt) {
            this.nextRunAt = nextRunAt;
            return this;
        }
        public String getNextRunAt() {
            return this.nextRunAt;
        }

        public ListSessionScanTasksResponseBodyItems setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public ListSessionScanTasksResponseBodyItems setScheduleEnabled(Boolean scheduleEnabled) {
            this.scheduleEnabled = scheduleEnabled;
            return this;
        }
        public Boolean getScheduleEnabled() {
            return this.scheduleEnabled;
        }

        public ListSessionScanTasksResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListSessionScanTasksResponseBodyItems setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

}
