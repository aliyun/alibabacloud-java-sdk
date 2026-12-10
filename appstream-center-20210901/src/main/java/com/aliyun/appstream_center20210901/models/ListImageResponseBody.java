// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListImageResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The total count.</p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The returned data object.</p>
     */
    @NameInMap("Data")
    public java.util.List<ListImageResponseBodyData> data;

    /**
     * <p>The message returned in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The page number of the returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of items returned per page.</p>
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
     * <p>8737D130-BFD0-5D51-96F6-C08EB1139A25</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListImageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListImageResponseBody self = new ListImageResponseBody();
        return TeaModel.build(map, self);
    }

    public ListImageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListImageResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListImageResponseBody setData(java.util.List<ListImageResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListImageResponseBodyData> getData() {
        return this.data;
    }

    public ListImageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListImageResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListImageResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListImageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListImageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListImageResponseBodyDataAppList extends TeaModel {
        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ca-xxx</p>
         */
        @NameInMap("AppId")
        public String appId;

        /**
         * <p>The application name.</p>
         * 
         * <strong>example:</strong>
         * <p>Application name</p>
         */
        @NameInMap("AppName")
        public String appName;

        public static ListImageResponseBodyDataAppList build(java.util.Map<String, ?> map) throws Exception {
            ListImageResponseBodyDataAppList self = new ListImageResponseBodyDataAppList();
            return TeaModel.build(map, self);
        }

        public ListImageResponseBodyDataAppList setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public ListImageResponseBodyDataAppList setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

    }

    public static class ListImageResponseBodyDataImageRegionDistributeList extends TeaModel {
        /**
         * <p>The image ID. System image IDs have specific meanings, while custom image IDs are automatically generated.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-xxx</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The progress percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>70%</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The supported region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The image version.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxx</p>
         */
        @NameInMap("VersionId")
        public String versionId;

        public static ListImageResponseBodyDataImageRegionDistributeList build(java.util.Map<String, ?> map) throws Exception {
            ListImageResponseBodyDataImageRegionDistributeList self = new ListImageResponseBodyDataImageRegionDistributeList();
            return TeaModel.build(map, self);
        }

        public ListImageResponseBodyDataImageRegionDistributeList setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public ListImageResponseBodyDataImageRegionDistributeList setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public ListImageResponseBodyDataImageRegionDistributeList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListImageResponseBodyDataImageRegionDistributeList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListImageResponseBodyDataImageRegionDistributeList setVersionId(String versionId) {
            this.versionId = versionId;
            return this;
        }
        public String getVersionId() {
            return this.versionId;
        }

    }

    public static class ListImageResponseBodyDataSnapshotList extends TeaModel {
        /**
         * <p>The object type to which the disk associated with the snapshot is attached.</p>
         * <ul>
         * <li><code>user</code>: Attached to a user.</li>
         * <li><code>node</code>: Attached to a resource node.</li>
         * <li><code>appInstancePersistent</code>: Attached to a persistent session.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>node</p>
         */
        @NameInMap("BindType")
        public String bindType;

        /**
         * <p>The cloud disk type of the disk corresponding to the snapshot. Valid values:</p>
         * <ul>
         * <li><code>cloud</code>: Standard cloud disk.</li>
         * <li><code>cloud_efficiency</code>: Ultra disk.</li>
         * <li><code>cloud_ssd</code>: Standard SSD.</li>
         * <li><code>cloud_essd</code>: ESSD.</li>
         * <li><code>cloud_auto</code>: ESSD AutoPL.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("DiskCategory")
        public String diskCategory;

        /**
         * <p>The specific purpose classification of the cloud disk. Valid values:</p>
         * <ul>
         * <li><code>COMPONENT_WY</code>: WUYING component disk.</li>
         * <li><code>COMPONENT_BIZ</code>: business component disk.</li>
         * <li><code>COMPONENT_GPU</code>: GPU component disk.</li>
         * <li><code>USER_SYSTEM</code>: user system cloud disk.</li>
         * <li><code>USER_DATA</code>: user data cloud disk.</li>
         * <li><code>CONTAINER_IMAGE</code>: container image disk.</li>
         * <li><code>CACHE_OSS</code>: Object Storage Service (OSS) cache disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONTAINER_IMAGE</p>
         */
        @NameInMap("DiskSubType")
        public String diskSubType;

        /**
         * <p>The purpose of the cloud disk corresponding to the snapshot. Valid values:</p>
         * <ul>
         * <li><code>SYSTEM</code>: system cloud disk.</li>
         * <li><code>DATA</code>: data cloud disk that retains data.</li>
         * <li><code>IMMUTABLE_DATA</code>: read-only data cloud disk that does not retain data.</li>
         * <li><code>COMPONENT</code>: component disk used to provide runtime components.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DATA</p>
         */
        @NameInMap("DiskType")
        public String diskType;

        /**
         * <p>The size of the disk corresponding to the snapshot, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("Size")
        public Integer size;

        /**
         * <p>The snapshot ID, which is used together with VersionId to identify the snapshot and its version.</p>
         * 
         * <strong>example:</strong>
         * <p>snap-WuyingW****</p>
         */
        @NameInMap("SnapshotId")
        public String snapshotId;

        /**
         * <p>The snapshot version identifier, which is used together with SnapshotId.</p>
         * 
         * <strong>example:</strong>
         * <p>sv-0aae4rg****</p>
         */
        @NameInMap("VersionId")
        public String versionId;

        public static ListImageResponseBodyDataSnapshotList build(java.util.Map<String, ?> map) throws Exception {
            ListImageResponseBodyDataSnapshotList self = new ListImageResponseBodyDataSnapshotList();
            return TeaModel.build(map, self);
        }

        public ListImageResponseBodyDataSnapshotList setBindType(String bindType) {
            this.bindType = bindType;
            return this;
        }
        public String getBindType() {
            return this.bindType;
        }

        public ListImageResponseBodyDataSnapshotList setDiskCategory(String diskCategory) {
            this.diskCategory = diskCategory;
            return this;
        }
        public String getDiskCategory() {
            return this.diskCategory;
        }

        public ListImageResponseBodyDataSnapshotList setDiskSubType(String diskSubType) {
            this.diskSubType = diskSubType;
            return this;
        }
        public String getDiskSubType() {
            return this.diskSubType;
        }

        public ListImageResponseBodyDataSnapshotList setDiskType(String diskType) {
            this.diskType = diskType;
            return this;
        }
        public String getDiskType() {
            return this.diskType;
        }

        public ListImageResponseBodyDataSnapshotList setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

        public ListImageResponseBodyDataSnapshotList setSnapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }
        public String getSnapshotId() {
            return this.snapshotId;
        }

        public ListImageResponseBodyDataSnapshotList setVersionId(String versionId) {
            this.versionId = versionId;
            return this;
        }
        public String getVersionId() {
            return this.versionId;
        }

    }

    public static class ListImageResponseBodyDataTagList extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>1630348213973321</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>inner</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListImageResponseBodyDataTagList build(java.util.Map<String, ?> map) throws Exception {
            ListImageResponseBodyDataTagList self = new ListImageResponseBodyDataTagList();
            return TeaModel.build(map, self);
        }

        public ListImageResponseBodyDataTagList setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListImageResponseBodyDataTagList setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListImageResponseBodyData extends TeaModel {
        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("AliUid")
        public Long aliUid;

        /**
         * <p>The application configurations.</p>
         */
        @NameInMap("AppList")
        public java.util.List<ListImageResponseBodyDataAppList> appList;

        /**
         * <p>The base image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-xxx</p>
         */
        @NameInMap("BaseImageId")
        public String baseImageId;

        /**
         * <p>The base image version.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxx</p>
         */
        @NameInMap("BaseImageVersion")
        public String baseImageVersion;

        /**
         * <p>The business type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizType")
        public Integer bizType;

        /**
         * <p>Indicates whether compatibility mode is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CompatibleMode")
        public Boolean compatibleMode;

        /**
         * <p>The size of the data cloud disk. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("DataDiskSize")
        public Integer dataDiskSize;

        /**
         * <p>The image description.</p>
         * 
         * <strong>example:</strong>
         * <p>Description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The distribution name.</p>
         * 
         * <strong>example:</strong>
         * <p>Ubuntu 22.04 64-bit</p>
         */
        @NameInMap("Distro")
        public String distro;

        /**
         * <p>The driver information list.</p>
         */
        @NameInMap("DriverList")
        public java.util.List<String> driverList;

        /**
         * <p>The ID of the environment where the image is used.</p>
         * 
         * <strong>example:</strong>
         * <p>env-164c321f405ca84143e4b730dbe4</p>
         */
        @NameInMap("EnvironmentId")
        public String environmentId;

        /**
         * <p>The list of image feature tags.</p>
         */
        @NameInMap("FeatureList")
        public java.util.List<String> featureList;

        /**
         * <blockquote>
         * <p>This parameter is not available for public use.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>The FOTA channel supported by the image. Not enabled</p>
         */
        @NameInMap("FotaChannel")
        public String fotaChannel;

        /**
         * <p>The FOTA version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.3.0-xxx</p>
         */
        @NameInMap("FotaVersion")
        public String fotaVersion;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-04-25 15:13:57</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-04-25 15:13:57</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The image creation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>BUILDER_MANUAL</p>
         */
        @NameInMap("ImageCreateMode")
        public String imageCreateMode;

        /**
         * <p>The URL of the image icon.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/imgextra/i1/O1CN01no88qo****-4096-4096.png">https://img.alicdn.com/imgextra/i1/O1CN01no88qo****-4096-4096.png</a></p>
         */
        @NameInMap("ImageIconUrl")
        public String imageIconUrl;

        /**
         * <p>The image ID. System image IDs have specific meanings, while custom image IDs are automatically generated.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-xxxx</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The image name.</p>
         * 
         * <strong>example:</strong>
         * <p>DemoImage</p>
         */
        @NameInMap("ImageName")
        public String imageName;

        /**
         * <p>The layered valid region information.</p>
         */
        @NameInMap("ImageRegionDistributeList")
        public java.util.List<ListImageResponseBodyDataImageRegionDistributeList> imageRegionDistributeList;

        /**
         * <p>The region.</p>
         */
        @NameInMap("ImageRegionList")
        public java.util.List<String> imageRegionList;

        /**
         * <p>The image type.</p>
         * 
         * <strong>example:</strong>
         * <p>User</p>
         */
        @NameInMap("ImageType")
        public String imageType;

        /**
         * <p>The image language. If the package type is VHD or Container, this property is inherited from the image whose package type is ECS in the same image combination.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        @NameInMap("Language")
        public String language;

        /**
         * <p>The latest sub-version of the image. An image consists of multiple sub-versions.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxx</p>
         */
        @NameInMap("LatestVersionId")
        public String latestVersionId;

        /**
         * <p>Specifies whether the current version is the active version.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("OnlineVersion")
        public Boolean onlineVersion;

        /**
         * <p>The online version ID of the current image. The main image information is read from this sub-version. An image consists of multiple sub-versions.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxxx</p>
         */
        @NameInMap("OnlineVersionId")
        public String onlineVersionId;

        /**
         * <p>The image type.</p>
         * 
         * <strong>example:</strong>
         * <p>Windows</p>
         */
        @NameInMap("OsType")
        public String osType;

        /**
         * <p>The image package type.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("PackageType")
        public String packageType;

        /**
         * <p>The parent image ID. This ID only indicates the inheritance relationship. System images do not have parent images.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-xxx</p>
         */
        @NameInMap("ParentImageId")
        public String parentImageId;

        /**
         * <p>The parent image version.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxx</p>
         */
        @NameInMap("ParentImageVersion")
        public String parentImageVersion;

        /**
         * <p>The operating system platform of the image.</p>
         * <blockquote>
         * <p>If the package type is VHD or Container, this property is inherited from the image whose package type is ECS in the same image combination.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>33</p>
         */
        @NameInMap("Platform")
        public Integer platform;

        /**
         * <p>The system platform name.</p>
         * 
         * <strong>example:</strong>
         * <p>Windows Server 2022</p>
         */
        @NameInMap("PlatformName")
        public String platformName;

        /**
         * <p>The product type.</p>
         * 
         * <strong>example:</strong>
         * <p>CloudApp</p>
         */
        @NameInMap("ProductType")
        public String productType;

        /**
         * <p>The protocol type.</p>
         * 
         * <strong>example:</strong>
         * <p>ASP</p>
         */
        @NameInMap("ProtocolType")
        public String protocolType;

        /**
         * <p>The image rating out of 100.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Rating")
        public Integer rating;

        /**
         * <p>The supported resource type of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;eds.cpu.category&quot;]</p>
         */
        @NameInMap("ResourceInstanceCategory")
        public String resourceInstanceCategory;

        /**
         * <p>The scenario description.</p>
         * 
         * <strong>example:</strong>
         * <p>AIGC</p>
         */
        @NameInMap("Scene")
        public String scene;

        /**
         * <p>The session type.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_SESSION</p>
         */
        @NameInMap("SessionType")
        public String sessionType;

        /**
         * <p>The list of cloud disk snapshots associated with the image, including the version, purpose, binding type, disk medium, and capacity of each snapshot. This field may be omitted or return an empty list if the image has no associated snapshots or if the snapshots have no available region distribution information.</p>
         */
        @NameInMap("SnapshotList")
        public java.util.List<ListImageResponseBodyDataSnapshotList> snapshotList;

        /**
         * <p>The image status.</p>
         * 
         * <strong>example:</strong>
         * <p>INIT</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The supported language list.</p>
         */
        @NameInMap("SupportedLanguageList")
        public java.util.List<String> supportedLanguageList;

        /**
         * <p>The size of the system cloud disk. Unit: GiB.</p>
         * <blockquote>
         * <p>The system cloud disk size cannot be smaller than the image file.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("SystemDiskSize")
        public Integer systemDiskSize;

        /**
         * <p>The tag list.</p>
         */
        @NameInMap("TagList")
        public java.util.List<ListImageResponseBodyDataTagList> tagList;

        /**
         * <p>The image version.</p>
         * 
         * <strong>example:</strong>
         * <p>iv-xxx</p>
         */
        @NameInMap("VersionId")
        public String versionId;

        /**
         * <p>The version name.</p>
         * 
         * <strong>example:</strong>
         * <p>v0.1.0</p>
         */
        @NameInMap("VersionName")
        public String versionName;

        /**
         * <p>Indicates whether cloud disk encryption is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("VolumeEncryptionEnabled")
        public Boolean volumeEncryptionEnabled;

        /**
         * <p>The ID of the Key Management Service (KMS) key used when cloud disk encryption is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>a7b3c0c8-xxxx</p>
         */
        @NameInMap("VolumeEncryptionKey")
        public String volumeEncryptionKey;

        public static ListImageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListImageResponseBodyData self = new ListImageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListImageResponseBodyData setAliUid(Long aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public Long getAliUid() {
            return this.aliUid;
        }

        public ListImageResponseBodyData setAppList(java.util.List<ListImageResponseBodyDataAppList> appList) {
            this.appList = appList;
            return this;
        }
        public java.util.List<ListImageResponseBodyDataAppList> getAppList() {
            return this.appList;
        }

        public ListImageResponseBodyData setBaseImageId(String baseImageId) {
            this.baseImageId = baseImageId;
            return this;
        }
        public String getBaseImageId() {
            return this.baseImageId;
        }

        public ListImageResponseBodyData setBaseImageVersion(String baseImageVersion) {
            this.baseImageVersion = baseImageVersion;
            return this;
        }
        public String getBaseImageVersion() {
            return this.baseImageVersion;
        }

        public ListImageResponseBodyData setBizType(Integer bizType) {
            this.bizType = bizType;
            return this;
        }
        public Integer getBizType() {
            return this.bizType;
        }

        public ListImageResponseBodyData setCompatibleMode(Boolean compatibleMode) {
            this.compatibleMode = compatibleMode;
            return this;
        }
        public Boolean getCompatibleMode() {
            return this.compatibleMode;
        }

        public ListImageResponseBodyData setDataDiskSize(Integer dataDiskSize) {
            this.dataDiskSize = dataDiskSize;
            return this;
        }
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

        public ListImageResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListImageResponseBodyData setDistro(String distro) {
            this.distro = distro;
            return this;
        }
        public String getDistro() {
            return this.distro;
        }

        public ListImageResponseBodyData setDriverList(java.util.List<String> driverList) {
            this.driverList = driverList;
            return this;
        }
        public java.util.List<String> getDriverList() {
            return this.driverList;
        }

        public ListImageResponseBodyData setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public ListImageResponseBodyData setFeatureList(java.util.List<String> featureList) {
            this.featureList = featureList;
            return this;
        }
        public java.util.List<String> getFeatureList() {
            return this.featureList;
        }

        public ListImageResponseBodyData setFotaChannel(String fotaChannel) {
            this.fotaChannel = fotaChannel;
            return this;
        }
        public String getFotaChannel() {
            return this.fotaChannel;
        }

        public ListImageResponseBodyData setFotaVersion(String fotaVersion) {
            this.fotaVersion = fotaVersion;
            return this;
        }
        public String getFotaVersion() {
            return this.fotaVersion;
        }

        public ListImageResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListImageResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListImageResponseBodyData setImageCreateMode(String imageCreateMode) {
            this.imageCreateMode = imageCreateMode;
            return this;
        }
        public String getImageCreateMode() {
            return this.imageCreateMode;
        }

        public ListImageResponseBodyData setImageIconUrl(String imageIconUrl) {
            this.imageIconUrl = imageIconUrl;
            return this;
        }
        public String getImageIconUrl() {
            return this.imageIconUrl;
        }

        public ListImageResponseBodyData setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public ListImageResponseBodyData setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public ListImageResponseBodyData setImageRegionDistributeList(java.util.List<ListImageResponseBodyDataImageRegionDistributeList> imageRegionDistributeList) {
            this.imageRegionDistributeList = imageRegionDistributeList;
            return this;
        }
        public java.util.List<ListImageResponseBodyDataImageRegionDistributeList> getImageRegionDistributeList() {
            return this.imageRegionDistributeList;
        }

        public ListImageResponseBodyData setImageRegionList(java.util.List<String> imageRegionList) {
            this.imageRegionList = imageRegionList;
            return this;
        }
        public java.util.List<String> getImageRegionList() {
            return this.imageRegionList;
        }

        public ListImageResponseBodyData setImageType(String imageType) {
            this.imageType = imageType;
            return this;
        }
        public String getImageType() {
            return this.imageType;
        }

        public ListImageResponseBodyData setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public ListImageResponseBodyData setLatestVersionId(String latestVersionId) {
            this.latestVersionId = latestVersionId;
            return this;
        }
        public String getLatestVersionId() {
            return this.latestVersionId;
        }

        public ListImageResponseBodyData setOnlineVersion(Boolean onlineVersion) {
            this.onlineVersion = onlineVersion;
            return this;
        }
        public Boolean getOnlineVersion() {
            return this.onlineVersion;
        }

        public ListImageResponseBodyData setOnlineVersionId(String onlineVersionId) {
            this.onlineVersionId = onlineVersionId;
            return this;
        }
        public String getOnlineVersionId() {
            return this.onlineVersionId;
        }

        public ListImageResponseBodyData setOsType(String osType) {
            this.osType = osType;
            return this;
        }
        public String getOsType() {
            return this.osType;
        }

        public ListImageResponseBodyData setPackageType(String packageType) {
            this.packageType = packageType;
            return this;
        }
        public String getPackageType() {
            return this.packageType;
        }

        public ListImageResponseBodyData setParentImageId(String parentImageId) {
            this.parentImageId = parentImageId;
            return this;
        }
        public String getParentImageId() {
            return this.parentImageId;
        }

        public ListImageResponseBodyData setParentImageVersion(String parentImageVersion) {
            this.parentImageVersion = parentImageVersion;
            return this;
        }
        public String getParentImageVersion() {
            return this.parentImageVersion;
        }

        public ListImageResponseBodyData setPlatform(Integer platform) {
            this.platform = platform;
            return this;
        }
        public Integer getPlatform() {
            return this.platform;
        }

        public ListImageResponseBodyData setPlatformName(String platformName) {
            this.platformName = platformName;
            return this;
        }
        public String getPlatformName() {
            return this.platformName;
        }

        public ListImageResponseBodyData setProductType(String productType) {
            this.productType = productType;
            return this;
        }
        public String getProductType() {
            return this.productType;
        }

        public ListImageResponseBodyData setProtocolType(String protocolType) {
            this.protocolType = protocolType;
            return this;
        }
        public String getProtocolType() {
            return this.protocolType;
        }

        public ListImageResponseBodyData setRating(Integer rating) {
            this.rating = rating;
            return this;
        }
        public Integer getRating() {
            return this.rating;
        }

        public ListImageResponseBodyData setResourceInstanceCategory(String resourceInstanceCategory) {
            this.resourceInstanceCategory = resourceInstanceCategory;
            return this;
        }
        public String getResourceInstanceCategory() {
            return this.resourceInstanceCategory;
        }

        public ListImageResponseBodyData setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public ListImageResponseBodyData setSessionType(String sessionType) {
            this.sessionType = sessionType;
            return this;
        }
        public String getSessionType() {
            return this.sessionType;
        }

        public ListImageResponseBodyData setSnapshotList(java.util.List<ListImageResponseBodyDataSnapshotList> snapshotList) {
            this.snapshotList = snapshotList;
            return this;
        }
        public java.util.List<ListImageResponseBodyDataSnapshotList> getSnapshotList() {
            return this.snapshotList;
        }

        public ListImageResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListImageResponseBodyData setSupportedLanguageList(java.util.List<String> supportedLanguageList) {
            this.supportedLanguageList = supportedLanguageList;
            return this;
        }
        public java.util.List<String> getSupportedLanguageList() {
            return this.supportedLanguageList;
        }

        public ListImageResponseBodyData setSystemDiskSize(Integer systemDiskSize) {
            this.systemDiskSize = systemDiskSize;
            return this;
        }
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

        public ListImageResponseBodyData setTagList(java.util.List<ListImageResponseBodyDataTagList> tagList) {
            this.tagList = tagList;
            return this;
        }
        public java.util.List<ListImageResponseBodyDataTagList> getTagList() {
            return this.tagList;
        }

        public ListImageResponseBodyData setVersionId(String versionId) {
            this.versionId = versionId;
            return this;
        }
        public String getVersionId() {
            return this.versionId;
        }

        public ListImageResponseBodyData setVersionName(String versionName) {
            this.versionName = versionName;
            return this;
        }
        public String getVersionName() {
            return this.versionName;
        }

        public ListImageResponseBodyData setVolumeEncryptionEnabled(Boolean volumeEncryptionEnabled) {
            this.volumeEncryptionEnabled = volumeEncryptionEnabled;
            return this;
        }
        public Boolean getVolumeEncryptionEnabled() {
            return this.volumeEncryptionEnabled;
        }

        public ListImageResponseBodyData setVolumeEncryptionKey(String volumeEncryptionKey) {
            this.volumeEncryptionKey = volumeEncryptionKey;
            return this;
        }
        public String getVolumeEncryptionKey() {
            return this.volumeEncryptionKey;
        }

    }

}
