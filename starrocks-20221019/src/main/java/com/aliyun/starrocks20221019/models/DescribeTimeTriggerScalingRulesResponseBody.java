// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class DescribeTimeTriggerScalingRulesResponseBody extends TeaModel {
    /**
     * <p>The details of the permission check failure.</p>
     * 
     * <strong>example:</strong>
     * <p>{     &quot;PolicyType&quot;: &quot;AccountLevelIdentityBasedPolicy&quot;,     &quot;AuthPrincipalOwnerId&quot;: &quot;xxx&quot;,     &quot;EncodedDiagnosticMessage&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalType&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalDisplayName&quot;: &quot;xxx&quot;,     &quot;NoPermissionType&quot;: &quot;ImplicitDeny&quot;,     &quot;AuthAction&quot;: &quot;sr:xxx&quot;   }</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public java.util.List<DescribeTimeTriggerScalingRulesResponseBodyData> data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParams</p>
     */
    @NameInMap("ErrCode")
    public String errCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid params: [instance not exists].</p>
     */
    @NameInMap("ErrMessage")
    public String errMessage;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>32A44F0D-BFF6-5664-999A-218BBDE7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The list of preview windows returned in chronological order.</p>
     */
    @NameInMap("previewWindows")
    public java.util.List<DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows> previewWindows;

    public static DescribeTimeTriggerScalingRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeTimeTriggerScalingRulesResponseBody self = new DescribeTimeTriggerScalingRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeTimeTriggerScalingRulesResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setData(java.util.List<DescribeTimeTriggerScalingRulesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<DescribeTimeTriggerScalingRulesResponseBodyData> getData() {
        return this.data;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setErrCode(String errCode) {
        this.errCode = errCode;
        return this;
    }
    public String getErrCode() {
        return this.errCode;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setErrMessage(String errMessage) {
        this.errMessage = errMessage;
        return this;
    }
    public String getErrMessage() {
        return this.errMessage;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeTimeTriggerScalingRulesResponseBody setPreviewWindows(java.util.List<DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows> previewWindows) {
        this.previewWindows = previewWindows;
        return this;
    }
    public java.util.List<DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows> getPreviewWindows() {
        return this.previewWindows;
    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule extends TeaModel {
        /**
         * <p>The day of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Day")
        public Integer day;

        /**
         * <p>The hour of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Hour")
        public Integer hour;

        /**
         * <p>The minute of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("Minute")
        public Integer minute;

        /**
         * <p>The month of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Month")
        public Integer month;

        /**
         * <p>The trigger interval. The semantics vary based on the RecurrenceType:</p>
         * <ul>
         * <li>DAILY: the execution interval in days</li>
         * <li>WEEKLY: the execution interval in weeks</li>
         * <li>MONTHLY: the execution interval in months</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RecurrenceInterval")
        public Integer recurrenceInterval;

        /**
         * <p>The trigger method. Valid values:</p>
         * <ul>
         * <li>ONCE: one-time</li>
         * <li>DAILY: daily</li>
         * <li>WEEKLY: weekly</li>
         * <li>MONTHLY: monthly</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ONCE</p>
         */
        @NameInMap("RecurrenceType")
        public String recurrenceType;

        /**
         * <p>The trigger values. The semantics vary based on the RecurrenceType:</p>
         * <ul>
         * <li>WEEKLY: the days of the week on which the rule is executed</li>
         * <li>MONTHLY: the days of the month on which the rule is executed</li>
         * </ul>
         */
        @NameInMap("RecurrenceValues")
        public java.util.List<String> recurrenceValues;

        /**
         * <p>The second of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Second")
        public Integer second;

        /**
         * <p>The year of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025</p>
         */
        @NameInMap("Year")
        public Integer year;

        public static DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule self = new DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setDay(Integer day) {
            this.day = day;
            return this;
        }
        public Integer getDay() {
            return this.day;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setHour(Integer hour) {
            this.hour = hour;
            return this;
        }
        public Integer getHour() {
            return this.hour;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setMinute(Integer minute) {
            this.minute = minute;
            return this;
        }
        public Integer getMinute() {
            return this.minute;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setMonth(Integer month) {
            this.month = month;
            return this;
        }
        public Integer getMonth() {
            return this.month;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setRecurrenceInterval(Integer recurrenceInterval) {
            this.recurrenceInterval = recurrenceInterval;
            return this;
        }
        public Integer getRecurrenceInterval() {
            return this.recurrenceInterval;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setRecurrenceType(String recurrenceType) {
            this.recurrenceType = recurrenceType;
            return this;
        }
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setRecurrenceValues(java.util.List<String> recurrenceValues) {
            this.recurrenceValues = recurrenceValues;
            return this;
        }
        public java.util.List<String> getRecurrenceValues() {
            return this.recurrenceValues;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setSecond(Integer second) {
            this.second = second;
            return this;
        }
        public Integer getSecond() {
            return this.second;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule setYear(Integer year) {
            this.year = year;
            return this;
        }
        public Integer getYear() {
            return this.year;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule extends TeaModel {
        /**
         * <p>The day of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Day")
        public Integer day;

        /**
         * <p>The hour of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Hour")
        public Integer hour;

        /**
         * <p>The minute of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Minute")
        public Integer minute;

        /**
         * <p>The month of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Month")
        public Integer month;

        /**
         * <p>The trigger interval. The semantics vary based on the RecurrenceType:</p>
         * <ul>
         * <li>DAILY: the execution interval in days</li>
         * <li>WEEKLY: the execution interval in weeks</li>
         * <li>MONTHLY: the execution interval in months</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RecurrenceInterval")
        public Integer recurrenceInterval;

        /**
         * <p>The trigger method. Valid values:</p>
         * <ul>
         * <li>ONCE: one-time</li>
         * <li>DAILY: daily</li>
         * <li>WEEKLY: weekly</li>
         * <li>MONTHLY: monthly</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ONCE</p>
         */
        @NameInMap("RecurrenceType")
        public String recurrenceType;

        /**
         * <p>The trigger values. The semantics vary based on the RecurrenceType:</p>
         * <ul>
         * <li>WEEKLY: the days of the week on which the rule is executed</li>
         * <li>MONTHLY: the days of the month on which the rule is executed</li>
         * </ul>
         */
        @NameInMap("RecurrenceValues")
        public java.util.List<String> recurrenceValues;

        /**
         * <p>The second of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Second")
        public Integer second;

        /**
         * <p>The year of the execution time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024</p>
         */
        @NameInMap("Year")
        public Integer year;

        public static DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule self = new DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setDay(Integer day) {
            this.day = day;
            return this;
        }
        public Integer getDay() {
            return this.day;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setHour(Integer hour) {
            this.hour = hour;
            return this;
        }
        public Integer getHour() {
            return this.hour;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setMinute(Integer minute) {
            this.minute = minute;
            return this;
        }
        public Integer getMinute() {
            return this.minute;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setMonth(Integer month) {
            this.month = month;
            return this;
        }
        public Integer getMonth() {
            return this.month;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setRecurrenceInterval(Integer recurrenceInterval) {
            this.recurrenceInterval = recurrenceInterval;
            return this;
        }
        public Integer getRecurrenceInterval() {
            return this.recurrenceInterval;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setRecurrenceType(String recurrenceType) {
            this.recurrenceType = recurrenceType;
            return this;
        }
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setRecurrenceValues(java.util.List<String> recurrenceValues) {
            this.recurrenceValues = recurrenceValues;
            return this;
        }
        public java.util.List<String> getRecurrenceValues() {
            return this.recurrenceValues;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setSecond(Integer second) {
            this.second = second;
            return this;
        }
        public Integer getSecond() {
            return this.second;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule setYear(Integer year) {
            this.year = year;
            return this;
        }
        public Integer getYear() {
            return this.year;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration extends TeaModel {
        /**
         * <p>The unit of the duration.</p>
         * 
         * <strong>example:</strong>
         * <p>MINUTE</p>
         */
        @NameInMap("unit")
        public String unit;

        /**
         * <p>The value of the duration.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("value")
        public Long value;

        public static DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration self = new DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration setValue(Long value) {
            this.value = value;
            return this;
        }
        public Long getValue() {
            return this.value;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart extends TeaModel {
        /**
         * <p>The local date for one-time execution.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The day of the month for monthly execution.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("dayOfMonth")
        public Integer dayOfMonth;

        /**
         * <p>The list of days of the month for monthly execution.</p>
         */
        @NameInMap("daysOfMonth")
        public java.util.List<Integer> daysOfMonth;

        /**
         * <p>The day counted backwards from the end of the month, where 1 indicates the last day.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("fromMonthEnd")
        public Integer fromMonthEnd;

        /**
         * <p>The list of days counted backwards from the end of the month.</p>
         */
        @NameInMap("fromMonthEnds")
        public java.util.List<Integer> fromMonthEnds;

        /**
         * <p>The UTC offset corresponding to the local time.</p>
         * 
         * <strong>example:</strong>
         * <p>+08:00</p>
         */
        @NameInMap("offset")
        public String offset;

        /**
         * <p>The local start time in the HH:mm format.</p>
         * 
         * <strong>example:</strong>
         * <p>17:00</p>
         */
        @NameInMap("time")
        public String time;

        /**
         * <p>The day of the week for weekly execution, where 1 indicates Monday.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("weekday")
        public Integer weekday;

        /**
         * <p>The list of days of the week for weekly execution.</p>
         */
        @NameInMap("weekdays")
        public java.util.List<Integer> weekdays;

        public static DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart self = new DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setDayOfMonth(Integer dayOfMonth) {
            this.dayOfMonth = dayOfMonth;
            return this;
        }
        public Integer getDayOfMonth() {
            return this.dayOfMonth;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setDaysOfMonth(java.util.List<Integer> daysOfMonth) {
            this.daysOfMonth = daysOfMonth;
            return this;
        }
        public java.util.List<Integer> getDaysOfMonth() {
            return this.daysOfMonth;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setFromMonthEnd(Integer fromMonthEnd) {
            this.fromMonthEnd = fromMonthEnd;
            return this;
        }
        public Integer getFromMonthEnd() {
            return this.fromMonthEnd;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setFromMonthEnds(java.util.List<Integer> fromMonthEnds) {
            this.fromMonthEnds = fromMonthEnds;
            return this;
        }
        public java.util.List<Integer> getFromMonthEnds() {
            return this.fromMonthEnds;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setOffset(String offset) {
            this.offset = offset;
            return this;
        }
        public String getOffset() {
            return this.offset;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setWeekday(Integer weekday) {
            this.weekday = weekday;
            return this;
        }
        public Integer getWeekday() {
            return this.weekday;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart setWeekdays(java.util.List<Integer> weekdays) {
            this.weekdays = weekdays;
            return this;
        }
        public java.util.List<Integer> getWeekdays() {
            return this.weekdays;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyDataSchedule extends TeaModel {
        /**
         * <p>The duration of the scale-out window.</p>
         */
        @NameInMap("duration")
        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration duration;

        /**
         * <p>The execution frequency of the scheduled rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ONCE</p>
         */
        @NameInMap("frequency")
        public String frequency;

        /**
         * <p>The start condition of the schedule.</p>
         */
        @NameInMap("start")
        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart start;

        /**
         * <p>The IANA time zone used for scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static DescribeTimeTriggerScalingRulesResponseBodyDataSchedule build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyDataSchedule self = new DescribeTimeTriggerScalingRulesResponseBodyDataSchedule();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule setDuration(DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration duration) {
            this.duration = duration;
            return this;
        }
        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleDuration getDuration() {
            return this.duration;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule setFrequency(String frequency) {
            this.frequency = frequency;
            return this;
        }
        public String getFrequency() {
            return this.frequency;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule setStart(DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart start) {
            this.start = start;
            return this;
        }
        public DescribeTimeTriggerScalingRulesResponseBodyDataScheduleStart getStart() {
            return this.start;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyData extends TeaModel {
        /**
         * <p>The number of elastic nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("NodeNumber")
        public String nodeNumber;

        /**
         * <p>The scale-in rule.</p>
         */
        @NameInMap("ScalingInRule")
        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule scalingInRule;

        /**
         * <p>The scale-out rule.</p>
         */
        @NameInMap("ScalingOutRule")
        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule scalingOutRule;

        /**
         * <p>The ID of the scaling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>r-d1775b776110****</p>
         */
        @NameInMap("ScalingRuleId")
        public String scalingRuleId;

        /**
         * <p>The elastic scaling policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>scale-test1</p>
         */
        @NameInMap("ScalingRuleName")
        public String scalingRuleName;

        /**
         * <p>The current status of the rule. Valid values:</p>
         * <ul>
         * <li>INACTIVE: The rule is not triggered.</li>
         * <li>ACTIVE: The rule is triggered.</li>
         * <li>DISABLED: The rule is disabled due to an overdue payment.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INACTIVE</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The end time of the current scale-out window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T09:10:00Z</p>
         */
        @NameInMap("currentWindowEnd")
        public String currentWindowEnd;

        /**
         * <p>The start time of the current scale-out window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T09:00:00Z</p>
         */
        @NameInMap("currentWindowStart")
        public String currentWindowStart;

        /**
         * <p>The end time of the next scale-out window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T10:10:00Z</p>
         */
        @NameInMap("nextWindowEnd")
        public String nextWindowEnd;

        /**
         * <p>The start time of the next scale-out window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T10:00:00Z</p>
         */
        @NameInMap("nextWindowStart")
        public String nextWindowStart;

        /**
         * <p>The scheduling configuration of the scheduled rule.</p>
         */
        @NameInMap("schedule")
        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule schedule;

        /**
         * <p>The protocol version of the scheduled scaling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("schemaVersion")
        public Integer schemaVersion;

        public static DescribeTimeTriggerScalingRulesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyData self = new DescribeTimeTriggerScalingRulesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setNodeNumber(String nodeNumber) {
            this.nodeNumber = nodeNumber;
            return this;
        }
        public String getNodeNumber() {
            return this.nodeNumber;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setScalingInRule(DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule scalingInRule) {
            this.scalingInRule = scalingInRule;
            return this;
        }
        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingInRule getScalingInRule() {
            return this.scalingInRule;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setScalingOutRule(DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule scalingOutRule) {
            this.scalingOutRule = scalingOutRule;
            return this;
        }
        public DescribeTimeTriggerScalingRulesResponseBodyDataScalingOutRule getScalingOutRule() {
            return this.scalingOutRule;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setScalingRuleId(String scalingRuleId) {
            this.scalingRuleId = scalingRuleId;
            return this;
        }
        public String getScalingRuleId() {
            return this.scalingRuleId;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setScalingRuleName(String scalingRuleName) {
            this.scalingRuleName = scalingRuleName;
            return this;
        }
        public String getScalingRuleName() {
            return this.scalingRuleName;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setCurrentWindowEnd(String currentWindowEnd) {
            this.currentWindowEnd = currentWindowEnd;
            return this;
        }
        public String getCurrentWindowEnd() {
            return this.currentWindowEnd;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setCurrentWindowStart(String currentWindowStart) {
            this.currentWindowStart = currentWindowStart;
            return this;
        }
        public String getCurrentWindowStart() {
            return this.currentWindowStart;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setNextWindowEnd(String nextWindowEnd) {
            this.nextWindowEnd = nextWindowEnd;
            return this;
        }
        public String getNextWindowEnd() {
            return this.nextWindowEnd;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setNextWindowStart(String nextWindowStart) {
            this.nextWindowStart = nextWindowStart;
            return this;
        }
        public String getNextWindowStart() {
            return this.nextWindowStart;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setSchedule(DescribeTimeTriggerScalingRulesResponseBodyDataSchedule schedule) {
            this.schedule = schedule;
            return this;
        }
        public DescribeTimeTriggerScalingRulesResponseBodyDataSchedule getSchedule() {
            return this.schedule;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyData setSchemaVersion(Integer schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }
        public Integer getSchemaVersion() {
            return this.schemaVersion;
        }

    }

    public static class DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows extends TeaModel {
        /**
         * <p>The end time of the preview window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T09:10:00Z</p>
         */
        @NameInMap("end")
        public String end;

        /**
         * <p>The start time of the preview window in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-03T09:00:00Z</p>
         */
        @NameInMap("start")
        public String start;

        public static DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows build(java.util.Map<String, ?> map) throws Exception {
            DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows self = new DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows();
            return TeaModel.build(map, self);
        }

        public DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows setEnd(String end) {
            this.end = end;
            return this;
        }
        public String getEnd() {
            return this.end;
        }

        public DescribeTimeTriggerScalingRulesResponseBodyPreviewWindows setStart(String start) {
            this.start = start;
            return this;
        }
        public String getStart() {
            return this.start;
        }

    }

}
