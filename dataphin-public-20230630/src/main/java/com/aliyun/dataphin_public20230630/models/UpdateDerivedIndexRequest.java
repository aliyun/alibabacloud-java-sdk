// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDerivedIndexRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Specify at least one field to modify. Unspecified fields retain their original values. Example: {&quot;MetricDefinition&quot;:&quot;Statistics by actual paid amount&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateDerivedIndexRequestCommand command;

    /**
     * <p>Required. The ID of a single automatically calculated derived metric. Obtain this value from Data.Items[].DerivedIndexId in the response of BatchCreateDerivedIndexes or from ListDerivedIndex.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223556</p>
     */
    @NameInMap("DerivedIndexId")
    public Long derivedIndexId;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateDerivedIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDerivedIndexRequest self = new UpdateDerivedIndexRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDerivedIndexRequest setCommand(UpdateDerivedIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateDerivedIndexRequestCommand getCommand() {
        return this.command;
    }

    public UpdateDerivedIndexRequest setDerivedIndexId(Long derivedIndexId) {
        this.derivedIndexId = derivedIndexId;
        return this;
    }
    public Long getDerivedIndexId() {
        return this.derivedIndexId;
    }

    public UpdateDerivedIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateDerivedIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateDerivedIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateDerivedIndexRequestCommandParents extends TeaModel {
        /**
         * <p>Required for each source. Pass the corresponding Parents[].AtomicIndexId returned by GetDerivedIndexOptions. Each source can appear only once. For derived atomic metrics, you must specify the actual source IDs separately.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("AtomicIndexId")
        public Long atomicIndexId;

        /**
         * <p>You can select at most one business filter for each source. You can only use a BizConditionId from the BizConditions list of the same source. If Parents is provided, leaving this field empty or omitting the source clears its original filter.</p>
         * 
         * <strong>example:</strong>
         * <p>223544</p>
         */
        @NameInMap("BizConditionId")
        public Long bizConditionId;

        public static UpdateDerivedIndexRequestCommandParents build(java.util.Map<String, ?> map) throws Exception {
            UpdateDerivedIndexRequestCommandParents self = new UpdateDerivedIndexRequestCommandParents();
            return TeaModel.build(map, self);
        }

        public UpdateDerivedIndexRequestCommandParents setAtomicIndexId(Long atomicIndexId) {
            this.atomicIndexId = atomicIndexId;
            return this;
        }
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        public UpdateDerivedIndexRequestCommandParents setBizConditionId(Long bizConditionId) {
            this.bizConditionId = bizConditionId;
            return this;
        }
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

    }

    public static class UpdateDerivedIndexRequestCommandSchedule extends TeaModel {
        /**
         * <p>Optional. The cron expression for scheduling the derived metric. It must match the scheduling period set in this request. If the period is not modified, it must match the original period. If omitted, the original expression is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 0 * * ?</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>Optional. The scheduling period of the derived metric. Valid values:</p>
         * <ul>
         * <li>DAILY: Daily.</li>
         * <li>HOURLY: Hourly.</li>
         * <li>MINUTELY: Minutely.
         * When adjusting the period, you must also provide a CronExpression that matches the new period. If omitted, the original period is retained.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DAILY</p>
         */
        @NameInMap("ScheduleIntervalType")
        public String scheduleIntervalType;

        public static UpdateDerivedIndexRequestCommandSchedule build(java.util.Map<String, ?> map) throws Exception {
            UpdateDerivedIndexRequestCommandSchedule self = new UpdateDerivedIndexRequestCommandSchedule();
            return TeaModel.build(map, self);
        }

        public UpdateDerivedIndexRequestCommandSchedule setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public UpdateDerivedIndexRequestCommandSchedule setScheduleIntervalType(String scheduleIntervalType) {
            this.scheduleIntervalType = scheduleIntervalType;
            return this;
        }
        public String getScheduleIntervalType() {
            return this.scheduleIntervalType;
        }

    }

    public static class UpdateDerivedIndexRequestCommand extends TeaModel {
        /**
         * <p>Optional. The business meaning of the metric. If omitted, the current description is retained. Maximum length: 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Debug c21c3ac0ad</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still provide other required parameters. Maximum length: 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Update c21c3ac0ad</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. The business definition of the metric, such as &quot;Statistics by actual paid amount of orders, excluding refunds&quot;. This field is not used for calculation. Maximum length: 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Definition c21c3ac0ad</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        /**
         * <p>Optional. If omitted, the original filters are retained. If provided, it replaces the filters for all sources. An empty array [] clears all filters, and sources not listed will also have their filters cleared. This does not change dimensions and statistical paths.</p>
         */
        @NameInMap("Parents")
        public java.util.List<UpdateDerivedIndexRequestCommandParents> parents;

        /**
         * <p>Optional. Updates the existing scheduling configuration as needed. Omitted sub-fields retain their original values. You must provide at least one scheduling field to modify the schedule.</p>
         */
        @NameInMap("Schedule")
        public UpdateDerivedIndexRequestCommandSchedule schedule;

        public static UpdateDerivedIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateDerivedIndexRequestCommand self = new UpdateDerivedIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateDerivedIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateDerivedIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateDerivedIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        public UpdateDerivedIndexRequestCommand setParents(java.util.List<UpdateDerivedIndexRequestCommandParents> parents) {
            this.parents = parents;
            return this;
        }
        public java.util.List<UpdateDerivedIndexRequestCommandParents> getParents() {
            return this.parents;
        }

        public UpdateDerivedIndexRequestCommand setSchedule(UpdateDerivedIndexRequestCommandSchedule schedule) {
            this.schedule = schedule;
            return this;
        }
        public UpdateDerivedIndexRequestCommandSchedule getSchedule() {
            return this.schedule;
        }

    }

}
