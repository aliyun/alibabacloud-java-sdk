// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdatePublishCronRequest extends TeaModel {
    /**
     * <p>The cron expression for the upgrade start time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0 5 10 * * ?</p>
     */
    @NameInMap("Cron")
    public String cron;

    /**
     * <p>The day of the week for the upgrade time. Valid values:</p>
     * <ul>
     * <li><strong>MON</strong>: Monday.</li>
     * <li><strong>TUE</strong>: Tuesday.</li>
     * <li><strong>WED</strong>: Wednesday.</li>
     * <li><strong>THU</strong>: Thursday.</li>
     * <li><strong>FRI</strong>: Friday.</li>
     * <li><strong>SAT</strong>: Saturday.</li>
     * <li><strong>SUN</strong>: Sunday.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUN</p>
     */
    @NameInMap("CronDay")
    public String cronDay;

    /**
     * <p>The start timestamp of the release, in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1657407600000</p>
     */
    @NameInMap("CronTime")
    public Long cronTime;

    /**
     * <p>The cycle type for the upgrade start time. Valid values:</p>
     * <ul>
     * <li><strong>day</strong>: Daily.</li>
     * <li><strong>week</strong>: Weekly.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>day</p>
     */
    @NameInMap("CronType")
    public String cronType;

    /**
     * <p>The duration of the upgrade, in hours.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("Duration")
    public Integer duration;

    /**
     * <p>The ID of the member account in the resource folder. This is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdatePublishCronRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePublishCronRequest self = new UpdatePublishCronRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePublishCronRequest setCron(String cron) {
        this.cron = cron;
        return this;
    }
    public String getCron() {
        return this.cron;
    }

    public UpdatePublishCronRequest setCronDay(String cronDay) {
        this.cronDay = cronDay;
        return this;
    }
    public String getCronDay() {
        return this.cronDay;
    }

    public UpdatePublishCronRequest setCronTime(Long cronTime) {
        this.cronTime = cronTime;
        return this;
    }
    public Long getCronTime() {
        return this.cronTime;
    }

    public UpdatePublishCronRequest setCronType(String cronType) {
        this.cronType = cronType;
        return this;
    }
    public String getCronType() {
        return this.cronType;
    }

    public UpdatePublishCronRequest setDuration(Integer duration) {
        this.duration = duration;
        return this;
    }
    public Integer getDuration() {
        return this.duration;
    }

    public UpdatePublishCronRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
