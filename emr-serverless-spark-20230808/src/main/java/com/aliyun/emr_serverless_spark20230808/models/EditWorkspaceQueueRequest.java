// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class EditWorkspaceQueueRequest extends TeaModel {
    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>test queue</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The queue environment types.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;dev&quot;]</p>
     */
    @NameInMap("environments")
    public java.util.List<String> environments;

    /**
     * <p>The list of GPU models.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ecs.gn7i-c16g1.4xlarge&quot;]</p>
     */
    @NameInMap("gpuSpec")
    public java.util.List<String> gpuSpec;

    /**
     * <p>The ID of the subscription GPU quota instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1gpuexample****</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The resource specifications.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cu&quot;:20,&quot;maxCu&quot;:50,&quot;exclusive&quot;:true,&quot;minCu&quot;:10}</p>
     */
    @NameInMap("resourceSpec")
    public EditWorkspaceQueueRequestResourceSpec resourceSpec;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>w-975bcfda9625****</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    /**
     * <p>The name of the workspace queue.</p>
     * 
     * <strong>example:</strong>
     * <p>dev_queue</p>
     */
    @NameInMap("workspaceQueueName")
    public String workspaceQueueName;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static EditWorkspaceQueueRequest build(java.util.Map<String, ?> map) throws Exception {
        EditWorkspaceQueueRequest self = new EditWorkspaceQueueRequest();
        return TeaModel.build(map, self);
    }

    public EditWorkspaceQueueRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public EditWorkspaceQueueRequest setEnvironments(java.util.List<String> environments) {
        this.environments = environments;
        return this;
    }
    public java.util.List<String> getEnvironments() {
        return this.environments;
    }

    public EditWorkspaceQueueRequest setGpuSpec(java.util.List<String> gpuSpec) {
        this.gpuSpec = gpuSpec;
        return this;
    }
    public java.util.List<String> getGpuSpec() {
        return this.gpuSpec;
    }

    public EditWorkspaceQueueRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public EditWorkspaceQueueRequest setResourceSpec(EditWorkspaceQueueRequestResourceSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }
    public EditWorkspaceQueueRequestResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public EditWorkspaceQueueRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public EditWorkspaceQueueRequest setWorkspaceQueueName(String workspaceQueueName) {
        this.workspaceQueueName = workspaceQueueName;
        return this;
    }
    public String getWorkspaceQueueName() {
        return this.workspaceQueueName;
    }

    public EditWorkspaceQueueRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class EditWorkspaceQueueRequestResourceSpec extends TeaModel {
        /**
         * <p>The upper limit of resources for the workspace queue.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("cu")
        public Long cu;

        /**
         * <p>Specifies whether the CPU subqueue is declared as exclusive. If set to true, the queue reserves minCu CUs (requires 1 ≤ minCu ≤ cu or maxCu; missing or out-of-bounds values are rejected by the backend with a 400 error), and the corresponding quota is deducted from the minimum quota of the workspace root. If set to false or not provided, the minimum quota of the queue is always 0, which is consistent with the historical semantics since version 1.23.0. Only CPU subqueues participate in this semantics: parent_queue and GPU queues ignore this field, and the minCu value passed for non-exclusive queues is treated as 0. This value is stored in the database as user intent (workspace_queue.exclusive), and the actual reserved amount is carried by minResource.cpu. The exclusive flag delivered to the scheduling side is only allowed to appear on the workspace root quota. It is derived by the backend based on whether there are direct CPU subqueues declared as exclusive, and is not delivered along with the subqueues.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("exclusive")
        public Boolean exclusive;

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("gpu")
        public Integer gpu;

        /**
         * <p>The number of GPU machines.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("gpuMachineNum")
        public Integer gpuMachineNum;

        /**
         * <p>The maximum number of CUs.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxCu")
        public Long maxCu;

        /**
         * <p>The reserved amount (minimum CUs) for an exclusive queue. The cu and maxCu parameters still represent the upper limit. This parameter is valid only when exclusive is set to true, and must meet the condition 1 ≤ minCu ≤ cu or maxCu. If exclusive is not set to true, this value is ignored and treated as 0. The minimum quota for non-exclusive queues is always 0.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("minCu")
        public Integer minCu;

        public static EditWorkspaceQueueRequestResourceSpec build(java.util.Map<String, ?> map) throws Exception {
            EditWorkspaceQueueRequestResourceSpec self = new EditWorkspaceQueueRequestResourceSpec();
            return TeaModel.build(map, self);
        }

        public EditWorkspaceQueueRequestResourceSpec setCu(Long cu) {
            this.cu = cu;
            return this;
        }
        public Long getCu() {
            return this.cu;
        }

        public EditWorkspaceQueueRequestResourceSpec setExclusive(Boolean exclusive) {
            this.exclusive = exclusive;
            return this;
        }
        public Boolean getExclusive() {
            return this.exclusive;
        }

        public EditWorkspaceQueueRequestResourceSpec setGpu(Integer gpu) {
            this.gpu = gpu;
            return this;
        }
        public Integer getGpu() {
            return this.gpu;
        }

        public EditWorkspaceQueueRequestResourceSpec setGpuMachineNum(Integer gpuMachineNum) {
            this.gpuMachineNum = gpuMachineNum;
            return this;
        }
        public Integer getGpuMachineNum() {
            return this.gpuMachineNum;
        }

        public EditWorkspaceQueueRequestResourceSpec setMaxCu(Long maxCu) {
            this.maxCu = maxCu;
            return this;
        }
        public Long getMaxCu() {
            return this.maxCu;
        }

        public EditWorkspaceQueueRequestResourceSpec setMinCu(Integer minCu) {
            this.minCu = minCu;
            return this;
        }
        public Integer getMinCu() {
            return this.minCu;
        }

    }

}
