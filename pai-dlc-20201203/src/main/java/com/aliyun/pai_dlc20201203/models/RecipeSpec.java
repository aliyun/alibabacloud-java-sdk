// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeSpec extends TeaModel {
    /**
     * <p>单个 Pod 的 CPU 规格，Kubernetes quantity 字符串（如 &quot;4&quot;）</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CPU")
    public String CPU;

    /**
     * <p>ECS 实例规格名称。当前启动 RLJob 时不支持此字段，请省略；非空值会返回 Recipe.InvalidParameter。示例仅说明名称格式。</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.gn7i-c8g1.2xlarge</p>
     */
    @NameInMap("EcsSpec")
    public String ecsSpec;

    /**
     * <p>单个 Pod 的 GPU 数量（如 &quot;1&quot;）</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("GPU")
    public String GPU;

    /**
     * <p>显卡类型（如 &quot;A100&quot;），支持值从既有配额 / 规格 API 获取</p>
     * 
     * <strong>example:</strong>
     * <p>A100</p>
     */
    @NameInMap("GPUType")
    public String GPUType;

    /**
     * <p>单个 Pod 的内存规格，Kubernetes quantity 字符串（如 &quot;8Gi&quot;），指主机内存而非 GPU 显存</p>
     * 
     * <strong>example:</strong>
     * <p>8Gi</p>
     */
    @NameInMap("Memory")
    public String memory;

    /**
     * <p>该条目的 Pod 数量，缺省 1；仅当大于 0 时生效，否则由下游 RLJob 采用默认值 1</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PodCount")
    public Integer podCount;

    /**
     * <p>配额 ID；当前 RLJob 启动路径要求单一配额，多配额尚不支持</p>
     * 
     * <strong>example:</strong>
     * <p>quotag2uo09dyp40</p>
     */
    @NameInMap("QuotaId")
    public String quotaId;

    /**
     * <p>单个 Pod 的共享内存规格，Kubernetes quantity 字符串（如 &quot;4Gi&quot;）</p>
     * 
     * <strong>example:</strong>
     * <p>4Gi</p>
     */
    @NameInMap("SharedMemory")
    public String sharedMemory;

    public static RecipeSpec build(java.util.Map<String, ?> map) throws Exception {
        RecipeSpec self = new RecipeSpec();
        return TeaModel.build(map, self);
    }

    public RecipeSpec setCPU(String CPU) {
        this.CPU = CPU;
        return this;
    }
    public String getCPU() {
        return this.CPU;
    }

    public RecipeSpec setEcsSpec(String ecsSpec) {
        this.ecsSpec = ecsSpec;
        return this;
    }
    public String getEcsSpec() {
        return this.ecsSpec;
    }

    public RecipeSpec setGPU(String GPU) {
        this.GPU = GPU;
        return this;
    }
    public String getGPU() {
        return this.GPU;
    }

    public RecipeSpec setGPUType(String GPUType) {
        this.GPUType = GPUType;
        return this;
    }
    public String getGPUType() {
        return this.GPUType;
    }

    public RecipeSpec setMemory(String memory) {
        this.memory = memory;
        return this;
    }
    public String getMemory() {
        return this.memory;
    }

    public RecipeSpec setPodCount(Integer podCount) {
        this.podCount = podCount;
        return this;
    }
    public Integer getPodCount() {
        return this.podCount;
    }

    public RecipeSpec setQuotaId(String quotaId) {
        this.quotaId = quotaId;
        return this;
    }
    public String getQuotaId() {
        return this.quotaId;
    }

    public RecipeSpec setSharedMemory(String sharedMemory) {
        this.sharedMemory = sharedMemory;
        return this;
    }
    public String getSharedMemory() {
        return this.sharedMemory;
    }

}
