// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardPodResources extends TeaModel {
    /**
     * <p>The number of vCPUs for a Dashboard pod.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Cpu")
    public Integer cpu;

    /**
     * <p>The number of GPUs for a Dashboard pod. A value of 0 indicates that no GPU is requested.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Gpu")
    public Integer gpu;

    /**
     * <p>The memory in GiB for a Dashboard pod.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("MemoryGiB")
    public Integer memoryGiB;

    public static PaiDashboardPodResources build(java.util.Map<String, ?> map) throws Exception {
        PaiDashboardPodResources self = new PaiDashboardPodResources();
        return TeaModel.build(map, self);
    }

    public PaiDashboardPodResources setCpu(Integer cpu) {
        this.cpu = cpu;
        return this;
    }
    public Integer getCpu() {
        return this.cpu;
    }

    public PaiDashboardPodResources setGpu(Integer gpu) {
        this.gpu = gpu;
        return this;
    }
    public Integer getGpu() {
        return this.gpu;
    }

    public PaiDashboardPodResources setMemoryGiB(Integer memoryGiB) {
        this.memoryGiB = memoryGiB;
        return this;
    }
    public Integer getMemoryGiB() {
        return this.memoryGiB;
    }

}
