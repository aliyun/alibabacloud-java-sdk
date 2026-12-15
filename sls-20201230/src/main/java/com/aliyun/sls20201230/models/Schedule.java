// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class Schedule extends TeaModel {
    /**
     * <p>The cron expression when the scheduling type is Cron.</p>
     * 
     * <strong>example:</strong>
     * <p>0/5 * * * *</p>
     */
    @NameInMap("cronExpression")
    public String cronExpression;

    /**
     * <p>The delayed execution time for scheduled tasks, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("delay")
    public Integer delay;

    /**
     * <p>The fixed interval when the scheduling type is FixedRate.</p>
     * 
     * <strong>example:</strong>
     * <p>60s</p>
     */
    @NameInMap("interval")
    public String interval;

    /**
     * <p>Specifies whether the scheduled task is executed immediately.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("runImmediately")
    public Boolean runImmediately;

    /**
     * <p>The time zone of the cron expression. Default value: empty, which indicates UTC+8.</p>
     * 
     * <strong>example:</strong>
     * <p>+0800</p>
     */
    @NameInMap("timeZone")
    public String timeZone;

    /**
     * <p>The scheduling type. Valid values: FixedRate and Cron.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FixedRate</p>
     */
    @NameInMap("type")
    public String type;

    public static Schedule build(java.util.Map<String, ?> map) throws Exception {
        Schedule self = new Schedule();
        return TeaModel.build(map, self);
    }

    public Schedule setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
        return this;
    }
    public String getCronExpression() {
        return this.cronExpression;
    }

    public Schedule setDelay(Integer delay) {
        this.delay = delay;
        return this;
    }
    public Integer getDelay() {
        return this.delay;
    }

    public Schedule setInterval(String interval) {
        this.interval = interval;
        return this;
    }
    public String getInterval() {
        return this.interval;
    }

    public Schedule setRunImmediately(Boolean runImmediately) {
        this.runImmediately = runImmediately;
        return this;
    }
    public Boolean getRunImmediately() {
        return this.runImmediately;
    }

    public Schedule setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }
    public String getTimeZone() {
        return this.timeZone;
    }

    public Schedule setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
