// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class TimeTrigger extends TeaModel {
    /**
     * <p>The end timestamp. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1639714800000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The period of time during which the system retries after a scheduled task fails to be triggered. Unit: seconds. Valid values: 0 to 3600.</p>
     * 
     * <strong>example:</strong>
     * <p>600</p>
     */
    @NameInMap("LaunchExpirationTime")
    public Integer launchExpirationTime;

    /**
     * <p>The time when the scaling rule is executed. This parameter is required. The value is a string in the HH:MM format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>17:30</p>
     */
    @NameInMap("LaunchTime")
    public String launchTime;

    /**
     * <p>The execution type of the time-based rule. Valid values:</p>
     * <ul>
     * <li>DAILY: repeats daily.</li>
     * <li>WEEKLY: repeats weekly.</li>
     * <li>MONTHLY: repeats monthly.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>WEEKLY</p>
     */
    @NameInMap("RecurrenceType")
    public String recurrenceType;

    /**
     * <p>The recurrence value of the scheduled task. The specific value depends on the RecurrenceType setting.</p>
     * <ul>
     * <li>If RecurrenceType is set to DAILY, you can specify only one value. Valid values: 1 to 31.</li>
     * <li>If RecurrenceType is set to WEEKLY, you can specify multiple values separated by commas (,). MON, TUE, WED, THU, FRI, SAT, and SUN represent Monday through Sunday. For example, MON,FRI,SUN represents Monday, Friday, and Sunday.</li>
     * <li>If RecurrenceType is set to MONTHLY, the format is A-B or A,B. Valid values of A and B: 1 to 31. If you use the A-B format, B must be greater than A.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MON,FRI,SUN</p>
     */
    @NameInMap("RecurrenceValue")
    public String recurrenceValue;

    /**
     * <p>The start timestamp. This parameter is required. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1639714800000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static TimeTrigger build(java.util.Map<String, ?> map) throws Exception {
        TimeTrigger self = new TimeTrigger();
        return TeaModel.build(map, self);
    }

    public TimeTrigger setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public TimeTrigger setLaunchExpirationTime(Integer launchExpirationTime) {
        this.launchExpirationTime = launchExpirationTime;
        return this;
    }
    public Integer getLaunchExpirationTime() {
        return this.launchExpirationTime;
    }

    public TimeTrigger setLaunchTime(String launchTime) {
        this.launchTime = launchTime;
        return this;
    }
    public String getLaunchTime() {
        return this.launchTime;
    }

    public TimeTrigger setRecurrenceType(String recurrenceType) {
        this.recurrenceType = recurrenceType;
        return this;
    }
    public String getRecurrenceType() {
        return this.recurrenceType;
    }

    public TimeTrigger setRecurrenceValue(String recurrenceValue) {
        this.recurrenceValue = recurrenceValue;
        return this;
    }
    public String getRecurrenceValue() {
        return this.recurrenceValue;
    }

    public TimeTrigger setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
