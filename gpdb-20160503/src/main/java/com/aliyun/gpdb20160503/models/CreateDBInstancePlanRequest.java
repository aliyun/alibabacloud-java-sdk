// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateDBInstancePlanRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the IDs of all AnalyticDB for PostgreSQL instances in a specific region.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-bp12ga6v69h86****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The detailed information about the execution plan. The value must be in JSON format. The content must be adjusted based on the values of the <strong>PlanType</strong> and <strong>PlanScheduleType</strong> parameters. For more information, see the following supplementary instructions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;pause&quot;:{&quot;planCronTime&quot;:&quot;0 0 12 1/1 * ? &quot;},&quot;resume&quot;:{&quot;planCronTime&quot;:&quot;0 0 0 1/1 * ? &quot;}}</p>
     */
    @NameInMap("PlanConfig")
    public String planConfig;

    /**
     * <p>The description of the plan.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a test plan</p>
     */
    @NameInMap("PlanDesc")
    public String planDesc;

    /**
     * <p>The end time of the plan. The end time must be later than the start time. Specify the time in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time must be in UTC.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required only when <strong>PlanScheduleType</strong> is set to <strong>Regular</strong>.</li>
     * <li>This parameter is optional. If you do not specify an end time, the plan stops when the cycle ends.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2023-04-17T23:00:00Z</p>
     */
    @NameInMap("PlanEndDate")
    public String planEndDate;

    /**
     * <p>The name of the plan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-plan</p>
     */
    @NameInMap("PlanName")
    public String planName;

    /**
     * <p>The execution mode of the plan. Valid values:</p>
     * <ul>
     * <li><strong>Postpone</strong>: execute later.</li>
     * <li><strong>Regular</strong>: periodic execution.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Regular</p>
     */
    @NameInMap("PlanScheduleType")
    public String planScheduleType;

    /**
     * <p>The start time of the plan. Specify the time in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time must be in UTC.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required only when <strong>PlanScheduleType</strong> is set to <strong>Regular</strong>.</li>
     * <li>If you do not specify this parameter, the current time is used by default.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2022-04-17T23:00:00Z</p>
     */
    @NameInMap("PlanStartDate")
    public String planStartDate;

    /**
     * <p>The type of the plan. Valid values:</p>
     * <ul>
     * <li><strong>PauseResume</strong>: automatic start and stop.</li>
     * <li><strong>Resize</strong>: instance upgrade/downgrade, which increases or decreases the number of compute nodes.</li>
     * <li><strong>ModifySpec</strong>: specification change, which changes the node specifications.</li>
     * <li><strong>InPlaceModifySpec</strong>: in-place elastic scaling, which scales the compute resources on the local node without changing the base specifications.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>Instance upgrade/downgrade is supported only for instances in Serverless mode.</li>
     * <li>Specification changes are supported only for instances in elastic storage mode.</li>
     * <li>In-place elastic scaling is supported only for high availability (HA) instances in elastic storage mode.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PauseResume</p>
     */
    @NameInMap("PlanType")
    public String planType;

    public static CreateDBInstancePlanRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDBInstancePlanRequest self = new CreateDBInstancePlanRequest();
        return TeaModel.build(map, self);
    }

    public CreateDBInstancePlanRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateDBInstancePlanRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDBInstancePlanRequest setPlanConfig(String planConfig) {
        this.planConfig = planConfig;
        return this;
    }
    public String getPlanConfig() {
        return this.planConfig;
    }

    public CreateDBInstancePlanRequest setPlanDesc(String planDesc) {
        this.planDesc = planDesc;
        return this;
    }
    public String getPlanDesc() {
        return this.planDesc;
    }

    public CreateDBInstancePlanRequest setPlanEndDate(String planEndDate) {
        this.planEndDate = planEndDate;
        return this;
    }
    public String getPlanEndDate() {
        return this.planEndDate;
    }

    public CreateDBInstancePlanRequest setPlanName(String planName) {
        this.planName = planName;
        return this;
    }
    public String getPlanName() {
        return this.planName;
    }

    public CreateDBInstancePlanRequest setPlanScheduleType(String planScheduleType) {
        this.planScheduleType = planScheduleType;
        return this;
    }
    public String getPlanScheduleType() {
        return this.planScheduleType;
    }

    public CreateDBInstancePlanRequest setPlanStartDate(String planStartDate) {
        this.planStartDate = planStartDate;
        return this;
    }
    public String getPlanStartDate() {
        return this.planStartDate;
    }

    public CreateDBInstancePlanRequest setPlanType(String planType) {
        this.planType = planType;
        return this;
    }
    public String getPlanType() {
        return this.planType;
    }

}
