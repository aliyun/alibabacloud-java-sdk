// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListAuthorizedJobSchedulesResponseBody extends TeaModel {
    /**
     * <p>The paginated list of scheduled tasks for which you have artifact viewing permissions.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ListAuthorizedJobSchedulesResponseBodyData data;

    /**
     * <p>The business error code. This field is not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The HTTP status code. This field is not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message. This field is not returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>The request parameters are invalid</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which is used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListAuthorizedJobSchedulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedJobSchedulesResponseBody self = new ListAuthorizedJobSchedulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedJobSchedulesResponseBody setData(ListAuthorizedJobSchedulesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAuthorizedJobSchedulesResponseBodyData getData() {
        return this.data;
    }

    public ListAuthorizedJobSchedulesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAuthorizedJobSchedulesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListAuthorizedJobSchedulesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAuthorizedJobSchedulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAuthorizedJobSchedulesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListAuthorizedJobSchedulesResponseBodyDataJobSchedules extends TeaModel {
        /**
         * <p>The ID of the scheduled task. You can pass this ID to ListJobScheduleArtifacts to query the list of artifacts under this task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>st_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("jobScheduleId")
        public String jobScheduleId;

        /**
         * <p>The current name of the scheduled task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily cloud resource inspection</p>
         */
        @NameInMap("jobScheduleName")
        public String jobScheduleName;

        /**
         * <p>The current scheduling expression of the scheduled task, such as a Cron expression, rate(...), or at(...).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 9 * * ?</p>
         */
        @NameInMap("scheduleExpression")
        public String scheduleExpression;

        /**
         * <p>The scheduling type. Valid values: CRON (Cron expression scheduling), RATE (fixed-interval scheduling), and AT (one-time trigger scheduling).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CRON</p>
         */
        @NameInMap("scheduleType")
        public String scheduleType;

        /**
         * <p>The start time when the schedule takes effect, in ISO 8601 format with a time zone. If no start time is configured, null is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T09:00:00+08:00</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>The enablement status of the scheduled task. Valid values:</p>
         * <ul>
         * <li>Enabled: The task is enabled.</li>
         * <li>Disabled: The task is disabled.
         * Enabled and disabled tasks are returned as long as they have valid artifacts.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("status")
        public String status;

        public static ListAuthorizedJobSchedulesResponseBodyDataJobSchedules build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedJobSchedulesResponseBodyDataJobSchedules self = new ListAuthorizedJobSchedulesResponseBodyDataJobSchedules();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setJobScheduleId(String jobScheduleId) {
            this.jobScheduleId = jobScheduleId;
            return this;
        }
        public String getJobScheduleId() {
            return this.jobScheduleId;
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setJobScheduleName(String jobScheduleName) {
            this.jobScheduleName = jobScheduleName;
            return this;
        }
        public String getJobScheduleName() {
            return this.jobScheduleName;
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setScheduleExpression(String scheduleExpression) {
            this.scheduleExpression = scheduleExpression;
            return this;
        }
        public String getScheduleExpression() {
            return this.scheduleExpression;
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setScheduleType(String scheduleType) {
            this.scheduleType = scheduleType;
            return this;
        }
        public String getScheduleType() {
            return this.scheduleType;
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListAuthorizedJobSchedulesResponseBodyDataJobSchedules setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListAuthorizedJobSchedulesResponseBodyData extends TeaModel {
        /**
         * <p>The list of scheduled tasks for which you have artifact viewing permissions and that have valid artifacts.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("jobSchedules")
        public java.util.List<ListAuthorizedJobSchedulesResponseBodyDataJobSchedules> jobSchedules;

        /**
         * <p>The maximum number of entries per page that takes effect for this query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The pagination cursor for the next page. If the last page is reached or the result is empty, null is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        public static ListAuthorizedJobSchedulesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAuthorizedJobSchedulesResponseBodyData self = new ListAuthorizedJobSchedulesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAuthorizedJobSchedulesResponseBodyData setJobSchedules(java.util.List<ListAuthorizedJobSchedulesResponseBodyDataJobSchedules> jobSchedules) {
            this.jobSchedules = jobSchedules;
            return this;
        }
        public java.util.List<ListAuthorizedJobSchedulesResponseBodyDataJobSchedules> getJobSchedules() {
            return this.jobSchedules;
        }

        public ListAuthorizedJobSchedulesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListAuthorizedJobSchedulesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
