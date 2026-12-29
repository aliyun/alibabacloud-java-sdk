// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class EnableSnapshotWarmupRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must make sure that it is unique among different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/how-to-ensure-idempotence">How to ensure idempotence</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>5EC38E7D-389F-1925-ABE2-D7925A8F****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The maximum number of disks with lossless performance that can be concurrently created from a prefetched snapshot at a time.</p>
     * <p>Disks created within the specified limit have lossless data loading performance. Disks created beyond this limit do not benefit from the performance improvements provided by prefetching.</p>
     * <p>Valid values: 100 to 10000. The value must be a multiple of 100.</p>
     * <p>Default value: 100.</p>
     * <blockquote>
     * <p>This quota is automatically restored after it is consumed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxConcurrencyCreateDiskCount")
    public Integer maxConcurrencyCreateDiskCount;

    /**
     * <p>The region ID. You can call the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/api-ecs-2014-05-26-describeregions">DescribeRegions</a> operation to query the most recent region list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The validity period of snapshot prefetching. Unit: hours. The value cannot exceed the retention period of the snapshot.</p>
     * <p>Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("RetentionHours")
    public Integer retentionHours;

    /**
     * <p>The snapshot ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-bp67acfmxazb4p****</p>
     */
    @NameInMap("SnapshotId")
    public String snapshotId;

    /**
     * <p>The zone ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-h</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static EnableSnapshotWarmupRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableSnapshotWarmupRequest self = new EnableSnapshotWarmupRequest();
        return TeaModel.build(map, self);
    }

    public EnableSnapshotWarmupRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public EnableSnapshotWarmupRequest setMaxConcurrencyCreateDiskCount(Integer maxConcurrencyCreateDiskCount) {
        this.maxConcurrencyCreateDiskCount = maxConcurrencyCreateDiskCount;
        return this;
    }
    public Integer getMaxConcurrencyCreateDiskCount() {
        return this.maxConcurrencyCreateDiskCount;
    }

    public EnableSnapshotWarmupRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public EnableSnapshotWarmupRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public EnableSnapshotWarmupRequest setRetentionHours(Integer retentionHours) {
        this.retentionHours = retentionHours;
        return this;
    }
    public Integer getRetentionHours() {
        return this.retentionHours;
    }

    public EnableSnapshotWarmupRequest setSnapshotId(String snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public String getSnapshotId() {
        return this.snapshotId;
    }

    public EnableSnapshotWarmupRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
