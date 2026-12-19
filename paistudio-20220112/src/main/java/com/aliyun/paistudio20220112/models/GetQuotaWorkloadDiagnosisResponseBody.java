// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class GetQuotaWorkloadDiagnosisResponseBody extends TeaModel {
    /**
     * <p>The diagnostic information.</p>
     */
    @NameInMap("Diagnosis")
    public GetQuotaWorkloadDiagnosisResponseBodyDiagnosis diagnosis;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>18D5A1C6-14B8-545E-8408-0A7DDB4C6B5E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The scheduling diagnostic information.</p>
     */
    @NameInMap("SchedulingDiagnosis")
    public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis schedulingDiagnosis;

    public static GetQuotaWorkloadDiagnosisResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaWorkloadDiagnosisResponseBody self = new GetQuotaWorkloadDiagnosisResponseBody();
        return TeaModel.build(map, self);
    }

    public GetQuotaWorkloadDiagnosisResponseBody setDiagnosis(GetQuotaWorkloadDiagnosisResponseBodyDiagnosis diagnosis) {
        this.diagnosis = diagnosis;
        return this;
    }
    public GetQuotaWorkloadDiagnosisResponseBodyDiagnosis getDiagnosis() {
        return this.diagnosis;
    }

    public GetQuotaWorkloadDiagnosisResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetQuotaWorkloadDiagnosisResponseBody setSchedulingDiagnosis(GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis schedulingDiagnosis) {
        this.schedulingDiagnosis = schedulingDiagnosis;
        return this;
    }
    public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis getSchedulingDiagnosis() {
        return this.schedulingDiagnosis;
    }

    public static class GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis extends TeaModel {
        @NameInMap("AncestorQuotaLimit")
        public ResourceDiagnosisDetail ancestorQuotaLimit;

        @NameInMap("QueueStrategyLimit")
        public ResourceDiagnosisDetail queueStrategyLimit;

        @NameInMap("SelfQuotaLimit")
        public ResourceDiagnosisDetail selfQuotaLimit;

        @NameInMap("UserLimit")
        public ResourceDiagnosisDetail userLimit;

        public static GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis self = new GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis();
            return TeaModel.build(map, self);
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis setAncestorQuotaLimit(ResourceDiagnosisDetail ancestorQuotaLimit) {
            this.ancestorQuotaLimit = ancestorQuotaLimit;
            return this;
        }
        public ResourceDiagnosisDetail getAncestorQuotaLimit() {
            return this.ancestorQuotaLimit;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis setQueueStrategyLimit(ResourceDiagnosisDetail queueStrategyLimit) {
            this.queueStrategyLimit = queueStrategyLimit;
            return this;
        }
        public ResourceDiagnosisDetail getQueueStrategyLimit() {
            return this.queueStrategyLimit;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis setSelfQuotaLimit(ResourceDiagnosisDetail selfQuotaLimit) {
            this.selfQuotaLimit = selfQuotaLimit;
            return this;
        }
        public ResourceDiagnosisDetail getSelfQuotaLimit() {
            return this.selfQuotaLimit;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis setUserLimit(ResourceDiagnosisDetail userLimit) {
            this.userLimit = userLimit;
            return this;
        }
        public ResourceDiagnosisDetail getUserLimit() {
            return this.userLimit;
        }

    }

    public static class GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis extends TeaModel {
        @NameInMap("AvailableNodeNames")
        public java.util.List<String> availableNodeNames;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SchedulableNum")
        public Integer schedulableNum;

        /**
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TaskNum")
        public Integer taskNum;

        @NameInMap("TotalNodes")
        public java.util.List<NodeSnapshot> totalNodes;

        @NameInMap("UnschedulableNodes")
        public java.util.List<UnschedulableNodeDetail> unschedulableNodes;

        public static GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis self = new GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis();
            return TeaModel.build(map, self);
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis setAvailableNodeNames(java.util.List<String> availableNodeNames) {
            this.availableNodeNames = availableNodeNames;
            return this;
        }
        public java.util.List<String> getAvailableNodeNames() {
            return this.availableNodeNames;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis setSchedulableNum(Integer schedulableNum) {
            this.schedulableNum = schedulableNum;
            return this;
        }
        public Integer getSchedulableNum() {
            return this.schedulableNum;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis setTaskNum(Integer taskNum) {
            this.taskNum = taskNum;
            return this;
        }
        public Integer getTaskNum() {
            return this.taskNum;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis setTotalNodes(java.util.List<NodeSnapshot> totalNodes) {
            this.totalNodes = totalNodes;
            return this;
        }
        public java.util.List<NodeSnapshot> getTotalNodes() {
            return this.totalNodes;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis setUnschedulableNodes(java.util.List<UnschedulableNodeDetail> unschedulableNodes) {
            this.unschedulableNodes = unschedulableNodes;
            return this;
        }
        public java.util.List<UnschedulableNodeDetail> getUnschedulableNodes() {
            return this.unschedulableNodes;
        }

    }

    public static class GetQuotaWorkloadDiagnosisResponseBodyDiagnosis extends TeaModel {
        /**
         * <p>The resource diagnostic information.</p>
         */
        @NameInMap("ResourceDiagnosis")
        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis resourceDiagnosis;

        @NameInMap("SchedulingDiagnosis")
        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis schedulingDiagnosis;

        /**
         * <p>The workload ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc123434555</p>
         */
        @NameInMap("WorkloadId")
        public String workloadId;

        public static GetQuotaWorkloadDiagnosisResponseBodyDiagnosis build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaWorkloadDiagnosisResponseBodyDiagnosis self = new GetQuotaWorkloadDiagnosisResponseBodyDiagnosis();
            return TeaModel.build(map, self);
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosis setResourceDiagnosis(GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis resourceDiagnosis) {
            this.resourceDiagnosis = resourceDiagnosis;
            return this;
        }
        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisResourceDiagnosis getResourceDiagnosis() {
            return this.resourceDiagnosis;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosis setSchedulingDiagnosis(GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis schedulingDiagnosis) {
            this.schedulingDiagnosis = schedulingDiagnosis;
            return this;
        }
        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosisSchedulingDiagnosis getSchedulingDiagnosis() {
            return this.schedulingDiagnosis;
        }

        public GetQuotaWorkloadDiagnosisResponseBodyDiagnosis setWorkloadId(String workloadId) {
            this.workloadId = workloadId;
            return this;
        }
        public String getWorkloadId() {
            return this.workloadId;
        }

    }

    public static class GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis extends TeaModel {
        /**
         * <p>The names of available nodes.</p>
         */
        @NameInMap("AvailableNodeNames")
        public java.util.List<String> availableNodeNames;

        /**
         * <p>The number of schedulable instances.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SchedulableNum")
        public Integer schedulableNum;

        /**
         * <p>The number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("TaskNum")
        public Integer taskNum;

        /**
         * <p>The information about all nodes.</p>
         */
        @NameInMap("TotalNodes")
        public java.util.List<NodeSnapshot> totalNodes;

        /**
         * <p>The information about unschedulable nodes.</p>
         */
        @NameInMap("UnschedulableNodes")
        public java.util.List<UnschedulableNodeDetail> unschedulableNodes;

        public static GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis self = new GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis();
            return TeaModel.build(map, self);
        }

        public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis setAvailableNodeNames(java.util.List<String> availableNodeNames) {
            this.availableNodeNames = availableNodeNames;
            return this;
        }
        public java.util.List<String> getAvailableNodeNames() {
            return this.availableNodeNames;
        }

        public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis setSchedulableNum(Integer schedulableNum) {
            this.schedulableNum = schedulableNum;
            return this;
        }
        public Integer getSchedulableNum() {
            return this.schedulableNum;
        }

        public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis setTaskNum(Integer taskNum) {
            this.taskNum = taskNum;
            return this;
        }
        public Integer getTaskNum() {
            return this.taskNum;
        }

        public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis setTotalNodes(java.util.List<NodeSnapshot> totalNodes) {
            this.totalNodes = totalNodes;
            return this;
        }
        public java.util.List<NodeSnapshot> getTotalNodes() {
            return this.totalNodes;
        }

        public GetQuotaWorkloadDiagnosisResponseBodySchedulingDiagnosis setUnschedulableNodes(java.util.List<UnschedulableNodeDetail> unschedulableNodes) {
            this.unschedulableNodes = unschedulableNodes;
            return this;
        }
        public java.util.List<UnschedulableNodeDetail> getUnschedulableNodes() {
            return this.unschedulableNodes;
        }

    }

}
