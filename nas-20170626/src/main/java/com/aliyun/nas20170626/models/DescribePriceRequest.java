// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DescribePriceRequest extends TeaModel {
    /**
     * <p>The capacity of the file system. Unit: GiB. The value must be a positive integer and meet the capacity constraints (minimum, maximum, and step size) of the corresponding StorageType.</p>
     * <p>The minimum capacity is 500 GiB for General-purpose NAS, 100 GiB for Extreme NAS, and 10240 GiB for General-purpose CPFS. For CPFS for Lingjun, the capacity tiers vary based on StorageType. You can call DescribeSpecifications to query the capacity tiers.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("Capacity")
    public Long capacity;

    /**
     * <p>Specifies whether to perform a trial calculation (lightweight price inquiry). Valid values:</p>
     * <ul>
     * <li>true: Trial calculation mode. Only the display price is returned as an estimated bill. Price.Order.OrderLines.ModuleInstance and Price.Rules are empty arrays. This mode is applicable to pure display scenarios such as calculators.</li>
     * <li>false (default): Order price inquiry mode. The pricing result is completely consistent with the order placement process, and the billing module details and discount rules are returned.</li>
     * </ul>
     * <p>Neither mode verifies inventory.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>Specifies whether to enable lifecycle management rules. Default value: false. This parameter is supported only for Capacity NAS.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableLifecycleRules")
    public Boolean enableLifecycleRules;

    /**
     * <p>Specifies whether to enable the recycle bin feature. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableRecycleBin")
    public Boolean enableRecycleBin;

    /**
     * <p>The encryption type of the file system. Valid values:</p>
     * <ul>
     * <li>0 (default): Not encrypted.</li>
     * <li>1: NAS-managed key. Supported when FileSystemType is set to standard or extreme.</li>
     * <li>2: Custom Key (KMS). Supported when FileSystemType is set to standard or extreme.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("EncryptType")
    public Integer encryptType;

    /**
     * <p>The file system type. Valid values:</p>
     * <ul>
     * <li>standard: General-purpose NAS.</li>
     * <li>extreme: Extreme NAS.</li>
     * <li>cpfs: General-purpose CPFS.</li>
     * <li>bmcpfs: CPFS for Lingjun.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("FileSystemType")
    public String fileSystemType;

    /**
     * <p>The cluster ID (high-performance network zone). This parameter is required when FileSystemType is set to bmcpfs. You can call DescribeSpecifications to query the available values.</p>
     * 
     * <strong>example:</strong>
     * <p>B1</p>
     */
    @NameInMap("HpnZone")
    public String hpnZone;

    /**
     * <p>The file transfer protocol type.</p>
     * <ul>
     * <li>If FileSystemType is set to standard, valid values are NFS and SMB.</li>
     * <li>If FileSystemType is set to extreme, the valid value is NFS.</li>
     * <li>If FileSystemType is set to cpfs or bmcpfs, the valid value is cpfs.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFS</p>
     */
    @NameInMap("ProtocolType")
    public String protocolType;

    /**
     * <p>The read cache capacity.</p>
     * 
     * <strong>example:</strong>
     * <p>10240</p>
     */
    @NameInMap("ReadCacheCapacity")
    public Long readCacheCapacity;

    /**
     * <p>The region ID.</p>
     * <p>You can call DescribeRegions to query the most recent region list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The storage type. The valid values vary based on the file system type:</p>
     * <ul>
     * <li>If FileSystemType is set to standard, valid values are Performance, Capacity, Premium, and AgenticFS.</li>
     * <li>If FileSystemType is set to extreme, valid values are Standard and Advanced.</li>
     * <li>If FileSystemType is set to cpfs, valid values are Standard, Advanced, Economic, and different baseline specifications.</li>
     * <li>If FileSystemType is set to bmcpfs, valid values are storage specifications for CPFS for Lingjun.</li>
     * </ul>
     * <p>You can call DescribeSpecifications to query the available storage types for the current configurations.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Capacity</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The zone ID.</p>
     * <p>You can call DescribeZones to query the zone list. If this parameter is not specified, the price is queried based on the RegionId dimension.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-a</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribePriceRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePriceRequest self = new DescribePriceRequest();
        return TeaModel.build(map, self);
    }

    public DescribePriceRequest setCapacity(Long capacity) {
        this.capacity = capacity;
        return this;
    }
    public Long getCapacity() {
        return this.capacity;
    }

    public DescribePriceRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public DescribePriceRequest setEnableLifecycleRules(Boolean enableLifecycleRules) {
        this.enableLifecycleRules = enableLifecycleRules;
        return this;
    }
    public Boolean getEnableLifecycleRules() {
        return this.enableLifecycleRules;
    }

    public DescribePriceRequest setEnableRecycleBin(Boolean enableRecycleBin) {
        this.enableRecycleBin = enableRecycleBin;
        return this;
    }
    public Boolean getEnableRecycleBin() {
        return this.enableRecycleBin;
    }

    public DescribePriceRequest setEncryptType(Integer encryptType) {
        this.encryptType = encryptType;
        return this;
    }
    public Integer getEncryptType() {
        return this.encryptType;
    }

    public DescribePriceRequest setFileSystemType(String fileSystemType) {
        this.fileSystemType = fileSystemType;
        return this;
    }
    public String getFileSystemType() {
        return this.fileSystemType;
    }

    public DescribePriceRequest setHpnZone(String hpnZone) {
        this.hpnZone = hpnZone;
        return this;
    }
    public String getHpnZone() {
        return this.hpnZone;
    }

    public DescribePriceRequest setProtocolType(String protocolType) {
        this.protocolType = protocolType;
        return this;
    }
    public String getProtocolType() {
        return this.protocolType;
    }

    public DescribePriceRequest setReadCacheCapacity(Long readCacheCapacity) {
        this.readCacheCapacity = readCacheCapacity;
        return this;
    }
    public Long getReadCacheCapacity() {
        return this.readCacheCapacity;
    }

    public DescribePriceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribePriceRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public DescribePriceRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
