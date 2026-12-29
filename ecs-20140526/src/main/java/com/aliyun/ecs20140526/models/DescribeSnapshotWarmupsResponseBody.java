// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class DescribeSnapshotWarmupsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The query token. Set the value to the <code>NextToken</code> value returned from the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The snapshot prefetch information.</p>
     */
    @NameInMap("SnapshotWarmups")
    public java.util.List<DescribeSnapshotWarmupsResponseBodySnapshotWarmups> snapshotWarmups;

    public static DescribeSnapshotWarmupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSnapshotWarmupsResponseBody self = new DescribeSnapshotWarmupsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSnapshotWarmupsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSnapshotWarmupsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSnapshotWarmupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSnapshotWarmupsResponseBody setSnapshotWarmups(java.util.List<DescribeSnapshotWarmupsResponseBodySnapshotWarmups> snapshotWarmups) {
        this.snapshotWarmups = snapshotWarmups;
        return this;
    }
    public java.util.List<DescribeSnapshotWarmupsResponseBodySnapshotWarmups> getSnapshotWarmups() {
        return this.snapshotWarmups;
    }

    public static class DescribeSnapshotWarmupsResponseBodySnapshotWarmups extends TeaModel {
        /**
         * <p>The number of performance-preserved disks that can be concurrently created from the prefetched snapshot in a single operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("AvailablePerformancePreservedCount")
        public Integer availablePerformancePreservedCount;

        /**
         * <p>The time when the prefetch disabling was completed. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-20T10:01:00Z</p>
         */
        @NameInMap("DisabledTime")
        public String disabledTime;

        /**
         * <p>The time when the prefetch disabling started. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-20T10:00:00Z</p>
         */
        @NameInMap("DisablingTime")
        public String disablingTime;

        /**
         * <p>The time when the prefetch was completed. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-20T08:01:00Z</p>
         */
        @NameInMap("EnabledTime")
        public String enabledTime;

        /**
         * <p>The time when the prefetch was enabled. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-20T08:00:00Z</p>
         */
        @NameInMap("EnablingTime")
        public String enablingTime;

        /**
         * <p>The maximum number of performance-preserved disks that can be concurrently created from the prefetched snapshot in a single operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("MaxConcurrencyCreateDiskCount")
        public Integer maxConcurrencyCreateDiskCount;

        /**
         * <p>The retention period of the snapshot prefetch.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RetentionHours")
        public Integer retentionHours;

        /**
         * <p>The ID of the snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>s-bp15ed6xe1yxeycg7****</p>
         */
        @NameInMap("SnapshotId")
        public String snapshotId;

        /**
         * <p>The prefetch status.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeSnapshotWarmupsResponseBodySnapshotWarmups build(java.util.Map<String, ?> map) throws Exception {
            DescribeSnapshotWarmupsResponseBodySnapshotWarmups self = new DescribeSnapshotWarmupsResponseBodySnapshotWarmups();
            return TeaModel.build(map, self);
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setAvailablePerformancePreservedCount(Integer availablePerformancePreservedCount) {
            this.availablePerformancePreservedCount = availablePerformancePreservedCount;
            return this;
        }
        public Integer getAvailablePerformancePreservedCount() {
            return this.availablePerformancePreservedCount;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setDisabledTime(String disabledTime) {
            this.disabledTime = disabledTime;
            return this;
        }
        public String getDisabledTime() {
            return this.disabledTime;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setDisablingTime(String disablingTime) {
            this.disablingTime = disablingTime;
            return this;
        }
        public String getDisablingTime() {
            return this.disablingTime;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setEnabledTime(String enabledTime) {
            this.enabledTime = enabledTime;
            return this;
        }
        public String getEnabledTime() {
            return this.enabledTime;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setEnablingTime(String enablingTime) {
            this.enablingTime = enablingTime;
            return this;
        }
        public String getEnablingTime() {
            return this.enablingTime;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setMaxConcurrencyCreateDiskCount(Integer maxConcurrencyCreateDiskCount) {
            this.maxConcurrencyCreateDiskCount = maxConcurrencyCreateDiskCount;
            return this;
        }
        public Integer getMaxConcurrencyCreateDiskCount() {
            return this.maxConcurrencyCreateDiskCount;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setRetentionHours(Integer retentionHours) {
            this.retentionHours = retentionHours;
            return this;
        }
        public Integer getRetentionHours() {
            return this.retentionHours;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setSnapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }
        public String getSnapshotId() {
            return this.snapshotId;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeSnapshotWarmupsResponseBodySnapshotWarmups setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
