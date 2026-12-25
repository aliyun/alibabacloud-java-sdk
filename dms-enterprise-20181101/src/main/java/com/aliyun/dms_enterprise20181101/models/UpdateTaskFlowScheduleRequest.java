// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateTaskFlowScheduleRequest extends TeaModel {
    /**
     * <p>The start time of timed scheduling. The task flow is not scheduled before this point in time.</p>
     * 
     * <strong>example:</strong>
     * <p>CronBeginDate_test</p>
     */
    @NameInMap("CronBeginDate")
    public String cronBeginDate;

    /**
     * <p>The end time of timed scheduling. The task flow is not scheduled after this point in time.</p>
     * 
     * <strong>example:</strong>
     * <p>CronEndDate_test</p>
     */
    @NameInMap("CronEndDate")
    public String cronEndDate;

    /**
     * <p>The cron expression for timed scheduling.</p>
     * 
     * <strong>example:</strong>
     * <p>CronStr_test</p>
     */
    @NameInMap("CronStr")
    public String cronStr;

    /**
     * <p>The scheduling cycle type. Valid values:</p>
     * <ul>
     * <li><strong>HOUR</strong>: hourly scheduling</li>
     * <li><strong>DAY</strong>: daily scheduling</li>
     * <li><strong>WEEK</strong>: weekly scheduling</li>
     * <li><strong>MONTH</strong>: monthly scheduling</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>HOUR</p>
     */
    @NameInMap("CronType")
    public String cronType;

    /**
     * <p>The task flow ID, which is the unique identifier of the task flow.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7***</p>
     */
    @NameInMap("DagId")
    public Long dagId;

    /**
     * <p>The event scheduling configuration in JSON string format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ScheduleParam_test</p>
     */
    @NameInMap("ScheduleParam")
    public String scheduleParam;

    /**
     * <p>Specifies whether to enable scheduling.</p>
     * <ul>
     * <li><strong>true</strong></li>
     * <li><strong>false</strong></li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ScheduleSwitch")
    public Boolean scheduleSwitch;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>Move the pointer over the profile picture in the upper-right corner of the console to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The time zone setting. Default value: Asia/Shanghai (UTC+8).</p>
     * 
     * <strong>example:</strong>
     * <p>Asia/Shanghai</p>
     */
    @NameInMap("TimeZoneId")
    public String timeZoneId;

    /**
     * <p>The trigger type. Valid values:</p>
     * <ul>
     * <li><strong>Cron</strong>: timed scheduling</li>
     * <li><strong>Event</strong>: event-triggered</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Event</p>
     */
    @NameInMap("TriggerType")
    public String triggerType;

    public static UpdateTaskFlowScheduleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTaskFlowScheduleRequest self = new UpdateTaskFlowScheduleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTaskFlowScheduleRequest setCronBeginDate(String cronBeginDate) {
        this.cronBeginDate = cronBeginDate;
        return this;
    }
    public String getCronBeginDate() {
        return this.cronBeginDate;
    }

    public UpdateTaskFlowScheduleRequest setCronEndDate(String cronEndDate) {
        this.cronEndDate = cronEndDate;
        return this;
    }
    public String getCronEndDate() {
        return this.cronEndDate;
    }

    public UpdateTaskFlowScheduleRequest setCronStr(String cronStr) {
        this.cronStr = cronStr;
        return this;
    }
    public String getCronStr() {
        return this.cronStr;
    }

    public UpdateTaskFlowScheduleRequest setCronType(String cronType) {
        this.cronType = cronType;
        return this;
    }
    public String getCronType() {
        return this.cronType;
    }

    public UpdateTaskFlowScheduleRequest setDagId(Long dagId) {
        this.dagId = dagId;
        return this;
    }
    public Long getDagId() {
        return this.dagId;
    }

    public UpdateTaskFlowScheduleRequest setScheduleParam(String scheduleParam) {
        this.scheduleParam = scheduleParam;
        return this;
    }
    public String getScheduleParam() {
        return this.scheduleParam;
    }

    public UpdateTaskFlowScheduleRequest setScheduleSwitch(Boolean scheduleSwitch) {
        this.scheduleSwitch = scheduleSwitch;
        return this;
    }
    public Boolean getScheduleSwitch() {
        return this.scheduleSwitch;
    }

    public UpdateTaskFlowScheduleRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public UpdateTaskFlowScheduleRequest setTimeZoneId(String timeZoneId) {
        this.timeZoneId = timeZoneId;
        return this;
    }
    public String getTimeZoneId() {
        return this.timeZoneId;
    }

    public UpdateTaskFlowScheduleRequest setTriggerType(String triggerType) {
        this.triggerType = triggerType;
        return this;
    }
    public String getTriggerType() {
        return this.triggerType;
    }

}
