// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class EventRedeployInstanceRequest extends TeaModel {
    /**
     * <p>The ID of the system event.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e-d71ff150945b9c02eb6ebc0016328468</p>
     */
    @NameInMap("EventId")
    public String eventId;

    /**
     * <p>The O&amp;M task type. Valid values:</p>
     * <ul>
     * <li>immediate: Executes the task immediately.</li>
     * <li>scheduled: Executes the task at a scheduled time.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>immediate</p>
     */
    @NameInMap("OpsType")
    public String opsType;

    /**
     * <p><strong>[Deprecated]</strong> The scheduled execution time. The value is a timestamp in milliseconds. This parameter is required when OpsType is set to scheduled. Use PlanUtcTime instead.</p>
     * 
     * <strong>example:</strong>
     * <p>1742452232000</p>
     */
    @NameInMap("PlanTime")
    public Long planTime;

    /**
     * <p>The scheduled execution time in UTC. The format is YYYY-MM-DDThh:mm:ssZ. This parameter is required when OpsType is set to scheduled. If both PlanUtcTime and PlanTime are specified, PlanUtcTime takes precedence.</p>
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
     * <p>i-55qi8m11rr53c4i964md8a00l</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    public static EventRedeployInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        EventRedeployInstanceRequest self = new EventRedeployInstanceRequest();
        return TeaModel.build(map, self);
    }

    public EventRedeployInstanceRequest setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }
    public String getEventId() {
        return this.eventId;
    }

    public EventRedeployInstanceRequest setOpsType(String opsType) {
        this.opsType = opsType;
        return this;
    }
    public String getOpsType() {
        return this.opsType;
    }

    public EventRedeployInstanceRequest setPlanTime(Long planTime) {
        this.planTime = planTime;
        return this;
    }
    public Long getPlanTime() {
        return this.planTime;
    }

    public EventRedeployInstanceRequest setPlanUtcTime(String planUtcTime) {
        this.planUtcTime = planUtcTime;
        return this;
    }
    public String getPlanUtcTime() {
        return this.planUtcTime;
    }

    public EventRedeployInstanceRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

}
