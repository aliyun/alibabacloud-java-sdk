// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class BatchEditQueueSpec extends TeaModel {
    /**
     * <p>队列描述。不传表示不修改。</p>
     * 
     * <strong>example:</strong>
     * <p>开发调试队列</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>运行环境。不传表示不修改。</p>
     */
    @NameInMap("environments")
    public java.util.List<String> environments;

    /**
     * <p>GPU 机型列表。不传表示不修改。</p>
     */
    @NameInMap("gpuSpec")
    public java.util.List<String> gpuSpec;

    /**
     * <p>资源规格（绝对目标值）。不传表示只修改描述 / 环境 / gpuSpec，不重算配额。</p>
     */
    @NameInMap("resourceSpec")
    public ResourceSpec resourceSpec;

    /**
     * <p>队列名称。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dev_queue</p>
     */
    @NameInMap("workspaceQueueName")
    public String workspaceQueueName;

    public static BatchEditQueueSpec build(java.util.Map<String, ?> map) throws Exception {
        BatchEditQueueSpec self = new BatchEditQueueSpec();
        return TeaModel.build(map, self);
    }

    public BatchEditQueueSpec setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BatchEditQueueSpec setEnvironments(java.util.List<String> environments) {
        this.environments = environments;
        return this;
    }
    public java.util.List<String> getEnvironments() {
        return this.environments;
    }

    public BatchEditQueueSpec setGpuSpec(java.util.List<String> gpuSpec) {
        this.gpuSpec = gpuSpec;
        return this;
    }
    public java.util.List<String> getGpuSpec() {
        return this.gpuSpec;
    }

    public BatchEditQueueSpec setResourceSpec(ResourceSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }
    public ResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public BatchEditQueueSpec setWorkspaceQueueName(String workspaceQueueName) {
        this.workspaceQueueName = workspaceQueueName;
        return this;
    }
    public String getWorkspaceQueueName() {
        return this.workspaceQueueName;
    }

}
