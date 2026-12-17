// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class BatchEventRebootInstanceRequest extends TeaModel {
    /**
     * <p>The list of events.</p>
     */
    @NameInMap("EventInfos")
    public java.util.List<BatchEventRebootInstanceRequestEventInfos> eventInfos;

    public static BatchEventRebootInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchEventRebootInstanceRequest self = new BatchEventRebootInstanceRequest();
        return TeaModel.build(map, self);
    }

    public BatchEventRebootInstanceRequest setEventInfos(java.util.List<BatchEventRebootInstanceRequestEventInfos> eventInfos) {
        this.eventInfos = eventInfos;
        return this;
    }
    public java.util.List<BatchEventRebootInstanceRequestEventInfos> getEventInfos() {
        return this.eventInfos;
    }

    public static class BatchEventRebootInstanceRequestEventInfos extends TeaModel {
        /**
         * <p>The ID of the system event.</p>
         * 
         * <strong>example:</strong>
         * <p>e-4452cec5a8f8eb9b2879a054207687d6</p>
         */
        @NameInMap("EventId")
        public String eventId;

        /**
         * <p>The type of the O&amp;M task. Valid values:</p>
         * <ul>
         * <li><p>immediate: Executes the task immediately.</p>
         * </li>
         * <li><p>scheduled: Executes the task on a schedule.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>immediate</p>
         */
        @NameInMap("OpsType")
        public String opsType;

        /**
         * <p>The scheduled execution time, which is a timestamp in milliseconds. This parameter is required when OpsType is set to scheduled. This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>1742452232000</p>
         */
        @NameInMap("PlanTime")
        public Long planTime;

        /**
         * <p>The scheduled execution time in UTC. The format is YYYY-MM-DDThh:mm:ssZ. If both this parameter and PlanTime are specified, PlanUtcTime takes precedence.</p>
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
         * <p>n-54hi3ffi63zrjt4wzx9mepeyh</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        public static BatchEventRebootInstanceRequestEventInfos build(java.util.Map<String, ?> map) throws Exception {
            BatchEventRebootInstanceRequestEventInfos self = new BatchEventRebootInstanceRequestEventInfos();
            return TeaModel.build(map, self);
        }

        public BatchEventRebootInstanceRequestEventInfos setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

        public BatchEventRebootInstanceRequestEventInfos setOpsType(String opsType) {
            this.opsType = opsType;
            return this;
        }
        public String getOpsType() {
            return this.opsType;
        }

        public BatchEventRebootInstanceRequestEventInfos setPlanTime(Long planTime) {
            this.planTime = planTime;
            return this;
        }
        public Long getPlanTime() {
            return this.planTime;
        }

        public BatchEventRebootInstanceRequestEventInfos setPlanUtcTime(String planUtcTime) {
            this.planUtcTime = planUtcTime;
            return this;
        }
        public String getPlanUtcTime() {
            return this.planUtcTime;
        }

        public BatchEventRebootInstanceRequestEventInfos setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

}
