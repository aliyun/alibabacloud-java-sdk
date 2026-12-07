// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateCheckConfigRequest extends TeaModel {
    /**
     * <p>The list of check items added to the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CheckId&quot;:&quot;3&quot;,&quot;SectionId&quot;:513}]</p>
     */
    @NameInMap("AddedCheck")
    public java.util.List<CreateCheckConfigRequestAddedCheck> addedCheck;

    /**
     * <p>Configures the check policy by using the specified regulation IDs.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckResult~~">ListCheckResult</a> operation to obtain the regulation IDs. If the ConfigStandardIds parameter is configured, this parameter does not take effect.</p>
     * </blockquote>
     */
    @NameInMap("ConfigRequirementIds")
    public CreateCheckConfigRequestConfigRequirementIds configRequirementIds;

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
    public CreateCheckConfigRequestConfigStandardIds configStandardIds;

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
    public java.util.List<CreateCheckConfigRequestRemovedCheck> removedCheck;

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

    public static CreateCheckConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCheckConfigRequest self = new CreateCheckConfigRequest();
        return TeaModel.build(map, self);
    }

    public CreateCheckConfigRequest setAddedCheck(java.util.List<CreateCheckConfigRequestAddedCheck> addedCheck) {
        this.addedCheck = addedCheck;
        return this;
    }
    public java.util.List<CreateCheckConfigRequestAddedCheck> getAddedCheck() {
        return this.addedCheck;
    }

    public CreateCheckConfigRequest setConfigRequirementIds(CreateCheckConfigRequestConfigRequirementIds configRequirementIds) {
        this.configRequirementIds = configRequirementIds;
        return this;
    }
    public CreateCheckConfigRequestConfigRequirementIds getConfigRequirementIds() {
        return this.configRequirementIds;
    }

    public CreateCheckConfigRequest setConfigStandardIds(CreateCheckConfigRequestConfigStandardIds configStandardIds) {
        this.configStandardIds = configStandardIds;
        return this;
    }
    public CreateCheckConfigRequestConfigStandardIds getConfigStandardIds() {
        return this.configStandardIds;
    }

    public CreateCheckConfigRequest setCycleDays(java.util.List<Integer> cycleDays) {
        this.cycleDays = cycleDays;
        return this;
    }
    public java.util.List<Integer> getCycleDays() {
        return this.cycleDays;
    }

    public CreateCheckConfigRequest setDaysOfMonth(java.util.List<Integer> daysOfMonth) {
        this.daysOfMonth = daysOfMonth;
        return this;
    }
    public java.util.List<Integer> getDaysOfMonth() {
        return this.daysOfMonth;
    }

    public CreateCheckConfigRequest setEnableAddCheck(Boolean enableAddCheck) {
        this.enableAddCheck = enableAddCheck;
        return this;
    }
    public Boolean getEnableAddCheck() {
        return this.enableAddCheck;
    }

    public CreateCheckConfigRequest setEnableAutoCheck(Boolean enableAutoCheck) {
        this.enableAutoCheck = enableAutoCheck;
        return this;
    }
    public Boolean getEnableAutoCheck() {
        return this.enableAutoCheck;
    }

    public CreateCheckConfigRequest setEndTime(Integer endTime) {
        this.endTime = endTime;
        return this;
    }
    public Integer getEndTime() {
        return this.endTime;
    }

    public CreateCheckConfigRequest setEndTimeSeconds(Integer endTimeSeconds) {
        this.endTimeSeconds = endTimeSeconds;
        return this;
    }
    public Integer getEndTimeSeconds() {
        return this.endTimeSeconds;
    }

    public CreateCheckConfigRequest setFrequency(String frequency) {
        this.frequency = frequency;
        return this;
    }
    public String getFrequency() {
        return this.frequency;
    }

    public CreateCheckConfigRequest setRemovedCheck(java.util.List<CreateCheckConfigRequestRemovedCheck> removedCheck) {
        this.removedCheck = removedCheck;
        return this;
    }
    public java.util.List<CreateCheckConfigRequestRemovedCheck> getRemovedCheck() {
        return this.removedCheck;
    }

    public CreateCheckConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateCheckConfigRequest setStartTime(Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    public Integer getStartTime() {
        return this.startTime;
    }

    public CreateCheckConfigRequest setStartTimeSeconds(Integer startTimeSeconds) {
        this.startTimeSeconds = startTimeSeconds;
        return this;
    }
    public Integer getStartTimeSeconds() {
        return this.startTimeSeconds;
    }

    public CreateCheckConfigRequest setStrategyName(String strategyName) {
        this.strategyName = strategyName;
        return this;
    }
    public String getStrategyName() {
        return this.strategyName;
    }

    public CreateCheckConfigRequest setSystemConfig(Boolean systemConfig) {
        this.systemConfig = systemConfig;
        return this;
    }
    public Boolean getSystemConfig() {
        return this.systemConfig;
    }

    public CreateCheckConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateCheckConfigRequest setVendors(java.util.List<String> vendors) {
        this.vendors = vendors;
        return this;
    }
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

    public static class CreateCheckConfigRequestAddedCheck extends TeaModel {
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

        public static CreateCheckConfigRequestAddedCheck build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigRequestAddedCheck self = new CreateCheckConfigRequestAddedCheck();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigRequestAddedCheck setCheckId(Long checkId) {
            this.checkId = checkId;
            return this;
        }
        public Long getCheckId() {
            return this.checkId;
        }

        public CreateCheckConfigRequestAddedCheck setSectionId(Long sectionId) {
            this.sectionId = sectionId;
            return this;
        }
        public Long getSectionId() {
            return this.sectionId;
        }

    }

    public static class CreateCheckConfigRequestConfigRequirementIds extends TeaModel {
        /**
         * <p>The regulation IDs to be added to the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[17,20,5,2,9]</p>
         */
        @NameInMap("AddIds")
        public java.util.List<Long> addIds;

        /**
         * <p>The regulation IDs to be removed from the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[1,5,29,91]</p>
         */
        @NameInMap("RemoveIds")
        public java.util.List<Long> removeIds;

        public static CreateCheckConfigRequestConfigRequirementIds build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigRequestConfigRequirementIds self = new CreateCheckConfigRequestConfigRequirementIds();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigRequestConfigRequirementIds setAddIds(java.util.List<Long> addIds) {
            this.addIds = addIds;
            return this;
        }
        public java.util.List<Long> getAddIds() {
            return this.addIds;
        }

        public CreateCheckConfigRequestConfigRequirementIds setRemoveIds(java.util.List<Long> removeIds) {
            this.removeIds = removeIds;
            return this;
        }
        public java.util.List<Long> getRemoveIds() {
            return this.removeIds;
        }

    }

    public static class CreateCheckConfigRequestConfigStandardIds extends TeaModel {
        /**
         * <p>The standard IDs to be added to the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[17,20,5,2,9]</p>
         */
        @NameInMap("AddIds")
        public java.util.List<Long> addIds;

        /**
         * <p>The standard IDs to be removed from the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>[1,5,29,91]</p>
         */
        @NameInMap("RemoveIds")
        public java.util.List<Long> removeIds;

        public static CreateCheckConfigRequestConfigStandardIds build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigRequestConfigStandardIds self = new CreateCheckConfigRequestConfigStandardIds();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigRequestConfigStandardIds setAddIds(java.util.List<Long> addIds) {
            this.addIds = addIds;
            return this;
        }
        public java.util.List<Long> getAddIds() {
            return this.addIds;
        }

        public CreateCheckConfigRequestConfigStandardIds setRemoveIds(java.util.List<Long> removeIds) {
            this.removeIds = removeIds;
            return this;
        }
        public java.util.List<Long> getRemoveIds() {
            return this.removeIds;
        }

    }

    public static class CreateCheckConfigRequestRemovedCheck extends TeaModel {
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

        public static CreateCheckConfigRequestRemovedCheck build(java.util.Map<String, ?> map) throws Exception {
            CreateCheckConfigRequestRemovedCheck self = new CreateCheckConfigRequestRemovedCheck();
            return TeaModel.build(map, self);
        }

        public CreateCheckConfigRequestRemovedCheck setCheckId(Long checkId) {
            this.checkId = checkId;
            return this;
        }
        public Long getCheckId() {
            return this.checkId;
        }

        public CreateCheckConfigRequestRemovedCheck setSectionId(Long sectionId) {
            this.sectionId = sectionId;
            return this;
        }
        public Long getSectionId() {
            return this.sectionId;
        }

    }

}
