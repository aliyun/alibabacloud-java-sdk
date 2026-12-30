// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class DescribeImagesResponseBody extends TeaModel {
    @NameInMap("Images")
    public DescribeImagesResponseBodyImages images;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>66189103-EDB2-43E2-BB60-BFF2B62F4EB8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of images.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeImagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeImagesResponseBody self = new DescribeImagesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeImagesResponseBody setImages(DescribeImagesResponseBodyImages images) {
        this.images = images;
        return this;
    }
    public DescribeImagesResponseBodyImages getImages() {
        return this.images;
    }

    public DescribeImagesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeImagesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeImagesResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeImagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeImagesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem extends TeaModel {
        @NameInMap("Name")
        public String name;

        @NameInMap("RiskCode")
        public String riskCode;

        @NameInMap("RiskLevel")
        public String riskLevel;

        @NameInMap("Value")
        public String value;

        public static DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem self = new DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem setRiskCode(String riskCode) {
            this.riskCode = riskCode;
            return this;
        }
        public String getRiskCode() {
            return this.riskCode;
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageDetectionOptionsItems extends TeaModel {
        @NameInMap("Item")
        public java.util.List<DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem> item;

        public static DescribeImagesResponseBodyImagesImageDetectionOptionsItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageDetectionOptionsItems self = new DescribeImagesResponseBodyImagesImageDetectionOptionsItems();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptionsItems setItem(java.util.List<DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem> item) {
            this.item = item;
            return this;
        }
        public java.util.List<DescribeImagesResponseBodyImagesImageDetectionOptionsItemsItem> getItem() {
            return this.item;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageDetectionOptions extends TeaModel {
        @NameInMap("Items")
        public DescribeImagesResponseBodyImagesImageDetectionOptionsItems items;

        @NameInMap("Status")
        public String status;

        public static DescribeImagesResponseBodyImagesImageDetectionOptions build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageDetectionOptions self = new DescribeImagesResponseBodyImagesImageDetectionOptions();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptions setItems(DescribeImagesResponseBodyImagesImageDetectionOptionsItems items) {
            this.items = items;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageDetectionOptionsItems getItems() {
            return this.items;
        }

        public DescribeImagesResponseBodyImagesImageDetectionOptions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping extends TeaModel {
        @NameInMap("Device")
        public String device;

        @NameInMap("Encrypted")
        public Boolean encrypted;

        @NameInMap("Format")
        public String format;

        @NameInMap("ImportOSSBucket")
        public String importOSSBucket;

        @NameInMap("ImportOSSObject")
        public String importOSSObject;

        @NameInMap("Progress")
        public String progress;

        @NameInMap("RemainTime")
        public Integer remainTime;

        @NameInMap("Size")
        public String size;

        @NameInMap("SnapshotId")
        public String snapshotId;

        @NameInMap("Type")
        public String type;

        public static DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping self = new DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setImportOSSBucket(String importOSSBucket) {
            this.importOSSBucket = importOSSBucket;
            return this;
        }
        public String getImportOSSBucket() {
            return this.importOSSBucket;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setImportOSSObject(String importOSSObject) {
            this.importOSSObject = importOSSObject;
            return this;
        }
        public String getImportOSSObject() {
            return this.importOSSObject;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setRemainTime(Integer remainTime) {
            this.remainTime = remainTime;
            return this;
        }
        public Integer getRemainTime() {
            return this.remainTime;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setSize(String size) {
            this.size = size;
            return this;
        }
        public String getSize() {
            return this.size;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setSnapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }
        public String getSnapshotId() {
            return this.snapshotId;
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageDiskDeviceMappings extends TeaModel {
        @NameInMap("DiskDeviceMapping")
        public java.util.List<DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping> diskDeviceMapping;

        public static DescribeImagesResponseBodyImagesImageDiskDeviceMappings build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageDiskDeviceMappings self = new DescribeImagesResponseBodyImagesImageDiskDeviceMappings();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageDiskDeviceMappings setDiskDeviceMapping(java.util.List<DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping> diskDeviceMapping) {
            this.diskDeviceMapping = diskDeviceMapping;
            return this;
        }
        public java.util.List<DescribeImagesResponseBodyImagesImageDiskDeviceMappingsDiskDeviceMapping> getDiskDeviceMapping() {
            return this.diskDeviceMapping;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageFeatures extends TeaModel {
        @NameInMap("CpuOnlineDowngrade")
        public String cpuOnlineDowngrade;

        @NameInMap("CpuOnlineUpgrade")
        public String cpuOnlineUpgrade;

        @NameInMap("ImdsSupport")
        public String imdsSupport;

        @NameInMap("MemoryOnlineDowngrade")
        public String memoryOnlineDowngrade;

        @NameInMap("MemoryOnlineUpgrade")
        public String memoryOnlineUpgrade;

        @NameInMap("NvmeSupport")
        public String nvmeSupport;

        public static DescribeImagesResponseBodyImagesImageFeatures build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageFeatures self = new DescribeImagesResponseBodyImagesImageFeatures();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageFeatures setCpuOnlineDowngrade(String cpuOnlineDowngrade) {
            this.cpuOnlineDowngrade = cpuOnlineDowngrade;
            return this;
        }
        public String getCpuOnlineDowngrade() {
            return this.cpuOnlineDowngrade;
        }

        public DescribeImagesResponseBodyImagesImageFeatures setCpuOnlineUpgrade(String cpuOnlineUpgrade) {
            this.cpuOnlineUpgrade = cpuOnlineUpgrade;
            return this;
        }
        public String getCpuOnlineUpgrade() {
            return this.cpuOnlineUpgrade;
        }

        public DescribeImagesResponseBodyImagesImageFeatures setImdsSupport(String imdsSupport) {
            this.imdsSupport = imdsSupport;
            return this;
        }
        public String getImdsSupport() {
            return this.imdsSupport;
        }

        public DescribeImagesResponseBodyImagesImageFeatures setMemoryOnlineDowngrade(String memoryOnlineDowngrade) {
            this.memoryOnlineDowngrade = memoryOnlineDowngrade;
            return this;
        }
        public String getMemoryOnlineDowngrade() {
            return this.memoryOnlineDowngrade;
        }

        public DescribeImagesResponseBodyImagesImageFeatures setMemoryOnlineUpgrade(String memoryOnlineUpgrade) {
            this.memoryOnlineUpgrade = memoryOnlineUpgrade;
            return this;
        }
        public String getMemoryOnlineUpgrade() {
            return this.memoryOnlineUpgrade;
        }

        public DescribeImagesResponseBodyImagesImageFeatures setNvmeSupport(String nvmeSupport) {
            this.nvmeSupport = nvmeSupport;
            return this;
        }
        public String getNvmeSupport() {
            return this.nvmeSupport;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageSecureBootOptions extends TeaModel {
        @NameInMap("SecureBootSupport")
        public String secureBootSupport;

        public static DescribeImagesResponseBodyImagesImageSecureBootOptions build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageSecureBootOptions self = new DescribeImagesResponseBodyImagesImageSecureBootOptions();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageSecureBootOptions setSecureBootSupport(String secureBootSupport) {
            this.secureBootSupport = secureBootSupport;
            return this;
        }
        public String getSecureBootSupport() {
            return this.secureBootSupport;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageTagsTag extends TeaModel {
        @NameInMap("TagKey")
        public String tagKey;

        @NameInMap("TagValue")
        public String tagValue;

        public static DescribeImagesResponseBodyImagesImageTagsTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageTagsTag self = new DescribeImagesResponseBodyImagesImageTagsTag();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageTagsTag setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public DescribeImagesResponseBodyImagesImageTagsTag setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

    public static class DescribeImagesResponseBodyImagesImageTags extends TeaModel {
        @NameInMap("Tag")
        public java.util.List<DescribeImagesResponseBodyImagesImageTagsTag> tag;

        public static DescribeImagesResponseBodyImagesImageTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImageTags self = new DescribeImagesResponseBodyImagesImageTags();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImageTags setTag(java.util.List<DescribeImagesResponseBodyImagesImageTagsTag> tag) {
            this.tag = tag;
            return this;
        }
        public java.util.List<DescribeImagesResponseBodyImagesImageTagsTag> getTag() {
            return this.tag;
        }

    }

    public static class DescribeImagesResponseBodyImagesImage extends TeaModel {
        @NameInMap("Architecture")
        public String architecture;

        @NameInMap("BootMode")
        public String bootMode;

        @NameInMap("CreationTime")
        public String creationTime;

        @NameInMap("Description")
        public String description;

        @NameInMap("DetectionOptions")
        public DescribeImagesResponseBodyImagesImageDetectionOptions detectionOptions;

        @NameInMap("DiskDeviceMappings")
        public DescribeImagesResponseBodyImagesImageDiskDeviceMappings diskDeviceMappings;

        @NameInMap("Features")
        public DescribeImagesResponseBodyImagesImageFeatures features;

        @NameInMap("ImageFamily")
        public String imageFamily;

        @NameInMap("ImageId")
        public String imageId;

        @NameInMap("ImageName")
        public String imageName;

        @NameInMap("ImageOwnerAlias")
        public String imageOwnerAlias;

        @NameInMap("ImageOwnerId")
        public Long imageOwnerId;

        @NameInMap("ImageVersion")
        public String imageVersion;

        @NameInMap("IsCopied")
        public Boolean isCopied;

        @NameInMap("IsPublic")
        public Boolean isPublic;

        @NameInMap("IsSelfShared")
        public String isSelfShared;

        @NameInMap("IsSubscribed")
        public Boolean isSubscribed;

        @NameInMap("IsSupportCloudinit")
        public Boolean isSupportCloudinit;

        @NameInMap("IsSupportIoOptimized")
        public Boolean isSupportIoOptimized;

        @NameInMap("LicenseType")
        public String licenseType;

        @NameInMap("LoginAsNonRootSupported")
        public Boolean loginAsNonRootSupported;

        @NameInMap("OSName")
        public String OSName;

        @NameInMap("OSNameEn")
        public String OSNameEn;

        @NameInMap("OSType")
        public String OSType;

        @NameInMap("Platform")
        public String platform;

        @NameInMap("ProductCode")
        public String productCode;

        @NameInMap("Progress")
        public String progress;

        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        @NameInMap("SecureBootOptions")
        public DescribeImagesResponseBodyImagesImageSecureBootOptions secureBootOptions;

        @NameInMap("Size")
        public Integer size;

        @NameInMap("Status")
        public String status;

        @NameInMap("SupplierName")
        public String supplierName;

        @NameInMap("Tags")
        public DescribeImagesResponseBodyImagesImageTags tags;

        @NameInMap("Usable")
        public Boolean usable;

        @NameInMap("Usage")
        public String usage;

        public static DescribeImagesResponseBodyImagesImage build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImagesImage self = new DescribeImagesResponseBodyImagesImage();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImagesImage setArchitecture(String architecture) {
            this.architecture = architecture;
            return this;
        }
        public String getArchitecture() {
            return this.architecture;
        }

        public DescribeImagesResponseBodyImagesImage setBootMode(String bootMode) {
            this.bootMode = bootMode;
            return this;
        }
        public String getBootMode() {
            return this.bootMode;
        }

        public DescribeImagesResponseBodyImagesImage setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeImagesResponseBodyImagesImage setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeImagesResponseBodyImagesImage setDetectionOptions(DescribeImagesResponseBodyImagesImageDetectionOptions detectionOptions) {
            this.detectionOptions = detectionOptions;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageDetectionOptions getDetectionOptions() {
            return this.detectionOptions;
        }

        public DescribeImagesResponseBodyImagesImage setDiskDeviceMappings(DescribeImagesResponseBodyImagesImageDiskDeviceMappings diskDeviceMappings) {
            this.diskDeviceMappings = diskDeviceMappings;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageDiskDeviceMappings getDiskDeviceMappings() {
            return this.diskDeviceMappings;
        }

        public DescribeImagesResponseBodyImagesImage setFeatures(DescribeImagesResponseBodyImagesImageFeatures features) {
            this.features = features;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageFeatures getFeatures() {
            return this.features;
        }

        public DescribeImagesResponseBodyImagesImage setImageFamily(String imageFamily) {
            this.imageFamily = imageFamily;
            return this;
        }
        public String getImageFamily() {
            return this.imageFamily;
        }

        public DescribeImagesResponseBodyImagesImage setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public DescribeImagesResponseBodyImagesImage setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeImagesResponseBodyImagesImage setImageOwnerAlias(String imageOwnerAlias) {
            this.imageOwnerAlias = imageOwnerAlias;
            return this;
        }
        public String getImageOwnerAlias() {
            return this.imageOwnerAlias;
        }

        public DescribeImagesResponseBodyImagesImage setImageOwnerId(Long imageOwnerId) {
            this.imageOwnerId = imageOwnerId;
            return this;
        }
        public Long getImageOwnerId() {
            return this.imageOwnerId;
        }

        public DescribeImagesResponseBodyImagesImage setImageVersion(String imageVersion) {
            this.imageVersion = imageVersion;
            return this;
        }
        public String getImageVersion() {
            return this.imageVersion;
        }

        public DescribeImagesResponseBodyImagesImage setIsCopied(Boolean isCopied) {
            this.isCopied = isCopied;
            return this;
        }
        public Boolean getIsCopied() {
            return this.isCopied;
        }

        public DescribeImagesResponseBodyImagesImage setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
            return this;
        }
        public Boolean getIsPublic() {
            return this.isPublic;
        }

        public DescribeImagesResponseBodyImagesImage setIsSelfShared(String isSelfShared) {
            this.isSelfShared = isSelfShared;
            return this;
        }
        public String getIsSelfShared() {
            return this.isSelfShared;
        }

        public DescribeImagesResponseBodyImagesImage setIsSubscribed(Boolean isSubscribed) {
            this.isSubscribed = isSubscribed;
            return this;
        }
        public Boolean getIsSubscribed() {
            return this.isSubscribed;
        }

        public DescribeImagesResponseBodyImagesImage setIsSupportCloudinit(Boolean isSupportCloudinit) {
            this.isSupportCloudinit = isSupportCloudinit;
            return this;
        }
        public Boolean getIsSupportCloudinit() {
            return this.isSupportCloudinit;
        }

        public DescribeImagesResponseBodyImagesImage setIsSupportIoOptimized(Boolean isSupportIoOptimized) {
            this.isSupportIoOptimized = isSupportIoOptimized;
            return this;
        }
        public Boolean getIsSupportIoOptimized() {
            return this.isSupportIoOptimized;
        }

        public DescribeImagesResponseBodyImagesImage setLicenseType(String licenseType) {
            this.licenseType = licenseType;
            return this;
        }
        public String getLicenseType() {
            return this.licenseType;
        }

        public DescribeImagesResponseBodyImagesImage setLoginAsNonRootSupported(Boolean loginAsNonRootSupported) {
            this.loginAsNonRootSupported = loginAsNonRootSupported;
            return this;
        }
        public Boolean getLoginAsNonRootSupported() {
            return this.loginAsNonRootSupported;
        }

        public DescribeImagesResponseBodyImagesImage setOSName(String OSName) {
            this.OSName = OSName;
            return this;
        }
        public String getOSName() {
            return this.OSName;
        }

        public DescribeImagesResponseBodyImagesImage setOSNameEn(String OSNameEn) {
            this.OSNameEn = OSNameEn;
            return this;
        }
        public String getOSNameEn() {
            return this.OSNameEn;
        }

        public DescribeImagesResponseBodyImagesImage setOSType(String OSType) {
            this.OSType = OSType;
            return this;
        }
        public String getOSType() {
            return this.OSType;
        }

        public DescribeImagesResponseBodyImagesImage setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

        public DescribeImagesResponseBodyImagesImage setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public DescribeImagesResponseBodyImagesImage setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeImagesResponseBodyImagesImage setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeImagesResponseBodyImagesImage setSecureBootOptions(DescribeImagesResponseBodyImagesImageSecureBootOptions secureBootOptions) {
            this.secureBootOptions = secureBootOptions;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageSecureBootOptions getSecureBootOptions() {
            return this.secureBootOptions;
        }

        public DescribeImagesResponseBodyImagesImage setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

        public DescribeImagesResponseBodyImagesImage setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeImagesResponseBodyImagesImage setSupplierName(String supplierName) {
            this.supplierName = supplierName;
            return this;
        }
        public String getSupplierName() {
            return this.supplierName;
        }

        public DescribeImagesResponseBodyImagesImage setTags(DescribeImagesResponseBodyImagesImageTags tags) {
            this.tags = tags;
            return this;
        }
        public DescribeImagesResponseBodyImagesImageTags getTags() {
            return this.tags;
        }

        public DescribeImagesResponseBodyImagesImage setUsable(Boolean usable) {
            this.usable = usable;
            return this;
        }
        public Boolean getUsable() {
            return this.usable;
        }

        public DescribeImagesResponseBodyImagesImage setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

    }

    public static class DescribeImagesResponseBodyImages extends TeaModel {
        @NameInMap("Image")
        public java.util.List<DescribeImagesResponseBodyImagesImage> image;

        public static DescribeImagesResponseBodyImages build(java.util.Map<String, ?> map) throws Exception {
            DescribeImagesResponseBodyImages self = new DescribeImagesResponseBodyImages();
            return TeaModel.build(map, self);
        }

        public DescribeImagesResponseBodyImages setImage(java.util.List<DescribeImagesResponseBodyImagesImage> image) {
            this.image = image;
            return this;
        }
        public java.util.List<DescribeImagesResponseBodyImagesImage> getImage() {
            return this.image;
        }

    }

}
