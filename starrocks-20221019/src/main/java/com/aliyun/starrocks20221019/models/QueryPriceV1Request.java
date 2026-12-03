// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class QueryPriceV1Request extends TeaModel {
    /**
     * <p>The agent compute group.</p>
     */
    @NameInMap("AgentNodeGroup")
    public QueryPriceV1RequestAgentNodeGroup agentNodeGroup;

    /**
     * <p>The backend (BE) or compute node (CN) compute groups.</p>
     */
    @NameInMap("BackendNodeGroups")
    public java.util.List<QueryPriceV1RequestBackendNodeGroups> backendNodeGroups;

    /**
     * <p>The subscription duration. This parameter is valid only when PayType is set to prePaid.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Duration")
    public Integer duration;

    /**
     * <p>The frontend (FE) node groups.</p>
     */
    @NameInMap("FrontendNodeGroups")
    public java.util.List<QueryPriceV1RequestFrontendNodeGroups> frontendNodeGroups;

    /**
     * <p>The Observer compute groups.</p>
     */
    @NameInMap("ObserverNodeGroups")
    public java.util.List<QueryPriceV1RequestObserverNodeGroups> observerNodeGroups;

    /**
     * <p>The instance edition. Valid values:</p>
     * <ul>
     * <li>trial: Trial Edition.</li>
     * <li>official: Standard Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>official</p>
     */
    @NameInMap("PackageType")
    public String packageType;

    /**
     * <p>The billing method. Valid values:</p>
     * <ol>
     * <li>prePaid: subscription.</li>
     * <li>postPaid: pay-as-you-go.</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>prePaid</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The unit of the subscription duration. Valid values:</p>
     * <ul>
     * <li>Month</li>
     * <li>Year</li>
     * </ul>
     * This parameter is valid only when PayType is set to prePaid.
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PricingCycle")
    public String pricingCycle;

    /**
     * <p>The ID of the coupon.</p>
     * 
     * <strong>example:</strong>
     * <p>youhuiquan_12378dfj6</p>
     */
    @NameInMap("PromotionOptionNo")
    public String promotionOptionNo;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The running mode of the cluster. Valid values:</p>
     * <ul>
     * <li>shared_nothing: shared-nothing architecture.</li>
     * <li>shared_data: shared-data architecture.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>shared_data</p>
     */
    @NameInMap("RunMode")
    public String runMode;

    public static QueryPriceV1Request build(java.util.Map<String, ?> map) throws Exception {
        QueryPriceV1Request self = new QueryPriceV1Request();
        return TeaModel.build(map, self);
    }

    public QueryPriceV1Request setAgentNodeGroup(QueryPriceV1RequestAgentNodeGroup agentNodeGroup) {
        this.agentNodeGroup = agentNodeGroup;
        return this;
    }
    public QueryPriceV1RequestAgentNodeGroup getAgentNodeGroup() {
        return this.agentNodeGroup;
    }

    public QueryPriceV1Request setBackendNodeGroups(java.util.List<QueryPriceV1RequestBackendNodeGroups> backendNodeGroups) {
        this.backendNodeGroups = backendNodeGroups;
        return this;
    }
    public java.util.List<QueryPriceV1RequestBackendNodeGroups> getBackendNodeGroups() {
        return this.backendNodeGroups;
    }

    public QueryPriceV1Request setDuration(Integer duration) {
        this.duration = duration;
        return this;
    }
    public Integer getDuration() {
        return this.duration;
    }

    public QueryPriceV1Request setFrontendNodeGroups(java.util.List<QueryPriceV1RequestFrontendNodeGroups> frontendNodeGroups) {
        this.frontendNodeGroups = frontendNodeGroups;
        return this;
    }
    public java.util.List<QueryPriceV1RequestFrontendNodeGroups> getFrontendNodeGroups() {
        return this.frontendNodeGroups;
    }

    public QueryPriceV1Request setObserverNodeGroups(java.util.List<QueryPriceV1RequestObserverNodeGroups> observerNodeGroups) {
        this.observerNodeGroups = observerNodeGroups;
        return this;
    }
    public java.util.List<QueryPriceV1RequestObserverNodeGroups> getObserverNodeGroups() {
        return this.observerNodeGroups;
    }

    public QueryPriceV1Request setPackageType(String packageType) {
        this.packageType = packageType;
        return this;
    }
    public String getPackageType() {
        return this.packageType;
    }

    public QueryPriceV1Request setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public QueryPriceV1Request setPricingCycle(String pricingCycle) {
        this.pricingCycle = pricingCycle;
        return this;
    }
    public String getPricingCycle() {
        return this.pricingCycle;
    }

    public QueryPriceV1Request setPromotionOptionNo(String promotionOptionNo) {
        this.promotionOptionNo = promotionOptionNo;
        return this;
    }
    public String getPromotionOptionNo() {
        return this.promotionOptionNo;
    }

    public QueryPriceV1Request setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryPriceV1Request setRunMode(String runMode) {
        this.runMode = runMode;
        return this;
    }
    public String getRunMode() {
        return this.runMode;
    }

    public static class QueryPriceV1RequestAgentNodeGroup extends TeaModel {
        /**
         * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("cu")
        public Integer cu;

        public static QueryPriceV1RequestAgentNodeGroup build(java.util.Map<String, ?> map) throws Exception {
            QueryPriceV1RequestAgentNodeGroup self = new QueryPriceV1RequestAgentNodeGroup();
            return TeaModel.build(map, self);
        }

        public QueryPriceV1RequestAgentNodeGroup setCu(Integer cu) {
            this.cu = cu;
            return this;
        }
        public Integer getCu() {
            return this.cu;
        }

    }

    public static class QueryPriceV1RequestBackendNodeGroups extends TeaModel {
        /**
         * <p>The number of CUs. A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory. If SpecType is set to the memory-enhanced instance family, 1 CU = 1 vCPU + 8 GiB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("cu")
        public String cu;

        /**
         * <p>The number of disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("diskNumber")
        public Integer diskNumber;

        /**
         * <p>The disk type of the compute group. Set this parameter to essd for dual-disk KV compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>essd</p>
         */
        @NameInMap("diskType")
        public String diskType;

        /**
         * <p>The instance type of the local SSD for the node group. This parameter is valid only when the instance is ECS-based and SpecType is set to localSSD or bigData.</p>
         * 
         * <strong>example:</strong>
         * <p>local_ssd_4_4xlarge</p>
         */
        @NameInMap("localStorageInstanceType")
        public String localStorageInstanceType;

        /**
         * <p>The name of the compute group. Use default_warehouse for the first compute group, and use unique names for other compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics</p>
         */
        @NameInMap("nodeGroupName")
        public String nodeGroupName;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("residentNodeNumber")
        public Integer residentNodeNumber;

        /**
         * <p>The specification type of the compute group. Valid values:</p>
         * <ul>
         * <li>standard: Standard Edition.</li>
         * <li>localSSD: local SSD.</li>
         * <li>bigData: large-capacity storage.</li>
         * <li>ramEnhanced: memory-enhanced instance family.</li>
         * <li>networkEnhanced: network-enhanced.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("specType")
        public String specType;

        /**
         * <p>The performance level (PL) of the cloud disk. Valid values:</p>
         * <ul>
         * <li>pl0: up to 10,000 random read/write IOPS per disk.</li>
         * <li>pl1: up to 50,000 random read/write IOPS per disk.</li>
         * <li>pl2: up to 100,000 random read/write IOPS per disk.</li>
         * <li>pl3: up to 1,000,000 random read/write IOPS per disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>pl1</p>
         */
        @NameInMap("storagePerformanceLevel")
        public String storagePerformanceLevel;

        /**
         * <p>The storage size. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("storageSize")
        public Integer storageSize;

        /**
         * <p>The number of write-ahead log (WAL) disks per node in a dual-disk KV compute group. Specify this parameter only when the target version supports dual disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("walDiskNumber")
        public Integer walDiskNumber;

        /**
         * <p>The ESSD performance level of the WAL disks in a dual-disk KV compute group.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("walStoragePerformanceLevel")
        public String walStoragePerformanceLevel;

        /**
         * <p>The capacity of a single WAL disk in a dual-disk KV compute group. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("walStorageSize")
        public Integer walStorageSize;

        /**
         * <p>The type of the new compute group. If this parameter is not specified, the pricing is calculated based on the GENERAL type. KV indicates a row-store compute group.</p>
         * 
         * <strong>example:</strong>
         * <p>KV</p>
         */
        @NameInMap("warehouseType")
        public String warehouseType;

        public static QueryPriceV1RequestBackendNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            QueryPriceV1RequestBackendNodeGroups self = new QueryPriceV1RequestBackendNodeGroups();
            return TeaModel.build(map, self);
        }

        public QueryPriceV1RequestBackendNodeGroups setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public QueryPriceV1RequestBackendNodeGroups setDiskNumber(Integer diskNumber) {
            this.diskNumber = diskNumber;
            return this;
        }
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        public QueryPriceV1RequestBackendNodeGroups setDiskType(String diskType) {
            this.diskType = diskType;
            return this;
        }
        public String getDiskType() {
            return this.diskType;
        }

        public QueryPriceV1RequestBackendNodeGroups setLocalStorageInstanceType(String localStorageInstanceType) {
            this.localStorageInstanceType = localStorageInstanceType;
            return this;
        }
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        public QueryPriceV1RequestBackendNodeGroups setNodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }
        public String getNodeGroupName() {
            return this.nodeGroupName;
        }

        public QueryPriceV1RequestBackendNodeGroups setResidentNodeNumber(Integer residentNodeNumber) {
            this.residentNodeNumber = residentNodeNumber;
            return this;
        }
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        public QueryPriceV1RequestBackendNodeGroups setSpecType(String specType) {
            this.specType = specType;
            return this;
        }
        public String getSpecType() {
            return this.specType;
        }

        public QueryPriceV1RequestBackendNodeGroups setStoragePerformanceLevel(String storagePerformanceLevel) {
            this.storagePerformanceLevel = storagePerformanceLevel;
            return this;
        }
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        public QueryPriceV1RequestBackendNodeGroups setStorageSize(Integer storageSize) {
            this.storageSize = storageSize;
            return this;
        }
        public Integer getStorageSize() {
            return this.storageSize;
        }

        public QueryPriceV1RequestBackendNodeGroups setWalDiskNumber(Integer walDiskNumber) {
            this.walDiskNumber = walDiskNumber;
            return this;
        }
        public Integer getWalDiskNumber() {
            return this.walDiskNumber;
        }

        public QueryPriceV1RequestBackendNodeGroups setWalStoragePerformanceLevel(String walStoragePerformanceLevel) {
            this.walStoragePerformanceLevel = walStoragePerformanceLevel;
            return this;
        }
        public String getWalStoragePerformanceLevel() {
            return this.walStoragePerformanceLevel;
        }

        public QueryPriceV1RequestBackendNodeGroups setWalStorageSize(Integer walStorageSize) {
            this.walStorageSize = walStorageSize;
            return this;
        }
        public Integer getWalStorageSize() {
            return this.walStorageSize;
        }

        public QueryPriceV1RequestBackendNodeGroups setWarehouseType(String warehouseType) {
            this.warehouseType = warehouseType;
            return this;
        }
        public String getWarehouseType() {
            return this.warehouseType;
        }

    }

    public static class QueryPriceV1RequestFrontendNodeGroups extends TeaModel {
        /**
         * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("cu")
        public String cu;

        /**
         * <p>The number of disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("diskNumber")
        public Integer diskNumber;

        /**
         * <p>The instance type of the local SSD. You do not need to set this parameter for FE compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("localStorageInstanceType")
        public String localStorageInstanceType;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("residentNodeNumber")
        public Integer residentNodeNumber;

        /**
         * <p>The specification type of the compute group. Only the standard type is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("specType")
        public String specType;

        /**
         * <p>The performance level (PL) of the cloud disk. Only pl1 is supported, which provides a maximum of 50,000 random read/write IOPS per disk.</p>
         * 
         * <strong>example:</strong>
         * <p>pl1</p>
         */
        @NameInMap("storagePerformanceLevel")
        public String storagePerformanceLevel;

        /**
         * <p>The storage size. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("storageSize")
        public Integer storageSize;

        public static QueryPriceV1RequestFrontendNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            QueryPriceV1RequestFrontendNodeGroups self = new QueryPriceV1RequestFrontendNodeGroups();
            return TeaModel.build(map, self);
        }

        public QueryPriceV1RequestFrontendNodeGroups setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public QueryPriceV1RequestFrontendNodeGroups setDiskNumber(Integer diskNumber) {
            this.diskNumber = diskNumber;
            return this;
        }
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        public QueryPriceV1RequestFrontendNodeGroups setLocalStorageInstanceType(String localStorageInstanceType) {
            this.localStorageInstanceType = localStorageInstanceType;
            return this;
        }
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        public QueryPriceV1RequestFrontendNodeGroups setResidentNodeNumber(Integer residentNodeNumber) {
            this.residentNodeNumber = residentNodeNumber;
            return this;
        }
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        public QueryPriceV1RequestFrontendNodeGroups setSpecType(String specType) {
            this.specType = specType;
            return this;
        }
        public String getSpecType() {
            return this.specType;
        }

        public QueryPriceV1RequestFrontendNodeGroups setStoragePerformanceLevel(String storagePerformanceLevel) {
            this.storagePerformanceLevel = storagePerformanceLevel;
            return this;
        }
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        public QueryPriceV1RequestFrontendNodeGroups setStorageSize(Integer storageSize) {
            this.storageSize = storageSize;
            return this;
        }
        public Integer getStorageSize() {
            return this.storageSize;
        }

    }

    public static class QueryPriceV1RequestObserverNodeGroups extends TeaModel {
        /**
         * <p>The number of compute units (CUs). A CU is the basic metering unit of the service. 1 CU = 1 vCPU + 4 GiB of memory.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("cu")
        public String cu;

        /**
         * <p>The number of disks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("diskNumber")
        public Integer diskNumber;

        /**
         * <p>The instance type of the local SSD. You do not need to set this parameter for Observer compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("localStorageInstanceType")
        public String localStorageInstanceType;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("residentNodeNumber")
        public Integer residentNodeNumber;

        /**
         * <p>The specification type of the compute group. Only the standard type is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("specType")
        public String specType;

        /**
         * <p>The performance level (PL) of the cloud disk. Only pl1 is supported, which provides a maximum of 50,000 random read/write IOPS per disk.</p>
         * 
         * <strong>example:</strong>
         * <p>pl1</p>
         */
        @NameInMap("storagePerformanceLevel")
        public String storagePerformanceLevel;

        /**
         * <p>The storage size. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("storageSize")
        public Integer storageSize;

        public static QueryPriceV1RequestObserverNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            QueryPriceV1RequestObserverNodeGroups self = new QueryPriceV1RequestObserverNodeGroups();
            return TeaModel.build(map, self);
        }

        public QueryPriceV1RequestObserverNodeGroups setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public QueryPriceV1RequestObserverNodeGroups setDiskNumber(Integer diskNumber) {
            this.diskNumber = diskNumber;
            return this;
        }
        public Integer getDiskNumber() {
            return this.diskNumber;
        }

        public QueryPriceV1RequestObserverNodeGroups setLocalStorageInstanceType(String localStorageInstanceType) {
            this.localStorageInstanceType = localStorageInstanceType;
            return this;
        }
        public String getLocalStorageInstanceType() {
            return this.localStorageInstanceType;
        }

        public QueryPriceV1RequestObserverNodeGroups setResidentNodeNumber(Integer residentNodeNumber) {
            this.residentNodeNumber = residentNodeNumber;
            return this;
        }
        public Integer getResidentNodeNumber() {
            return this.residentNodeNumber;
        }

        public QueryPriceV1RequestObserverNodeGroups setSpecType(String specType) {
            this.specType = specType;
            return this;
        }
        public String getSpecType() {
            return this.specType;
        }

        public QueryPriceV1RequestObserverNodeGroups setStoragePerformanceLevel(String storagePerformanceLevel) {
            this.storagePerformanceLevel = storagePerformanceLevel;
            return this;
        }
        public String getStoragePerformanceLevel() {
            return this.storagePerformanceLevel;
        }

        public QueryPriceV1RequestObserverNodeGroups setStorageSize(Integer storageSize) {
            this.storageSize = storageSize;
            return this;
        }
        public Integer getStorageSize() {
            return this.storageSize;
        }

    }

}
