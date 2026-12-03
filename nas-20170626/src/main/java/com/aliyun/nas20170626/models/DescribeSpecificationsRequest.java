// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DescribeSpecificationsRequest extends TeaModel {
    /**
     * <p>The file system type.</p>
     * <p>Valid values:</p>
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
     * <p>The protocol type. If you do not specify this parameter, all optional protocol types under the current FileSystemType and ZoneId are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>NFS</p>
     */
    @NameInMap("ProtocolType")
    public String protocolType;

    /**
     * <p>The region ID. You can call the DescribeRegions operation to query the region list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The storage type. If you do not specify this parameter, all optional storage types under the current FileSystemType and ZoneId are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>bm_advance_400</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The zone ID. You can call the DescribeZones operation to query the zone list. If you do not specify this parameter, the resource information of all zones in the current RegionId and FileSystemType is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-a</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribeSpecificationsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSpecificationsRequest self = new DescribeSpecificationsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSpecificationsRequest setFileSystemType(String fileSystemType) {
        this.fileSystemType = fileSystemType;
        return this;
    }
    public String getFileSystemType() {
        return this.fileSystemType;
    }

    public DescribeSpecificationsRequest setProtocolType(String protocolType) {
        this.protocolType = protocolType;
        return this;
    }
    public String getProtocolType() {
        return this.protocolType;
    }

    public DescribeSpecificationsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSpecificationsRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public DescribeSpecificationsRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
