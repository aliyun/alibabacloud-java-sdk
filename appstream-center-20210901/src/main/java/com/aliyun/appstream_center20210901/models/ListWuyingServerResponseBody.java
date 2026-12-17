// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListWuyingServerResponseBody extends TeaModel {
    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total count.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The list of workstation information.</p>
     */
    @NameInMap("WuyingServerList")
    public java.util.List<ListWuyingServerResponseBodyWuyingServerList> wuyingServerList;

    public static ListWuyingServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWuyingServerResponseBody self = new ListWuyingServerResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWuyingServerResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListWuyingServerResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListWuyingServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWuyingServerResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListWuyingServerResponseBody setWuyingServerList(java.util.List<ListWuyingServerResponseBodyWuyingServerList> wuyingServerList) {
        this.wuyingServerList = wuyingServerList;
        return this;
    }
    public java.util.List<ListWuyingServerResponseBodyWuyingServerList> getWuyingServerList() {
        return this.wuyingServerList;
    }

    public static class ListWuyingServerResponseBodyWuyingServerListDataDisk extends TeaModel {
        /**
         * <p>The data cloud disk category.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("DataDiskCategory")
        public String dataDiskCategory;

        /**
         * <p>The data cloud disk ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-bp1234567890abcde</p>
         */
        @NameInMap("DataDiskId")
        public String dataDiskId;

        /**
         * <p>The data cloud disk sequence number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DataDiskNo")
        public String dataDiskNo;

        /**
         * <p>The data cloud disk performance level.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("DataDiskPerformanceLevel")
        public String dataDiskPerformanceLevel;

        /**
         * <p>The data cloud disk size in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("DataDiskSize")
        public Integer dataDiskSize;

        public static ListWuyingServerResponseBodyWuyingServerListDataDisk build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListDataDisk self = new ListWuyingServerResponseBodyWuyingServerListDataDisk();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListDataDisk setDataDiskCategory(String dataDiskCategory) {
            this.dataDiskCategory = dataDiskCategory;
            return this;
        }
        public String getDataDiskCategory() {
            return this.dataDiskCategory;
        }

        public ListWuyingServerResponseBodyWuyingServerListDataDisk setDataDiskId(String dataDiskId) {
            this.dataDiskId = dataDiskId;
            return this;
        }
        public String getDataDiskId() {
            return this.dataDiskId;
        }

        public ListWuyingServerResponseBodyWuyingServerListDataDisk setDataDiskNo(String dataDiskNo) {
            this.dataDiskNo = dataDiskNo;
            return this;
        }
        public String getDataDiskNo() {
            return this.dataDiskNo;
        }

        public ListWuyingServerResponseBodyWuyingServerListDataDisk setDataDiskPerformanceLevel(String dataDiskPerformanceLevel) {
            this.dataDiskPerformanceLevel = dataDiskPerformanceLevel;
            return this;
        }
        public String getDataDiskPerformanceLevel() {
            return this.dataDiskPerformanceLevel;
        }

        public ListWuyingServerResponseBodyWuyingServerListDataDisk setDataDiskSize(Integer dataDiskSize) {
            this.dataDiskSize = dataDiskSize;
            return this;
        }
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerListInstanceInfoList extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>p-0ceitx****c5</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The ID of the elastic network interface (ENI).</p>
         * 
         * <strong>example:</strong>
         * <p>eni-uf65b****dfnt3wb</p>
         */
        @NameInMap("NetworkInterfaceId")
        public String networkInterfaceId;

        public static ListWuyingServerResponseBodyWuyingServerListInstanceInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListInstanceInfoList self = new ListWuyingServerResponseBodyWuyingServerListInstanceInfoList();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListInstanceInfoList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListWuyingServerResponseBodyWuyingServerListInstanceInfoList setNetworkInterfaceId(String networkInterfaceId) {
            this.networkInterfaceId = networkInterfaceId;
            return this;
        }
        public String getNetworkInterfaceId() {
            return this.networkInterfaceId;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerListPrivateIpSets extends TeaModel {
        /**
         * <p>Indicates whether the IP address is the primary private IP address. A value of true indicates the primary private IP address, and a value of false indicates a secondary private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Primary")
        public Boolean primary;

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.1</p>
         */
        @NameInMap("PrivateIpAddress")
        public String privateIpAddress;

        public static ListWuyingServerResponseBodyWuyingServerListPrivateIpSets build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListPrivateIpSets self = new ListWuyingServerResponseBodyWuyingServerListPrivateIpSets();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListPrivateIpSets setPrimary(Boolean primary) {
            this.primary = primary;
            return this;
        }
        public Boolean getPrimary() {
            return this.primary;
        }

        public ListWuyingServerResponseBodyWuyingServerListPrivateIpSets setPrivateIpAddress(String privateIpAddress) {
            this.privateIpAddress = privateIpAddress;
            return this;
        }
        public String getPrivateIpAddress() {
            return this.privateIpAddress;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo extends TeaModel {
        /**
         * <p>The number of vCPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>96</p>
         */
        @NameInMap("Cpu")
        public String cpu;

        /**
         * <p>The number of GPUs.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Gpu")
        public String gpu;

        /**
         * <p>The GPU memory size in MB.</p>
         * 
         * <strong>example:</strong>
         * <p>196608</p>
         */
        @NameInMap("GpuMemory")
        public Integer gpuMemory;

        /**
         * <p>The GPU specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>NVIDIA T4</p>
         */
        @NameInMap("GpuSpec")
        public String gpuSpec;

        /**
         * <p>The memory size in MB.</p>
         * 
         * <strong>example:</strong>
         * <p>393216</p>
         */
        @NameInMap("Memory")
        public Integer memory;

        /**
         * <p>The workstation specification.</p>
         * 
         * <strong>example:</strong>
         * <p>eds.proworkstation_flagship_elite_ne.96c384g.192g4x</p>
         */
        @NameInMap("ServerInstanceType")
        public String serverInstanceType;

        public static ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo self = new ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }
        public String getCpu() {
            return this.cpu;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setGpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
        public String getGpu() {
            return this.gpu;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setGpuMemory(Integer gpuMemory) {
            this.gpuMemory = gpuMemory;
            return this;
        }
        public Integer getGpuMemory() {
            return this.gpuMemory;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setGpuSpec(String gpuSpec) {
            this.gpuSpec = gpuSpec;
            return this;
        }
        public String getGpuSpec() {
            return this.gpuSpec;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setMemory(Integer memory) {
            this.memory = memory;
            return this;
        }
        public Integer getMemory() {
            return this.memory;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo setServerInstanceType(String serverInstanceType) {
            this.serverInstanceType = serverInstanceType;
            return this;
        }
        public String getServerInstanceType() {
            return this.serverInstanceType;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerListServerModelInfo extends TeaModel {
        /**
         * <p>The default inference engine in the deployment configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>vLLM</p>
         */
        @NameInMap("InferenceEngine")
        public String inferenceEngine;

        /**
         * <p>The list of model input modalities.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;text&quot;]</p>
         */
        @NameInMap("InputModalities")
        public java.util.List<String> inputModalities;

        /**
         * <p>The maximum context length in the runtime configuration, measured in tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>16384</p>
         */
        @NameInMap("MaxModelLen")
        public Long maxModelLen;

        /**
         * <p>The maximum concurrency in the runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("MaxNumSeqs")
        public Integer maxNumSeqs;

        /**
         * <p>The model access method. Valid values: Normal for standard access and Lan for LAN access.</p>
         * 
         * <strong>example:</strong>
         * <p>Lan</p>
         */
        @NameInMap("ModelAccessMethod")
        public String modelAccessMethod;

        /**
         * <p>The ID of the real model associated with the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-model</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>The display name of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample model</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The model service inference status reported by the unique persistent session of the workspace. This field is omitted when no status is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("ModelServiceInferenceStatus")
        public String modelServiceInferenceStatus;

        /**
         * <p>The list of model output modalities.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;text&quot;]</p>
         */
        @NameInMap("OutputModalities")
        public java.util.List<String> outputModalities;

        /**
         * <p>The model runtime parameters saved during workspace creation. The key names and JSON value types are returned based on the purchased specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;serviceType&quot;:&quot;ref2va&quot;,&quot;steps&quot;:20}</p>
         */
        @NameInMap("RunConfig")
        public java.util.Map<String, ?> runConfig;

        /**
         * <p>The custom model ID used when accessing the model service.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-model</p>
         */
        @NameInMap("ServedModelName")
        public String servedModelName;

        public static ListWuyingServerResponseBodyWuyingServerListServerModelInfo build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListServerModelInfo self = new ListWuyingServerResponseBodyWuyingServerListServerModelInfo();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setInferenceEngine(String inferenceEngine) {
            this.inferenceEngine = inferenceEngine;
            return this;
        }
        public String getInferenceEngine() {
            return this.inferenceEngine;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setInputModalities(java.util.List<String> inputModalities) {
            this.inputModalities = inputModalities;
            return this;
        }
        public java.util.List<String> getInputModalities() {
            return this.inputModalities;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setMaxModelLen(Long maxModelLen) {
            this.maxModelLen = maxModelLen;
            return this;
        }
        public Long getMaxModelLen() {
            return this.maxModelLen;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setMaxNumSeqs(Integer maxNumSeqs) {
            this.maxNumSeqs = maxNumSeqs;
            return this;
        }
        public Integer getMaxNumSeqs() {
            return this.maxNumSeqs;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setModelAccessMethod(String modelAccessMethod) {
            this.modelAccessMethod = modelAccessMethod;
            return this;
        }
        public String getModelAccessMethod() {
            return this.modelAccessMethod;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setModelServiceInferenceStatus(String modelServiceInferenceStatus) {
            this.modelServiceInferenceStatus = modelServiceInferenceStatus;
            return this;
        }
        public String getModelServiceInferenceStatus() {
            return this.modelServiceInferenceStatus;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setOutputModalities(java.util.List<String> outputModalities) {
            this.outputModalities = outputModalities;
            return this;
        }
        public java.util.List<String> getOutputModalities() {
            return this.outputModalities;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setRunConfig(java.util.Map<String, ?> runConfig) {
            this.runConfig = runConfig;
            return this;
        }
        public java.util.Map<String, ?> getRunConfig() {
            return this.runConfig;
        }

        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo setServedModelName(String servedModelName) {
            this.servedModelName = servedModelName;
            return this;
        }
        public String getServedModelName() {
            return this.servedModelName;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerListSessions extends TeaModel {
        /**
         * <p>The start time of the session in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T08:00:00Z</p>
         */
        @NameInMap("ResourceSessionStartTime")
        public String resourceSessionStartTime;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>user1</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static ListWuyingServerResponseBodyWuyingServerListSessions build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerListSessions self = new ListWuyingServerResponseBodyWuyingServerListSessions();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerListSessions setResourceSessionStartTime(String resourceSessionStartTime) {
            this.resourceSessionStartTime = resourceSessionStartTime;
            return this;
        }
        public String getResourceSessionStartTime() {
            return this.resourceSessionStartTime;
        }

        public ListWuyingServerResponseBodyWuyingServerListSessions setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class ListWuyingServerResponseBodyWuyingServerList extends TeaModel {
        /**
         * <p>The status of adding the instance to a virtual node pool.</p>
         * 
         * <strong>example:</strong>
         * <p>Added</p>
         */
        @NameInMap("AddVirtualNodePoolStatus")
        public String addVirtualNodePoolStatus;

        /**
         * <p>The tenant UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AliUid")
        public Long aliUid;

        /**
         * <p>The bandwidth in Mbps.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Bandwidth")
        public Integer bandwidth;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("BizRegionId")
        public String bizRegionId;

        /**
         * <p>The billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>PrePaid</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-08-02T16:52:11.000+00:00</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The list of data cloud disks.</p>
         */
        @NameInMap("DataDisk")
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListDataDisk> dataDisk;

        /**
         * <p>The maximum number of private IP addresses per elastic network interface (ENI), including the primary IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("EniPrivateIpAddressQuantity")
        public Integer eniPrivateIpAddressQuantity;

        /**
         * <p>The eRDMA activation status. Valid values: disabled, enabling, enabled, and failed.</p>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("ErdmaStatus")
        public String erdmaStatus;

        /**
         * <p>The expiration time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-09-03T16:00:00.000+00:00</p>
         */
        @NameInMap("ExpiredTime")
        public String expiredTime;

        /**
         * <p>The FOTA version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0.0</p>
         */
        @NameInMap("FotaVersion")
        public String fotaVersion;

        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-06****oagaev</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The image name.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Linux 3.2104 LTS 64-bit</p>
         */
        @NameInMap("ImageName")
        public String imageName;

        /**
         * <p>The list of workspace instances.</p>
         */
        @NameInMap("InstanceInfoList")
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListInstanceInfoList> instanceInfoList;

        /**
         * <p>The maximum price for a spot instance.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        @NameInMap("MaxPrice")
        public Float maxPrice;

        /**
         * <p>The internal IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.80.21.149</p>
         */
        @NameInMap("NetworkInterfaceIp")
        public String networkInterfaceIp;

        /**
         * <p>The office network ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-1b****ayv2</p>
         */
        @NameInMap("OfficeSiteId")
        public String officeSiteId;

        /**
         * <p>The office network name.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleOfficeSite</p>
         */
        @NameInMap("OfficeSiteName")
        public String officeSiteName;

        /**
         * <p>The office network type.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMPLE</p>
         */
        @NameInMap("OfficeSiteType")
        public String officeSiteType;

        /**
         * <p>The operating system type.</p>
         * 
         * <strong>example:</strong>
         * <p>Linux</p>
         */
        @NameInMap("OsType")
        public String osType;

        /**
         * <p>The list of policy group IDs.</p>
         */
        @NameInMap("PolicyGroupIdList")
        public java.util.List<String> policyGroupIdList;

        /**
         * <p>The set of private IP addresses, including the primary and secondary IP addresses.</p>
         */
        @NameInMap("PrivateIpSets")
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListPrivateIpSets> privateIpSets;

        /**
         * <p>The status of the resource session.</p>
         * 
         * <strong>example:</strong>
         * <p>Connected</p>
         */
        @NameInMap("ResourceSessionStatus")
        public String resourceSessionStatus;

        /**
         * <p>The list of security group IDs.</p>
         */
        @NameInMap("SecurityGroupIds")
        public java.util.List<String> securityGroupIds;

        /**
         * <p>The instance specifications.</p>
         */
        @NameInMap("ServerInstanceTypeInfo")
        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo serverInstanceTypeInfo;

        /**
         * <p>The model workspace information. This parameter is returned when a real model ID is configured for the delivery group.</p>
         */
        @NameInMap("ServerModelInfo")
        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo serverModelInfo;

        /**
         * <p>The list of sessions.</p>
         */
        @NameInMap("Sessions")
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListSessions> sessions;

        /**
         * <p>The workstation status.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The sub-payment method.</p>
         * 
         * <strong>example:</strong>
         * <p>spot</p>
         */
        @NameInMap("SubPayType")
        public String subPayType;

        /**
         * <p>Whether ASP streaming connection is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportASP")
        public Boolean supportASP;

        /**
         * <p>The system cloud disk category.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        @NameInMap("SystemDiskCategory")
        public String systemDiskCategory;

        /**
         * <p>The ID of the system cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>d-bp1234567890abcde</p>
         */
        @NameInMap("SystemDiskId")
        public String systemDiskId;

        /**
         * <p>The system cloud disk performance level.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("SystemDiskPerformanceLevel")
        public String systemDiskPerformanceLevel;

        /**
         * <p>The system cloud disk size in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("SystemDiskSize")
        public Integer systemDiskSize;

        /**
         * <p>The ID of the scheduled task group.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-bp1234567890abcde</p>
         */
        @NameInMap("TimerGroupId")
        public String timerGroupId;

        /**
         * <p>The list of authorized users.</p>
         */
        @NameInMap("Users")
        public java.util.List<String> users;

        /**
         * <p>The IP address of the Virtual Kubelet node.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.100</p>
         */
        @NameInMap("VirtualKubeletIp")
        public String virtualKubeletIp;

        /**
         * <p>The virtual node pool ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vnp-bp1234567890abcde</p>
         */
        @NameInMap("VirtualNodePoolId")
        public String virtualNodePoolId;

        /**
         * <p>Indicates whether a Virtual Kubelet upgrade is required.</p>
         */
        @NameInMap("VkUpgradeNeeded")
        public Boolean vkUpgradeNeeded;

        /**
         * <p>The Virtual Kubelet version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("VkVersion")
        public String vkVersion;

        /**
         * <p>The workstation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-0byd****8wn2lwi</p>
         */
        @NameInMap("WuyingServerId")
        public String wuyingServerId;

        /**
         * <p>The workstation name.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleServerName</p>
         */
        @NameInMap("WuyingServerName")
        public String wuyingServerName;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static ListWuyingServerResponseBodyWuyingServerList build(java.util.Map<String, ?> map) throws Exception {
            ListWuyingServerResponseBodyWuyingServerList self = new ListWuyingServerResponseBodyWuyingServerList();
            return TeaModel.build(map, self);
        }

        public ListWuyingServerResponseBodyWuyingServerList setAddVirtualNodePoolStatus(String addVirtualNodePoolStatus) {
            this.addVirtualNodePoolStatus = addVirtualNodePoolStatus;
            return this;
        }
        public String getAddVirtualNodePoolStatus() {
            return this.addVirtualNodePoolStatus;
        }

        public ListWuyingServerResponseBodyWuyingServerList setAliUid(Long aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public Long getAliUid() {
            return this.aliUid;
        }

        public ListWuyingServerResponseBodyWuyingServerList setBandwidth(Integer bandwidth) {
            this.bandwidth = bandwidth;
            return this;
        }
        public Integer getBandwidth() {
            return this.bandwidth;
        }

        public ListWuyingServerResponseBodyWuyingServerList setBizRegionId(String bizRegionId) {
            this.bizRegionId = bizRegionId;
            return this;
        }
        public String getBizRegionId() {
            return this.bizRegionId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public ListWuyingServerResponseBodyWuyingServerList setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListWuyingServerResponseBodyWuyingServerList setDataDisk(java.util.List<ListWuyingServerResponseBodyWuyingServerListDataDisk> dataDisk) {
            this.dataDisk = dataDisk;
            return this;
        }
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListDataDisk> getDataDisk() {
            return this.dataDisk;
        }

        public ListWuyingServerResponseBodyWuyingServerList setEniPrivateIpAddressQuantity(Integer eniPrivateIpAddressQuantity) {
            this.eniPrivateIpAddressQuantity = eniPrivateIpAddressQuantity;
            return this;
        }
        public Integer getEniPrivateIpAddressQuantity() {
            return this.eniPrivateIpAddressQuantity;
        }

        public ListWuyingServerResponseBodyWuyingServerList setErdmaStatus(String erdmaStatus) {
            this.erdmaStatus = erdmaStatus;
            return this;
        }
        public String getErdmaStatus() {
            return this.erdmaStatus;
        }

        public ListWuyingServerResponseBodyWuyingServerList setExpiredTime(String expiredTime) {
            this.expiredTime = expiredTime;
            return this;
        }
        public String getExpiredTime() {
            return this.expiredTime;
        }

        public ListWuyingServerResponseBodyWuyingServerList setFotaVersion(String fotaVersion) {
            this.fotaVersion = fotaVersion;
            return this;
        }
        public String getFotaVersion() {
            return this.fotaVersion;
        }

        public ListWuyingServerResponseBodyWuyingServerList setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public ListWuyingServerResponseBodyWuyingServerList setInstanceInfoList(java.util.List<ListWuyingServerResponseBodyWuyingServerListInstanceInfoList> instanceInfoList) {
            this.instanceInfoList = instanceInfoList;
            return this;
        }
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListInstanceInfoList> getInstanceInfoList() {
            return this.instanceInfoList;
        }

        public ListWuyingServerResponseBodyWuyingServerList setMaxPrice(Float maxPrice) {
            this.maxPrice = maxPrice;
            return this;
        }
        public Float getMaxPrice() {
            return this.maxPrice;
        }

        public ListWuyingServerResponseBodyWuyingServerList setNetworkInterfaceIp(String networkInterfaceIp) {
            this.networkInterfaceIp = networkInterfaceIp;
            return this;
        }
        public String getNetworkInterfaceIp() {
            return this.networkInterfaceIp;
        }

        public ListWuyingServerResponseBodyWuyingServerList setOfficeSiteId(String officeSiteId) {
            this.officeSiteId = officeSiteId;
            return this;
        }
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setOfficeSiteName(String officeSiteName) {
            this.officeSiteName = officeSiteName;
            return this;
        }
        public String getOfficeSiteName() {
            return this.officeSiteName;
        }

        public ListWuyingServerResponseBodyWuyingServerList setOfficeSiteType(String officeSiteType) {
            this.officeSiteType = officeSiteType;
            return this;
        }
        public String getOfficeSiteType() {
            return this.officeSiteType;
        }

        public ListWuyingServerResponseBodyWuyingServerList setOsType(String osType) {
            this.osType = osType;
            return this;
        }
        public String getOsType() {
            return this.osType;
        }

        public ListWuyingServerResponseBodyWuyingServerList setPolicyGroupIdList(java.util.List<String> policyGroupIdList) {
            this.policyGroupIdList = policyGroupIdList;
            return this;
        }
        public java.util.List<String> getPolicyGroupIdList() {
            return this.policyGroupIdList;
        }

        public ListWuyingServerResponseBodyWuyingServerList setPrivateIpSets(java.util.List<ListWuyingServerResponseBodyWuyingServerListPrivateIpSets> privateIpSets) {
            this.privateIpSets = privateIpSets;
            return this;
        }
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListPrivateIpSets> getPrivateIpSets() {
            return this.privateIpSets;
        }

        public ListWuyingServerResponseBodyWuyingServerList setResourceSessionStatus(String resourceSessionStatus) {
            this.resourceSessionStatus = resourceSessionStatus;
            return this;
        }
        public String getResourceSessionStatus() {
            return this.resourceSessionStatus;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSecurityGroupIds(java.util.List<String> securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        public ListWuyingServerResponseBodyWuyingServerList setServerInstanceTypeInfo(ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo serverInstanceTypeInfo) {
            this.serverInstanceTypeInfo = serverInstanceTypeInfo;
            return this;
        }
        public ListWuyingServerResponseBodyWuyingServerListServerInstanceTypeInfo getServerInstanceTypeInfo() {
            return this.serverInstanceTypeInfo;
        }

        public ListWuyingServerResponseBodyWuyingServerList setServerModelInfo(ListWuyingServerResponseBodyWuyingServerListServerModelInfo serverModelInfo) {
            this.serverModelInfo = serverModelInfo;
            return this;
        }
        public ListWuyingServerResponseBodyWuyingServerListServerModelInfo getServerModelInfo() {
            return this.serverModelInfo;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSessions(java.util.List<ListWuyingServerResponseBodyWuyingServerListSessions> sessions) {
            this.sessions = sessions;
            return this;
        }
        public java.util.List<ListWuyingServerResponseBodyWuyingServerListSessions> getSessions() {
            return this.sessions;
        }

        public ListWuyingServerResponseBodyWuyingServerList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSubPayType(String subPayType) {
            this.subPayType = subPayType;
            return this;
        }
        public String getSubPayType() {
            return this.subPayType;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSupportASP(Boolean supportASP) {
            this.supportASP = supportASP;
            return this;
        }
        public Boolean getSupportASP() {
            return this.supportASP;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSystemDiskCategory(String systemDiskCategory) {
            this.systemDiskCategory = systemDiskCategory;
            return this;
        }
        public String getSystemDiskCategory() {
            return this.systemDiskCategory;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSystemDiskId(String systemDiskId) {
            this.systemDiskId = systemDiskId;
            return this;
        }
        public String getSystemDiskId() {
            return this.systemDiskId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSystemDiskPerformanceLevel(String systemDiskPerformanceLevel) {
            this.systemDiskPerformanceLevel = systemDiskPerformanceLevel;
            return this;
        }
        public String getSystemDiskPerformanceLevel() {
            return this.systemDiskPerformanceLevel;
        }

        public ListWuyingServerResponseBodyWuyingServerList setSystemDiskSize(Integer systemDiskSize) {
            this.systemDiskSize = systemDiskSize;
            return this;
        }
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

        public ListWuyingServerResponseBodyWuyingServerList setTimerGroupId(String timerGroupId) {
            this.timerGroupId = timerGroupId;
            return this;
        }
        public String getTimerGroupId() {
            return this.timerGroupId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setUsers(java.util.List<String> users) {
            this.users = users;
            return this;
        }
        public java.util.List<String> getUsers() {
            return this.users;
        }

        public ListWuyingServerResponseBodyWuyingServerList setVirtualKubeletIp(String virtualKubeletIp) {
            this.virtualKubeletIp = virtualKubeletIp;
            return this;
        }
        public String getVirtualKubeletIp() {
            return this.virtualKubeletIp;
        }

        public ListWuyingServerResponseBodyWuyingServerList setVirtualNodePoolId(String virtualNodePoolId) {
            this.virtualNodePoolId = virtualNodePoolId;
            return this;
        }
        public String getVirtualNodePoolId() {
            return this.virtualNodePoolId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setVkUpgradeNeeded(Boolean vkUpgradeNeeded) {
            this.vkUpgradeNeeded = vkUpgradeNeeded;
            return this;
        }
        public Boolean getVkUpgradeNeeded() {
            return this.vkUpgradeNeeded;
        }

        public ListWuyingServerResponseBodyWuyingServerList setVkVersion(String vkVersion) {
            this.vkVersion = vkVersion;
            return this;
        }
        public String getVkVersion() {
            return this.vkVersion;
        }

        public ListWuyingServerResponseBodyWuyingServerList setWuyingServerId(String wuyingServerId) {
            this.wuyingServerId = wuyingServerId;
            return this;
        }
        public String getWuyingServerId() {
            return this.wuyingServerId;
        }

        public ListWuyingServerResponseBodyWuyingServerList setWuyingServerName(String wuyingServerName) {
            this.wuyingServerName = wuyingServerName;
            return this;
        }
        public String getWuyingServerName() {
            return this.wuyingServerName;
        }

        public ListWuyingServerResponseBodyWuyingServerList setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
