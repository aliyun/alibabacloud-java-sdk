// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class InstanceType extends TeaModel {
    /**
     * <p>The CPU architecture. Valid values:</p>
     * <ul>
     * <li>X86: x86 architecture.</li>
     * <li>ARM: ARM architecture.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>X86</p>
     */
    @NameInMap("CpuArchitecture")
    public String cpuArchitecture;

    /**
     * <p>The number of vCPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CpuCore")
    public Integer cpuCore;

    /**
     * <p>The instance type category. Valid values:</p>
     * <ul>
     * <li>General-purpose: General-purpose.</li>
     * <li>Compute-optimized: Compute-optimized.</li>
     * <li>Memory-optimized: Memory-optimized.</li>
     * <li>Big data: Big data.</li>
     * <li>Local SSDs: Local SSD.</li>
     * <li>High Clock Speed: High frequency.</li>
     * <li>Enhanced: Enhanced.</li>
     * <li>Shared: Shared.</li>
     * <li>Compute-optimized with GPU: GPU computing.</li>
     * <li>Visual Compute-optimized: Visual compute-optimized.</li>
     * <li>Heterogeneous Service: Heterogeneous service.</li>
     * <li>Compute-optimized with FPGA: FPGA-accelerated compute-optimized.</li>
     * <li>Compute-optimized with NPU: NPU-accelerated compute-optimized.</li>
     * <li>ECS Bare Metal: Elastic Compute Service Bare Metal Server.</li>
     * <li>Super Computing Cluster: Super Computing Cluster.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Compute-optimized</p>
     */
    @NameInMap("InstanceCategory")
    public String instanceCategory;

    /**
     * <p>The ECS instance type. For more information, see ECS <a href="https://help.aliyun.com/document_detail/25378.html">instance families</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.g6.large</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <p>The instance type family to which the instance type belongs. For valid values, see the ECS documentation <a href="https://help.aliyun.com/document_detail/25621.html">DescribeInstanceTypeFamilies</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.g6</p>
     */
    @NameInMap("InstanceTypeFamily")
    public String instanceTypeFamily;

    /**
     * <p>The number of local disks attached to the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("LocalStorageAmount")
    public Integer localStorageAmount;

    /**
     * <p>The capacity of a single local disk attached to the instance. Unit: GiB.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("LocalStorageCapacity")
    public Long localStorageCapacity;

    /**
     * <p>The modification type of the instance type compared to the original instance type. A value of UPGRADE indicates an upgrade, and a value of DOWNGRADE indicates a downgrade.</p>
     * 
     * <strong>example:</strong>
     * <p>UPGRADE</p>
     */
    @NameInMap("ModifyType")
    public String modifyType;

    /**
     * <p>Specifies whether the instance type is I/O optimized. Valid values:</p>
     * <ul>
     * <li>true: I/O optimized.</li>
     * <li>false: Not I/O optimized.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Optimized")
    public Boolean optimized;

    public static InstanceType build(java.util.Map<String, ?> map) throws Exception {
        InstanceType self = new InstanceType();
        return TeaModel.build(map, self);
    }

    public InstanceType setCpuArchitecture(String cpuArchitecture) {
        this.cpuArchitecture = cpuArchitecture;
        return this;
    }
    public String getCpuArchitecture() {
        return this.cpuArchitecture;
    }

    public InstanceType setCpuCore(Integer cpuCore) {
        this.cpuCore = cpuCore;
        return this;
    }
    public Integer getCpuCore() {
        return this.cpuCore;
    }

    public InstanceType setInstanceCategory(String instanceCategory) {
        this.instanceCategory = instanceCategory;
        return this;
    }
    public String getInstanceCategory() {
        return this.instanceCategory;
    }

    public InstanceType setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public InstanceType setInstanceTypeFamily(String instanceTypeFamily) {
        this.instanceTypeFamily = instanceTypeFamily;
        return this;
    }
    public String getInstanceTypeFamily() {
        return this.instanceTypeFamily;
    }

    public InstanceType setLocalStorageAmount(Integer localStorageAmount) {
        this.localStorageAmount = localStorageAmount;
        return this;
    }
    public Integer getLocalStorageAmount() {
        return this.localStorageAmount;
    }

    public InstanceType setLocalStorageCapacity(Long localStorageCapacity) {
        this.localStorageCapacity = localStorageCapacity;
        return this;
    }
    public Long getLocalStorageCapacity() {
        return this.localStorageCapacity;
    }

    public InstanceType setModifyType(String modifyType) {
        this.modifyType = modifyType;
        return this;
    }
    public String getModifyType() {
        return this.modifyType;
    }

    public InstanceType setOptimized(Boolean optimized) {
        this.optimized = optimized;
        return this;
    }
    public Boolean getOptimized() {
        return this.optimized;
    }

}
