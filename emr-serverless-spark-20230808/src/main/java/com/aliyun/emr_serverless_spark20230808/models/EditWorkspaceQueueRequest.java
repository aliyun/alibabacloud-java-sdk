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
     * <p>The environment type of the queue.</p>
     */
    @NameInMap("environments")
    public java.util.List<String> environments;

    /**
     * <p>The list of GPU instance types.</p>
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
         * <p>The maximum resource limit for the workspace queue.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("cu")
        public Long cu;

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

    }

}
