// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class BatchEventRedeployInstanceRequest extends TeaModel {
    /**
     * <p>The list of events.</p>
     */
    @NameInMap("EventInfos")
    public java.util.List<BatchEventRedeployInstanceRequestEventInfos> eventInfos;

    public static BatchEventRedeployInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchEventRedeployInstanceRequest self = new BatchEventRedeployInstanceRequest();
        return TeaModel.build(map, self);
    }

    public BatchEventRedeployInstanceRequest setEventInfos(java.util.List<BatchEventRedeployInstanceRequestEventInfos> eventInfos) {
        this.eventInfos = eventInfos;
        return this;
    }
    public java.util.List<BatchEventRedeployInstanceRequestEventInfos> getEventInfos() {
        return this.eventInfos;
    }

    public static class BatchEventRedeployInstanceRequestEventInfos extends TeaModel {
        /**
         * <p>The ID of the system event.</p>
         * 
         * <strong>example:</strong>
         * <p>e-d71ff150945b9c02eb6ebc0016328468</p>
         */
        @NameInMap("EventId")
        public String eventId;

        /**
         * <p>The type of the O&amp;M task. Valid values:</p>
         * <ul>
         * <li>immediate: Executes the task immediately.</li>
         * <li>scheduled: Executes the task on a schedule.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1742452232000</p>
         */
        @NameInMap("OpsType")
        public String opsType;

        /**
         * <p>The scheduled execution time, which is a timestamp in milliseconds. This parameter is required when OpsType is set to scheduled. This parameter is deprecated. Use PlanUtcTime instead.</p>
         * 
         * <strong>example:</strong>
         * <p>1796083200000</p>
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
         * 
         * <strong>example:</strong>
         * <p>i-55qi8m11rr53c4i964md8a00l</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        public static BatchEventRedeployInstanceRequestEventInfos build(java.util.Map<String, ?> map) throws Exception {
            BatchEventRedeployInstanceRequestEventInfos self = new BatchEventRedeployInstanceRequestEventInfos();
            return TeaModel.build(map, self);
        }

        public BatchEventRedeployInstanceRequestEventInfos setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public BatchEventRedeployInstanceRequestEventInfos setOpsType(String opsType) {
            this.opsType = opsType;
            return this;
        }
        public String getOpsType() {
            return this.opsType;
        }

        public BatchEventRedeployInstanceRequestEventInfos setPlanTime(Long planTime) {
            this.planTime = planTime;
            return this;
        }
        public Long getPlanTime() {
            return this.planTime;
        }

        public BatchEventRedeployInstanceRequestEventInfos setPlanUtcTime(String planUtcTime) {
            this.planUtcTime = planUtcTime;
            return this;
        }
        public String getPlanUtcTime() {
            return this.planUtcTime;
        }

        public BatchEventRedeployInstanceRequestEventInfos setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

}
