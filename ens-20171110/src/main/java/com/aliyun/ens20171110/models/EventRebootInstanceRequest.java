// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class EventRebootInstanceRequest extends TeaModel {
    /**
     * <p>The ID of the system event.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e-9d992570200d86b9126d78aa8c37b54b</p>
     */
    @NameInMap("EventId")
    public String eventId;

    /**
     * <p>The type of the O&amp;M task. Valid values:</p>
     * <ul>
     * <li><p>immediate: Executes the task immediately.</p>
     * </li>
     * <li><p>scheduled: Executes the task at a scheduled time.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>immediate</p>
     */
    @NameInMap("OpsType")
    public String opsType;

    /**
     * <p>The scheduled execution time. The value is a timestamp in milliseconds. This parameter is required when OpsType is set to scheduled. <strong>[Deprecated]</strong> Use PlanUtcTime instead.</p>
     * 
     * <strong>example:</strong>
     * <p>1742452232000</p>
     */
    @NameInMap("PlanTime")
    public Long planTime;

    /**
     * <p>The scheduled execution time in UTC. The format is YYYY-MM-DDThh:mm:ssZ.
     * If both this parameter and PlanTime are specified, PlanUtcTime takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-03-20T15:42:09Z</p>
     */
    @NameInMap("PlanUtcTime")
    public String planUtcTime;

    /**
     * <p>The ID of the resource.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>i-5****</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    public static EventRebootInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        EventRebootInstanceRequest self = new EventRebootInstanceRequest();
        return TeaModel.build(map, self);
    }

    public EventRebootInstanceRequest setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }
    public String getEventId() {
        return this.eventId;
    }

    public EventRebootInstanceRequest setOpsType(String opsType) {
        this.opsType = opsType;
        return this;
    }
    public String getOpsType() {
        return this.opsType;
    }

    public EventRebootInstanceRequest setPlanTime(Long planTime) {
        this.planTime = planTime;
        return this;
    }
    public Long getPlanTime() {
        return this.planTime;
    }

    public EventRebootInstanceRequest setPlanUtcTime(String planUtcTime) {
        this.planUtcTime = planUtcTime;
        return this;
    }
    public String getPlanUtcTime() {
        return this.planUtcTime;
    }

    public EventRebootInstanceRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

}
