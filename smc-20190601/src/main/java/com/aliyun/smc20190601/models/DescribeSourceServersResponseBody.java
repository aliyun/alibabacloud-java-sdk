// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class DescribeSourceServersResponseBody extends TeaModel {
    /**
     * <p>The page number of the migration source list.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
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
     * <p>410E6073-66D0-45D3-AB3E-4DC3F5E4****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("SourceServers")
    public DescribeSourceServersResponseBodySourceServers sourceServers;

    /**
     * <p>The total number of migration sources.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeSourceServersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSourceServersResponseBody self = new DescribeSourceServersResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSourceServersResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSourceServersResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeSourceServersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSourceServersResponseBody setSourceServers(DescribeSourceServersResponseBodySourceServers sourceServers) {
        this.sourceServers = sourceServers;
        return this;
    }
    public DescribeSourceServersResponseBodySourceServers getSourceServers() {
        return this.sourceServers;
    }

    public DescribeSourceServersResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart extends TeaModel {
        @NameInMap("CanBlock")
        public Boolean canBlock;

        @NameInMap("Device")
        public String device;

        @NameInMap("Need")
        public Boolean need;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart self = new DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart setCanBlock(Boolean canBlock) {
            this.canBlock = canBlock;
            return this;
        }
        public Boolean getCanBlock() {
            return this.canBlock;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart setNeed(Boolean need) {
            this.need = need;
            return this;
        }
        public Boolean getNeed() {
            return this.need;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart> part;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts self = new DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts setPart(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk extends TeaModel {
        @NameInMap("Index")
        public Integer index;

        @NameInMap("Parts")
        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts parts;

        @NameInMap("Path")
        public String path;

        @NameInMap("Size")
        public Integer size;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk self = new DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk setParts(DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDiskParts getParts() {
            return this.parts;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDataDisks extends TeaModel {
        @NameInMap("DataDisk")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk> dataDisk;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDataDisks build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDataDisks self = new DescribeSourceServersResponseBodySourceServersSourceServerDataDisks();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisks setDataDisk(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk> dataDisk) {
            this.dataDisk = dataDisk;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDataDisksDataDisk> getDataDisk() {
            return this.dataDisk;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart extends TeaModel {
        @NameInMap("CanBlock")
        public Boolean canBlock;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        @NameInMap("Type")
        public String type;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart setCanBlock(Boolean canBlock) {
            this.canBlock = canBlock;
            return this;
        }
        public Boolean getCanBlock() {
            return this.canBlock;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart> part;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts setPart(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData extends TeaModel {
        @NameInMap("Offset")
        public Long offset;

        @NameInMap("Parts")
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts parts;

        @NameInMap("Size")
        public Integer size;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData setOffset(Long offset) {
            this.offset = offset;
            return this;
        }
        public Long getOffset() {
            return this.offset;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData setParts(DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataDataParts getParts() {
            return this.parts;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksData extends TeaModel {
        @NameInMap("Data")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData> data;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksData build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksData self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksData();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksData setData(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksDataData> getData() {
            return this.data;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart extends TeaModel {
        @NameInMap("CanBlock")
        public Boolean canBlock;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        @NameInMap("Type")
        public String type;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart setCanBlock(Boolean canBlock) {
            this.canBlock = canBlock;
            return this;
        }
        public Boolean getCanBlock() {
            return this.canBlock;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart> part;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts setPart(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem extends TeaModel {
        @NameInMap("Offset")
        public Long offset;

        @NameInMap("Parts")
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts parts;

        @NameInMap("Size")
        public Integer size;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem self = new DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem setOffset(Long offset) {
            this.offset = offset;
            return this;
        }
        public Long getOffset() {
            return this.offset;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem setParts(DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystemParts getParts() {
            return this.parts;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerDisks extends TeaModel {
        @NameInMap("Data")
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksData data;

        /**
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("System")
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem system;

        public static DescribeSourceServersResponseBodySourceServersSourceServerDisks build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerDisks self = new DescribeSourceServersResponseBodySourceServersSourceServerDisks();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisks setData(DescribeSourceServersResponseBodySourceServersSourceServerDisksData data) {
            this.data = data;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksData getData() {
            return this.data;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerDisks setSystem(DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem system) {
            this.system = system;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDisksSystem getSystem() {
            return this.system;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart extends TeaModel {
        @NameInMap("CanBlock")
        public Boolean canBlock;

        @NameInMap("Device")
        public String device;

        @NameInMap("Need")
        public Boolean need;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart self = new DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart setCanBlock(Boolean canBlock) {
            this.canBlock = canBlock;
            return this;
        }
        public Boolean getCanBlock() {
            return this.canBlock;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart setNeed(Boolean need) {
            this.need = need;
            return this;
        }
        public Boolean getNeed() {
            return this.need;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts extends TeaModel {
        @NameInMap("SystemDiskPart")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart> systemDiskPart;

        public static DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts self = new DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts setSystemDiskPart(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart> systemDiskPart) {
            this.systemDiskPart = systemDiskPart;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskPartsSystemDiskPart> getSystemDiskPart() {
            return this.systemDiskPart;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerTagsTag extends TeaModel {
        @NameInMap("Key")
        public String key;

        @NameInMap("Value")
        public String value;

        public static DescribeSourceServersResponseBodySourceServersSourceServerTagsTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerTagsTag self = new DescribeSourceServersResponseBodySourceServersSourceServerTagsTag();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerTagsTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerTagsTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServerTags extends TeaModel {
        @NameInMap("Tag")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerTagsTag> tag;

        public static DescribeSourceServersResponseBodySourceServersSourceServerTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServerTags self = new DescribeSourceServersResponseBodySourceServersSourceServerTags();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServerTags setTag(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerTagsTag> tag) {
            this.tag = tag;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServerTagsTag> getTag() {
            return this.tag;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServersSourceServer extends TeaModel {
        @NameInMap("AgentVersion")
        public String agentVersion;

        @NameInMap("Architecture")
        public String architecture;

        @NameInMap("CreationTime")
        public String creationTime;

        @NameInMap("DataDisks")
        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisks dataDisks;

        @NameInMap("Description")
        public String description;

        /**
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("Disks")
        public DescribeSourceServersResponseBodySourceServersSourceServerDisks disks;

        @NameInMap("ErrorCode")
        public String errorCode;

        @NameInMap("HeartbeatRate")
        public Integer heartbeatRate;

        @NameInMap("JobId")
        public String jobId;

        @NameInMap("KernelLevel")
        public Integer kernelLevel;

        @NameInMap("Name")
        public String name;

        @NameInMap("Platform")
        public String platform;

        @NameInMap("ReplicationDriver")
        public String replicationDriver;

        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        @NameInMap("SourceId")
        public String sourceId;

        @NameInMap("State")
        public String state;

        @NameInMap("StatusInfo")
        public String statusInfo;

        @NameInMap("SystemDiskParts")
        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts systemDiskParts;

        @NameInMap("SystemDiskSize")
        public Integer systemDiskSize;

        @NameInMap("SystemInfo")
        public String systemInfo;

        @NameInMap("Tags")
        public DescribeSourceServersResponseBodySourceServersSourceServerTags tags;

        @NameInMap("WorkgroupId")
        public String workgroupId;

        public static DescribeSourceServersResponseBodySourceServersSourceServer build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServersSourceServer self = new DescribeSourceServersResponseBodySourceServersSourceServer();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setAgentVersion(String agentVersion) {
            this.agentVersion = agentVersion;
            return this;
        }
        public String getAgentVersion() {
            return this.agentVersion;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setArchitecture(String architecture) {
            this.architecture = architecture;
            return this;
        }
        public String getArchitecture() {
            return this.architecture;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setDataDisks(DescribeSourceServersResponseBodySourceServersSourceServerDataDisks dataDisks) {
            this.dataDisks = dataDisks;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDataDisks getDataDisks() {
            return this.dataDisks;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setDisks(DescribeSourceServersResponseBodySourceServersSourceServerDisks disks) {
            this.disks = disks;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerDisks getDisks() {
            return this.disks;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setHeartbeatRate(Integer heartbeatRate) {
            this.heartbeatRate = heartbeatRate;
            return this;
        }
        public Integer getHeartbeatRate() {
            return this.heartbeatRate;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setKernelLevel(Integer kernelLevel) {
            this.kernelLevel = kernelLevel;
            return this;
        }
        public Integer getKernelLevel() {
            return this.kernelLevel;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setReplicationDriver(String replicationDriver) {
            this.replicationDriver = replicationDriver;
            return this;
        }
        public String getReplicationDriver() {
            return this.replicationDriver;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setStatusInfo(String statusInfo) {
            this.statusInfo = statusInfo;
            return this;
        }
        public String getStatusInfo() {
            return this.statusInfo;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setSystemDiskParts(DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts systemDiskParts) {
            this.systemDiskParts = systemDiskParts;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerSystemDiskParts getSystemDiskParts() {
            return this.systemDiskParts;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setSystemDiskSize(Integer systemDiskSize) {
            this.systemDiskSize = systemDiskSize;
            return this;
        }
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setSystemInfo(String systemInfo) {
            this.systemInfo = systemInfo;
            return this;
        }
        public String getSystemInfo() {
            return this.systemInfo;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setTags(DescribeSourceServersResponseBodySourceServersSourceServerTags tags) {
            this.tags = tags;
            return this;
        }
        public DescribeSourceServersResponseBodySourceServersSourceServerTags getTags() {
            return this.tags;
        }

        public DescribeSourceServersResponseBodySourceServersSourceServer setWorkgroupId(String workgroupId) {
            this.workgroupId = workgroupId;
            return this;
        }
        public String getWorkgroupId() {
            return this.workgroupId;
        }

    }

    public static class DescribeSourceServersResponseBodySourceServers extends TeaModel {
        @NameInMap("SourceServer")
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServer> sourceServer;

        public static DescribeSourceServersResponseBodySourceServers build(java.util.Map<String, ?> map) throws Exception {
            DescribeSourceServersResponseBodySourceServers self = new DescribeSourceServersResponseBodySourceServers();
            return TeaModel.build(map, self);
        }

        public DescribeSourceServersResponseBodySourceServers setSourceServer(java.util.List<DescribeSourceServersResponseBodySourceServersSourceServer> sourceServer) {
            this.sourceServer = sourceServer;
            return this;
        }
        public java.util.List<DescribeSourceServersResponseBodySourceServersSourceServer> getSourceServer() {
            return this.sourceServer;
        }

    }

}
