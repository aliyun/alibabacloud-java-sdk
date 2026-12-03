// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class DescribeReplicationJobsResponseBody extends TeaModel {
    /**
     * <p>The page number of the migration task list.</p>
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

    @NameInMap("ReplicationJobs")
    public DescribeReplicationJobsResponseBodyReplicationJobs replicationJobs;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6E1187E8-843A-4850-B97E-2F17F00D48F7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of migration jobs.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeReplicationJobsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeReplicationJobsResponseBody self = new DescribeReplicationJobsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeReplicationJobsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeReplicationJobsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeReplicationJobsResponseBody setReplicationJobs(DescribeReplicationJobsResponseBodyReplicationJobs replicationJobs) {
        this.replicationJobs = replicationJobs;
        return this;
    }
    public DescribeReplicationJobsResponseBodyReplicationJobs getReplicationJobs() {
        return this.replicationJobs;
    }

    public DescribeReplicationJobsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeReplicationJobsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart extends TeaModel {
        @NameInMap("Block")
        public Boolean block;

        @NameInMap("Device")
        public String device;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart> part;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts setPart(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk extends TeaModel {
        @NameInMap("Index")
        public Integer index;

        @NameInMap("Parts")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts parts;

        @NameInMap("Size")
        public Integer size;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk setIndex(Integer index) {
            this.index = index;
            return this;
        }
        public Integer getIndex() {
            return this.index;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk setParts(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDiskParts getParts() {
            return this.parts;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks extends TeaModel {
        @NameInMap("DataDisk")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk> dataDisk;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks setDataDisk(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk> dataDisk) {
            this.dataDisk = dataDisk;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisksDataDisk> getDataDisk() {
            return this.dataDisk;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart extends TeaModel {
        @NameInMap("Block")
        public Boolean block;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart> part;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts setPart(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData extends TeaModel {
        @NameInMap("DiskId")
        public String diskId;

        @NameInMap("LVM")
        public Boolean LVM;

        @NameInMap("Parts")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts parts;

        @NameInMap("Size")
        public Integer size;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData setDiskId(String diskId) {
            this.diskId = diskId;
            return this;
        }
        public String getDiskId() {
            return this.diskId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData setLVM(Boolean LVM) {
            this.LVM = LVM;
            return this;
        }
        public Boolean getLVM() {
            return this.LVM;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData setParts(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataDataParts getParts() {
            return this.parts;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData extends TeaModel {
        @NameInMap("Data")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData> data;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData setData(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksDataData> getData() {
            return this.data;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart extends TeaModel {
        @NameInMap("Block")
        public Boolean block;

        @NameInMap("Path")
        public String path;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts extends TeaModel {
        @NameInMap("Part")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart> part;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts setPart(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart> part) {
            this.part = part;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemPartsPart> getPart() {
            return this.part;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem extends TeaModel {
        @NameInMap("DiskId")
        public String diskId;

        @NameInMap("LVM")
        public Boolean LVM;

        @NameInMap("Parts")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts parts;

        @NameInMap("Size")
        public Integer size;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem setDiskId(String diskId) {
            this.diskId = diskId;
            return this;
        }
        public String getDiskId() {
            return this.diskId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem setLVM(Boolean LVM) {
            this.LVM = LVM;
            return this;
        }
        public Boolean getLVM() {
            return this.LVM;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem setParts(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts parts) {
            this.parts = parts;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystemParts getParts() {
            return this.parts;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks extends TeaModel {
        @NameInMap("Data")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData data;

        @NameInMap("System")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem system;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks setData(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData data) {
            this.data = data;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksData getData() {
            return this.data;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks setSystem(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem system) {
            this.system = system;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisksSystem getSystem() {
            return this.system;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>i-xxxxxx14hsjdf</p>
         */
        @NameInMap("CheckInstanceId")
        public String checkInstanceId;

        /**
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("CheckStatus")
        public String checkStatus;

        /**
         * <strong>example:</strong>
         * <p>2026-09-01T00:00:01Z</p>
         */
        @NameInMap("CheckTime")
        public String checkTime;

        /**
         * <strong>example:</strong>
         * <p>{&quot;error_code&quot;:&quot;InternalError&quot;}</p>
         */
        @NameInMap("ErrorInfo")
        public String errorInfo;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance setCheckInstanceId(String checkInstanceId) {
            this.checkInstanceId = checkInstanceId;
            return this;
        }
        public String getCheckInstanceId() {
            return this.checkInstanceId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance setCheckStatus(String checkStatus) {
            this.checkStatus = checkStatus;
            return this;
        }
        public String getCheckStatus() {
            return this.checkStatus;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance setCheckTime(String checkTime) {
            this.checkTime = checkTime;
            return this;
        }
        public String getCheckTime() {
            return this.checkTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance setErrorInfo(String errorInfo) {
            this.errorInfo = errorInfo;
            return this;
        }
        public String getErrorInfo() {
            return this.errorInfo;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances extends TeaModel {
        @NameInMap("LaunchCheckInstance")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance> launchCheckInstance;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances setLaunchCheckInstance(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance> launchCheckInstance) {
            this.launchCheckInstance = launchCheckInstance;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstancesLaunchCheckInstance> getLaunchCheckInstance() {
            return this.launchCheckInstance;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun extends TeaModel {
        @NameInMap("EndTime")
        public String endTime;

        @NameInMap("ImageId")
        public String imageId;

        @NameInMap("StartTime")
        public String startTime;

        @NameInMap("Type")
        public String type;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns extends TeaModel {
        @NameInMap("ReplicationJobRun")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun> replicationJobRun;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns setReplicationJobRun(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun> replicationJobRun) {
            this.replicationJobRun = replicationJobRun;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRunsReplicationJobRun> getReplicationJobRun() {
            return this.replicationJobRun;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart extends TeaModel {
        @NameInMap("Block")
        public Boolean block;

        @NameInMap("Device")
        public String device;

        @NameInMap("SizeBytes")
        public Long sizeBytes;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart setBlock(Boolean block) {
            this.block = block;
            return this;
        }
        public Boolean getBlock() {
            return this.block;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts extends TeaModel {
        @NameInMap("SystemDiskPart")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart> systemDiskPart;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts setSystemDiskPart(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart> systemDiskPart) {
            this.systemDiskPart = systemDiskPart;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskPartsSystemDiskPart> getSystemDiskPart() {
            return this.systemDiskPart;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag extends TeaModel {
        @NameInMap("Key")
        public String key;

        @NameInMap("Value")
        public String value;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags extends TeaModel {
        @NameInMap("Tag")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag> tag;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags setTag(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag> tag) {
            this.tag = tag;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTagsTag> getTag() {
            return this.tag;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob extends TeaModel {
        @NameInMap("BusinessStatus")
        public String businessStatus;

        @NameInMap("ContainerNamespace")
        public String containerNamespace;

        @NameInMap("ContainerRepository")
        public String containerRepository;

        @NameInMap("ContainerTag")
        public String containerTag;

        @NameInMap("CreationTime")
        public String creationTime;

        @NameInMap("DataDisks")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks dataDisks;

        @NameInMap("Description")
        public String description;

        @NameInMap("Disks")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks disks;

        @NameInMap("EndTime")
        public String endTime;

        @NameInMap("ErrorCode")
        public String errorCode;

        @NameInMap("Frequency")
        public Integer frequency;

        @NameInMap("ImageId")
        public String imageId;

        @NameInMap("ImageName")
        public String imageName;

        @NameInMap("InstanceId")
        public String instanceId;

        @NameInMap("InstanceRamRole")
        public String instanceRamRole;

        @NameInMap("InstanceType")
        public String instanceType;

        @NameInMap("JobId")
        public String jobId;

        @NameInMap("JobType")
        public Integer jobType;

        @NameInMap("LaunchCheckInstances")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances launchCheckInstances;

        @NameInMap("LaunchTemplateId")
        public String launchTemplateId;

        @NameInMap("LaunchTemplateVersion")
        public String launchTemplateVersion;

        @NameInMap("LicenseType")
        public String licenseType;

        @NameInMap("MaxNumberOfImageToKeep")
        public Integer maxNumberOfImageToKeep;

        @NameInMap("Name")
        public String name;

        @NameInMap("NetMode")
        public Integer netMode;

        @NameInMap("Progress")
        public Float progress;

        @NameInMap("RegionId")
        public String regionId;

        @NameInMap("ReplicationJobRuns")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns replicationJobRuns;

        @NameInMap("ReplicationParameters")
        public String replicationParameters;

        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        @NameInMap("RunOnce")
        public Boolean runOnce;

        @NameInMap("ScheduledStartTime")
        public String scheduledStartTime;

        @NameInMap("SourceId")
        public String sourceId;

        @NameInMap("StartTime")
        public String startTime;

        @NameInMap("Status")
        public String status;

        @NameInMap("StatusInfo")
        public String statusInfo;

        @NameInMap("SystemDiskParts")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts systemDiskParts;

        @NameInMap("SystemDiskSize")
        public Integer systemDiskSize;

        @NameInMap("Tags")
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags tags;

        @NameInMap("TargetType")
        public String targetType;

        @NameInMap("TransitionInstanceId")
        public String transitionInstanceId;

        @NameInMap("VSwitchId")
        public String vSwitchId;

        @NameInMap("ValidTime")
        public String validTime;

        @NameInMap("VpcId")
        public String vpcId;

        @NameInMap("WorkgroupId")
        public String workgroupId;

        public static DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob self = new DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setBusinessStatus(String businessStatus) {
            this.businessStatus = businessStatus;
            return this;
        }
        public String getBusinessStatus() {
            return this.businessStatus;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setContainerNamespace(String containerNamespace) {
            this.containerNamespace = containerNamespace;
            return this;
        }
        public String getContainerNamespace() {
            return this.containerNamespace;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setContainerRepository(String containerRepository) {
            this.containerRepository = containerRepository;
            return this;
        }
        public String getContainerRepository() {
            return this.containerRepository;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setContainerTag(String containerTag) {
            this.containerTag = containerTag;
            return this;
        }
        public String getContainerTag() {
            return this.containerTag;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setDataDisks(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks dataDisks) {
            this.dataDisks = dataDisks;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDataDisks getDataDisks() {
            return this.dataDisks;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setDisks(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks disks) {
            this.disks = disks;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobDisks getDisks() {
            return this.disks;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setFrequency(Integer frequency) {
            this.frequency = frequency;
            return this;
        }
        public Integer getFrequency() {
            return this.frequency;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setInstanceRamRole(String instanceRamRole) {
            this.instanceRamRole = instanceRamRole;
            return this;
        }
        public String getInstanceRamRole() {
            return this.instanceRamRole;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setJobType(Integer jobType) {
            this.jobType = jobType;
            return this;
        }
        public Integer getJobType() {
            return this.jobType;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setLaunchCheckInstances(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances launchCheckInstances) {
            this.launchCheckInstances = launchCheckInstances;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobLaunchCheckInstances getLaunchCheckInstances() {
            return this.launchCheckInstances;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setLaunchTemplateId(String launchTemplateId) {
            this.launchTemplateId = launchTemplateId;
            return this;
        }
        public String getLaunchTemplateId() {
            return this.launchTemplateId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setLaunchTemplateVersion(String launchTemplateVersion) {
            this.launchTemplateVersion = launchTemplateVersion;
            return this;
        }
        public String getLaunchTemplateVersion() {
            return this.launchTemplateVersion;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setLicenseType(String licenseType) {
            this.licenseType = licenseType;
            return this;
        }
        public String getLicenseType() {
            return this.licenseType;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setMaxNumberOfImageToKeep(Integer maxNumberOfImageToKeep) {
            this.maxNumberOfImageToKeep = maxNumberOfImageToKeep;
            return this;
        }
        public Integer getMaxNumberOfImageToKeep() {
            return this.maxNumberOfImageToKeep;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setNetMode(Integer netMode) {
            this.netMode = netMode;
            return this;
        }
        public Integer getNetMode() {
            return this.netMode;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setProgress(Float progress) {
            this.progress = progress;
            return this;
        }
        public Float getProgress() {
            return this.progress;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setReplicationJobRuns(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns replicationJobRuns) {
            this.replicationJobRuns = replicationJobRuns;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobReplicationJobRuns getReplicationJobRuns() {
            return this.replicationJobRuns;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setReplicationParameters(String replicationParameters) {
            this.replicationParameters = replicationParameters;
            return this;
        }
        public String getReplicationParameters() {
            return this.replicationParameters;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setRunOnce(Boolean runOnce) {
            this.runOnce = runOnce;
            return this;
        }
        public Boolean getRunOnce() {
            return this.runOnce;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setScheduledStartTime(String scheduledStartTime) {
            this.scheduledStartTime = scheduledStartTime;
            return this;
        }
        public String getScheduledStartTime() {
            return this.scheduledStartTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setStatusInfo(String statusInfo) {
            this.statusInfo = statusInfo;
            return this;
        }
        public String getStatusInfo() {
            return this.statusInfo;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setSystemDiskParts(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts systemDiskParts) {
            this.systemDiskParts = systemDiskParts;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobSystemDiskParts getSystemDiskParts() {
            return this.systemDiskParts;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setSystemDiskSize(Integer systemDiskSize) {
            this.systemDiskSize = systemDiskSize;
            return this;
        }
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setTags(DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags tags) {
            this.tags = tags;
            return this;
        }
        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJobTags getTags() {
            return this.tags;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setTargetType(String targetType) {
            this.targetType = targetType;
            return this;
        }
        public String getTargetType() {
            return this.targetType;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setTransitionInstanceId(String transitionInstanceId) {
            this.transitionInstanceId = transitionInstanceId;
            return this;
        }
        public String getTransitionInstanceId() {
            return this.transitionInstanceId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setValidTime(String validTime) {
            this.validTime = validTime;
            return this;
        }
        public String getValidTime() {
            return this.validTime;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob setWorkgroupId(String workgroupId) {
            this.workgroupId = workgroupId;
            return this;
        }
        public String getWorkgroupId() {
            return this.workgroupId;
        }

    }

    public static class DescribeReplicationJobsResponseBodyReplicationJobs extends TeaModel {
        @NameInMap("ReplicationJob")
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob> replicationJob;

        public static DescribeReplicationJobsResponseBodyReplicationJobs build(java.util.Map<String, ?> map) throws Exception {
            DescribeReplicationJobsResponseBodyReplicationJobs self = new DescribeReplicationJobsResponseBodyReplicationJobs();
            return TeaModel.build(map, self);
        }

        public DescribeReplicationJobsResponseBodyReplicationJobs setReplicationJob(java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob> replicationJob) {
            this.replicationJob = replicationJob;
            return this;
        }
        public java.util.List<DescribeReplicationJobsResponseBodyReplicationJobsReplicationJob> getReplicationJob() {
            return this.replicationJob;
        }

    }

}
