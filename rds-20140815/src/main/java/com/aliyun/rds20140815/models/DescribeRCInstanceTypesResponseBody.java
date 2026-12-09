// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeRCInstanceTypesResponseBody extends TeaModel {
    @NameInMap("InstanceTypes")
    public DescribeRCInstanceTypesResponseBodyInstanceTypes instanceTypes;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeRCInstanceTypesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRCInstanceTypesResponseBody self = new DescribeRCInstanceTypesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRCInstanceTypesResponseBody setInstanceTypes(DescribeRCInstanceTypesResponseBodyInstanceTypes instanceTypes) {
        this.instanceTypes = instanceTypes;
        return this;
    }
    public DescribeRCInstanceTypesResponseBodyInstanceTypes getInstanceTypes() {
        return this.instanceTypes;
    }

    public DescribeRCInstanceTypesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes extends TeaModel {
        @NameInMap("SupportedBootMode")
        public java.util.List<String> supportedBootMode;

        public static DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes build(java.util.Map<String, ?> map) throws Exception {
            DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes self = new DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes();
            return TeaModel.build(map, self);
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes setSupportedBootMode(java.util.List<String> supportedBootMode) {
            this.supportedBootMode = supportedBootMode;
            return this;
        }
        public java.util.List<String> getSupportedBootMode() {
            return this.supportedBootMode;
        }

    }

    public static class DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType extends TeaModel {
        @NameInMap("BaselineCredit")
        public Integer baselineCredit;

        @NameInMap("CpuCoreCount")
        public Integer cpuCoreCount;

        /**
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("DiskQuantity")
        public Long diskQuantity;

        @NameInMap("EniIpv6AddressQuantity")
        public Integer eniIpv6AddressQuantity;

        @NameInMap("EniPrivateIpAddressQuantity")
        public Integer eniPrivateIpAddressQuantity;

        @NameInMap("EniQuantity")
        public Integer eniQuantity;

        @NameInMap("EniTotalQuantity")
        public Integer eniTotalQuantity;

        @NameInMap("EniTrunkSupported")
        public Boolean eniTrunkSupported;

        @NameInMap("EriQuantity")
        public Integer eriQuantity;

        @NameInMap("InitialCredit")
        public Integer initialCredit;

        @NameInMap("InstanceBandwidthRx")
        public Long instanceBandwidthRx;

        @NameInMap("InstanceBandwidthTx")
        public Long instanceBandwidthTx;

        @NameInMap("InstanceCategory")
        public String instanceCategory;

        @NameInMap("InstanceFamilyLevel")
        public String instanceFamilyLevel;

        @NameInMap("InstancePpsRx")
        public Long instancePpsRx;

        @NameInMap("InstancePpsTx")
        public Long instancePpsTx;

        @NameInMap("InstanceTypeFamily")
        public String instanceTypeFamily;

        @NameInMap("InstanceTypeId")
        public String instanceTypeId;

        @NameInMap("JumboFrameSupport")
        public Boolean jumboFrameSupport;

        @NameInMap("LocalStorageAmount")
        public Integer localStorageAmount;

        @NameInMap("LocalStorageCapacity")
        public Long localStorageCapacity;

        @NameInMap("LocalStorageCategory")
        public String localStorageCategory;

        @NameInMap("MaximumQueueNumberPerEni")
        public Integer maximumQueueNumberPerEni;

        @NameInMap("MemorySize")
        public Integer memorySize;

        @NameInMap("NetworkCardQuantity")
        public Integer networkCardQuantity;

        @NameInMap("NetworkEncryptionSupport")
        public Boolean networkEncryptionSupport;

        @NameInMap("NvmeSupport")
        public String nvmeSupport;

        @NameInMap("PrimaryEniQueueNumber")
        public Integer primaryEniQueueNumber;

        @NameInMap("QueuePairNumber")
        public Integer queuePairNumber;

        @NameInMap("SecondaryEniQueueNumber")
        public Integer secondaryEniQueueNumber;

        @NameInMap("SupportedBootModes")
        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes supportedBootModes;

        @NameInMap("TotalEniQueueQuantity")
        public Integer totalEniQueueQuantity;

        public static DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType build(java.util.Map<String, ?> map) throws Exception {
            DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType self = new DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType();
            return TeaModel.build(map, self);
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setBaselineCredit(Integer baselineCredit) {
            this.baselineCredit = baselineCredit;
            return this;
        }
        public Integer getBaselineCredit() {
            return this.baselineCredit;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setCpuCoreCount(Integer cpuCoreCount) {
            this.cpuCoreCount = cpuCoreCount;
            return this;
        }
        public Integer getCpuCoreCount() {
            return this.cpuCoreCount;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setDiskQuantity(Long diskQuantity) {
            this.diskQuantity = diskQuantity;
            return this;
        }
        public Long getDiskQuantity() {
            return this.diskQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEniIpv6AddressQuantity(Integer eniIpv6AddressQuantity) {
            this.eniIpv6AddressQuantity = eniIpv6AddressQuantity;
            return this;
        }
        public Integer getEniIpv6AddressQuantity() {
            return this.eniIpv6AddressQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEniPrivateIpAddressQuantity(Integer eniPrivateIpAddressQuantity) {
            this.eniPrivateIpAddressQuantity = eniPrivateIpAddressQuantity;
            return this;
        }
        public Integer getEniPrivateIpAddressQuantity() {
            return this.eniPrivateIpAddressQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEniQuantity(Integer eniQuantity) {
            this.eniQuantity = eniQuantity;
            return this;
        }
        public Integer getEniQuantity() {
            return this.eniQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEniTotalQuantity(Integer eniTotalQuantity) {
            this.eniTotalQuantity = eniTotalQuantity;
            return this;
        }
        public Integer getEniTotalQuantity() {
            return this.eniTotalQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEniTrunkSupported(Boolean eniTrunkSupported) {
            this.eniTrunkSupported = eniTrunkSupported;
            return this;
        }
        public Boolean getEniTrunkSupported() {
            return this.eniTrunkSupported;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setEriQuantity(Integer eriQuantity) {
            this.eriQuantity = eriQuantity;
            return this;
        }
        public Integer getEriQuantity() {
            return this.eriQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInitialCredit(Integer initialCredit) {
            this.initialCredit = initialCredit;
            return this;
        }
        public Integer getInitialCredit() {
            return this.initialCredit;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceBandwidthRx(Long instanceBandwidthRx) {
            this.instanceBandwidthRx = instanceBandwidthRx;
            return this;
        }
        public Long getInstanceBandwidthRx() {
            return this.instanceBandwidthRx;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceBandwidthTx(Long instanceBandwidthTx) {
            this.instanceBandwidthTx = instanceBandwidthTx;
            return this;
        }
        public Long getInstanceBandwidthTx() {
            return this.instanceBandwidthTx;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceCategory(String instanceCategory) {
            this.instanceCategory = instanceCategory;
            return this;
        }
        public String getInstanceCategory() {
            return this.instanceCategory;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceFamilyLevel(String instanceFamilyLevel) {
            this.instanceFamilyLevel = instanceFamilyLevel;
            return this;
        }
        public String getInstanceFamilyLevel() {
            return this.instanceFamilyLevel;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstancePpsRx(Long instancePpsRx) {
            this.instancePpsRx = instancePpsRx;
            return this;
        }
        public Long getInstancePpsRx() {
            return this.instancePpsRx;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstancePpsTx(Long instancePpsTx) {
            this.instancePpsTx = instancePpsTx;
            return this;
        }
        public Long getInstancePpsTx() {
            return this.instancePpsTx;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceTypeFamily(String instanceTypeFamily) {
            this.instanceTypeFamily = instanceTypeFamily;
            return this;
        }
        public String getInstanceTypeFamily() {
            return this.instanceTypeFamily;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setInstanceTypeId(String instanceTypeId) {
            this.instanceTypeId = instanceTypeId;
            return this;
        }
        public String getInstanceTypeId() {
            return this.instanceTypeId;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setJumboFrameSupport(Boolean jumboFrameSupport) {
            this.jumboFrameSupport = jumboFrameSupport;
            return this;
        }
        public Boolean getJumboFrameSupport() {
            return this.jumboFrameSupport;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setLocalStorageAmount(Integer localStorageAmount) {
            this.localStorageAmount = localStorageAmount;
            return this;
        }
        public Integer getLocalStorageAmount() {
            return this.localStorageAmount;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setLocalStorageCapacity(Long localStorageCapacity) {
            this.localStorageCapacity = localStorageCapacity;
            return this;
        }
        public Long getLocalStorageCapacity() {
            return this.localStorageCapacity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setLocalStorageCategory(String localStorageCategory) {
            this.localStorageCategory = localStorageCategory;
            return this;
        }
        public String getLocalStorageCategory() {
            return this.localStorageCategory;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setMaximumQueueNumberPerEni(Integer maximumQueueNumberPerEni) {
            this.maximumQueueNumberPerEni = maximumQueueNumberPerEni;
            return this;
        }
        public Integer getMaximumQueueNumberPerEni() {
            return this.maximumQueueNumberPerEni;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setMemorySize(Integer memorySize) {
            this.memorySize = memorySize;
            return this;
        }
        public Integer getMemorySize() {
            return this.memorySize;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setNetworkCardQuantity(Integer networkCardQuantity) {
            this.networkCardQuantity = networkCardQuantity;
            return this;
        }
        public Integer getNetworkCardQuantity() {
            return this.networkCardQuantity;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setNetworkEncryptionSupport(Boolean networkEncryptionSupport) {
            this.networkEncryptionSupport = networkEncryptionSupport;
            return this;
        }
        public Boolean getNetworkEncryptionSupport() {
            return this.networkEncryptionSupport;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setNvmeSupport(String nvmeSupport) {
            this.nvmeSupport = nvmeSupport;
            return this;
        }
        public String getNvmeSupport() {
            return this.nvmeSupport;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setPrimaryEniQueueNumber(Integer primaryEniQueueNumber) {
            this.primaryEniQueueNumber = primaryEniQueueNumber;
            return this;
        }
        public Integer getPrimaryEniQueueNumber() {
            return this.primaryEniQueueNumber;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setQueuePairNumber(Integer queuePairNumber) {
            this.queuePairNumber = queuePairNumber;
            return this;
        }
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setSecondaryEniQueueNumber(Integer secondaryEniQueueNumber) {
            this.secondaryEniQueueNumber = secondaryEniQueueNumber;
            return this;
        }
        public Integer getSecondaryEniQueueNumber() {
            return this.secondaryEniQueueNumber;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setSupportedBootModes(DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes supportedBootModes) {
            this.supportedBootModes = supportedBootModes;
            return this;
        }
        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceTypeSupportedBootModes getSupportedBootModes() {
            return this.supportedBootModes;
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType setTotalEniQueueQuantity(Integer totalEniQueueQuantity) {
            this.totalEniQueueQuantity = totalEniQueueQuantity;
            return this;
        }
        public Integer getTotalEniQueueQuantity() {
            return this.totalEniQueueQuantity;
        }

    }

    public static class DescribeRCInstanceTypesResponseBodyInstanceTypes extends TeaModel {
        @NameInMap("InstanceType")
        public java.util.List<DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType> instanceType;

        public static DescribeRCInstanceTypesResponseBodyInstanceTypes build(java.util.Map<String, ?> map) throws Exception {
            DescribeRCInstanceTypesResponseBodyInstanceTypes self = new DescribeRCInstanceTypesResponseBodyInstanceTypes();
            return TeaModel.build(map, self);
        }

        public DescribeRCInstanceTypesResponseBodyInstanceTypes setInstanceType(java.util.List<DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType> instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public java.util.List<DescribeRCInstanceTypesResponseBodyInstanceTypesInstanceType> getInstanceType() {
            return this.instanceType;
        }

    }

}
