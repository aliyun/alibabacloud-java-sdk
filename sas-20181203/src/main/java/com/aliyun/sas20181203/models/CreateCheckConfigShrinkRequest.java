// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateCheckConfigShrinkRequest extends TeaModel {
    /**
     * <p>The list of check items added to the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CheckId&quot;:&quot;3&quot;,&quot;SectionId&quot;:513}]</p>
     */
    @NameInMap("AddedCheck")
    public java.util.List<CreateCheckConfigShrinkRequestAddedCheck> addedCheck;

    /**
     * <p>Configures the check policy by using the specified regulation IDs.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the regulation IDs. If the ConfigStandardIds parameter is configured, this parameter does not take effect.</p>
     * </blockquote>
     */
    @NameInMap("ConfigRequirementIds")
    public String configRequirementIdsShrink;

    /**
     * <p>Configures the check policy by using the specified standard IDs.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the standard IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;AddIds&quot;:[17,20,5,2,9]}</p>
     */
    @NameInMap("ConfigStandardIds")
    public String configStandardIdsShrink;

    /**
     * <p>The execution time in a cycle. The value indicates the day of the week.</p>
     * 
     * <strong>example:</strong>
     * <p>[1, 2, 3, 4, 5]</p>
     */
    @NameInMap("CycleDays")
    public java.util.List<Integer> cycleDays;

    /**
     * <p>The specific days of the month for reminders. Valid values: 1 to 31.</p>
     * 
     * <strong>example:</strong>
     * <p>[1,2]</p>
     */
    @NameInMap("DaysOfMonth")
    public java.util.List<Integer> daysOfMonth;

    /**
     * <p>Specifies whether to check new check items by default when new check items are added to the selected regulations. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enabled.</li>
     * <li><strong>false</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableAddCheck")
    public Boolean enableAddCheck;

    /**
     * <p>Specifies whether to enable automatic periodic detection. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enabled.</li>
     * <li><strong>false</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableAutoCheck")
    public Boolean enableAutoCheck;

    /**
     * <p>The timestamp of the end time. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The interval between the start timestamp and the end timestamp cannot exceed <strong>7</strong> days.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("EndTime")
    public Integer endTime;

    /**
     * <p>The end time of the policy execution.</p>
     * 
     * <strong>example:</strong>
     * <p>32399</p>
     */
    @NameInMap("EndTimeSeconds")
    public Integer endTimeSeconds;

    /**
     * <p>The frequency type. Valid values:</p>
     * <ul>
     * <li>DAILY: Daily.</li>
     * <li>WEEKLY: Weekly.</li>
     * <li>MONTHLY: Monthly.</li>
     * <li>6HOURLY: Every 6 hours.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DAILY</p>
     */
    @NameInMap("Frequency")
    public String frequency;

    /**
     * <p>The list of check items removed from the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CheckId&quot;:&quot;3&quot;,&quot;SectionId&quot;:513}]</p>
     */
    @NameInMap("RemovedCheck")
    public java.util.List<CreateCheckConfigShrinkRequestRemovedCheck> removedCheck;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1766185894104xxx</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The timestamp of the start time. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The interval between the start timestamp and the end timestamp cannot exceed <strong>7</strong> days.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("StartTime")
    public Integer startTime;

    /**
     * <p>The start time of the policy execution.</p>
     * 
     * <strong>example:</strong>
     * <p>25200</p>
     */
    @NameInMap("StartTimeSeconds")
    public Integer startTimeSeconds;

    /**
     * <p>The policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom baseline policy</p>
     */
    @NameInMap("StrategyName")
    public String strategyName;

    /**
     * <p>Specifies whether to use the automatically generated system configuration. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SystemConfig")
    public Boolean systemConfig;

    /**
     * <p>This parameter is not required.</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The list of cloud service providers.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ALIYUN&quot;]</p>
     */
    @NameInMap("Vendors")
    public java.util.List<String> vendors;

    public static CreateCheckConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCheckConfigShrinkRequest self = new CreateCheckConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateCheckConfigShrinkRequest setAddedCheck(java.util.List<CreateCheckConfigShrinkRequestAddedCheck> addedCheck) {
        this.addedCheck = addedCheck;
        return this;
    }
    public java.util.List<CreateCheckConfigShrinkRequestAddedCheck> getAddedCheck() {
        return this.addedCheck;
    }

    public CreateCheckConfigShrinkRequest setConfigRequirementIdsShrink(String configRequirementIdsShrink) {
        this.configRequirementIdsShrink = configRequirementIdsShrink;
        return this;
    }
    public String getConfigRequirementIdsShrink() {
        return this.configRequirementIdsShrink;
    }

    public CreateCheckConfigShrinkRequest setConfigStandardIdsShrink(String configStandardIdsShrink) {
        this.configStandardIdsShrink = configStandardIdsShrink;
        return this;
    }
    public String getConfigStandardIdsShrink() {
        return this.configStandardIdsShrink;
    }

    public CreateCheckConfigShrinkRequest setCycleDays(java.util.List<Integer> cycleDays) {
        this.cycleDays = cycleDays;
        return this;
    }
    public java.util.List<Integer> getCycleDays() {
        return this.cycleDays;
    }

    public CreateCheckConfigShrinkRequest setDaysOfMonth(java.util.List<Integer> daysOfMonth) {
        this.daysOfMonth = daysOfMonth;
        return this;
    }
    public java.util.List<Integer> getDaysOfMonth() {
        return this.daysOfMonth;
    }

    public CreateCheckConfigShrinkRequest setEnableAddCheck(Boolean enableAddCheck) {
        this.enableAddCheck = enableAddCheck;
        return this;
    }
    public Boolean getEnableAddCheck() {
        return this.enableAddCheck;
    }

    public CreateCheckConfigShrinkRequest setEnableAutoCheck(Boolean enableAutoCheck) {
        this.enableAutoCheck = enableAutoCheck;
        return this;
    }
    public Boolean getEnableAutoCheck() {
        return this.enableAutoCheck;
    }

    public CreateCheckConfigShrinkRequest setEndTime(Integer endTime) {
        this.endTime = endTime;
        return this;
    }
    public Integer getEndTime() {
        return this.endTime;
    }

    public CreateCheckConfigShrinkRequest setEndTimeSeconds(Integer endTimeSeconds) {
        this.endTimeSeconds = endTimeSeconds;
        return this;
    }
    public Integer getEndTimeSeconds() {
        return this.endTimeSeconds;
    }

    public CreateCheckConfigShrinkRequest setFrequency(String frequency) {
        this.frequency = frequency;
        return this;
    }
    public String getFrequency() {
        return this.frequency;
    }

    public CreateCheckConfigShrinkRequest setRemovedCheck(java.util.List<CreateCheckConfigShrinkRequestRemovedCheck> removedCheck) {
        this.removedCheck = removedCheck;
        return this;
    }
    public java.util.List<CreateCheckConfigShrinkRequestRemovedCheck> getRemovedCheck() {
        return this.removedCheck;
    }

    public CreateCheckConfigShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateCheckConfigShrinkRequest setStartTime(Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    public Integer getStartTime() {
        return this.startTime;
    }

    public CreateCheckConfigShrinkRequest setStartTimeSeconds(Integer startTimeSeconds) {
        this.startTimeSeconds = startTimeSeconds;
        return this;
    }
    public Integer getStartTimeSeconds() {
        return this.startTimeSeconds;
    }

    public CreateCheckConfigShrinkRequest setStrategyName(String strategyName) {
        this.strategyName = strategyName;
        return this;
    }
    public String getStrategyName() {
        return this.strategyName;
    }

    public CreateCheckConfigShrinkRequest setSystemConfig(Boolean systemConfig) {
        this.systemConfig = systemConfig;
        return this;
    }
    public Boolean getSystemConfig() {
        return this.systemConfig;
    }

    public CreateCheckConfigShrinkRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateCheckConfigShrinkRequest setVendors(java.util.List<String> vendors) {
        this.vendors = vendors;
        return this;
    }
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

    public static class CreateCheckConfigShrinkRequestAddedCheck extends TeaModel {
        /**
         * <p>The ID of the check item.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the check item ID.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("CheckId")
        public Long checkId;

        /**
         * <p>The section ID of the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>513</p>
         */
        @NameInMap("SectionId")
        public Long sectionId;

        public static CreateCheckConfigShrinkRequestAddedCheck build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigShrinkRequestAddedCheck self = new CreateCheckConfigShrinkRequestAddedCheck();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigShrinkRequestAddedCheck setCheckId(Long checkId) {
            this.checkId = checkId;
            return this;
        }
        public Long getCheckId() {
            return this.checkId;
        }

        public CreateCheckConfigShrinkRequestAddedCheck setSectionId(Long sectionId) {
            this.sectionId = sectionId;
            return this;
        }
        public Long getSectionId() {
            return this.sectionId;
        }

    }

    public static class CreateCheckConfigShrinkRequestRemovedCheck extends TeaModel {
        /**
         * <p>The ID of the check item.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the check item ID.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("CheckId")
        public Long checkId;

        /**
         * <p>The section ID of the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>513</p>
         */
        @NameInMap("SectionId")
        public Long sectionId;

        public static CreateCheckConfigShrinkRequestRemovedCheck build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigShrinkRequestRemovedCheck self = new CreateCheckConfigShrinkRequestRemovedCheck();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigShrinkRequestRemovedCheck setCheckId(Long checkId) {
            this.checkId = checkId;
            return this;
        }
        public Long getCheckId() {
            return this.checkId;
        }

        public CreateCheckConfigShrinkRequestRemovedCheck setSectionId(Long sectionId) {
            this.sectionId = sectionId;
            return this;
        }
        public Long getSectionId() {
            return this.sectionId;
        }

    }

}
