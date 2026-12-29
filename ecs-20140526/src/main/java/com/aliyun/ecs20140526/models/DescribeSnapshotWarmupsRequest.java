// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class DescribeSnapshotWarmupsRequest extends TeaModel {
    /**
     * <p>The maximum number of entries per page in a paging query. Maximum value: 100. </p>
     * <p>Default value: </p>
     * <ul>
     * <li>If you do not specify a value in the Settings or the specified value is less than 10, the default value is 10. </li>
     * <li>If the specified value in the Settings is greater than 100, the default value is 100.</li>
     * </ul>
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
     * <p>The IDs of the snapshots. The array length ranges from 1 to 10.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;s-bp67acfmxazb4p****&quot;]</p>
     */
    @NameInMap("SnapshotId")
    public java.util.List<String> snapshotId;

    /**
     * <p>The prefetch status. Valid values:</p>
     * <ul>
     * <li>Enabling: The prefetch is being enabled.</li>
     * <li>Progressing: The prefetch is in progress.</li>
     * <li>Enabled: The prefetch is completed.</li>
     * <li>Disabling: The prefetch is being disabled.</li>
     * <li>Disabled: The prefetch is disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The IDs of the zones. The array length ranges from 1 to 10.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cn-hangzhou-h&quot;]</p>
     */
    @NameInMap("ZoneId")
    public java.util.List<String> zoneId;

    public static DescribeSnapshotWarmupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSnapshotWarmupsRequest self = new DescribeSnapshotWarmupsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSnapshotWarmupsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSnapshotWarmupsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSnapshotWarmupsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSnapshotWarmupsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeSnapshotWarmupsRequest setSnapshotId(java.util.List<String> snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public java.util.List<String> getSnapshotId() {
        return this.snapshotId;
    }

    public DescribeSnapshotWarmupsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeSnapshotWarmupsRequest setZoneId(java.util.List<String> zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public java.util.List<String> getZoneId() {
        return this.zoneId;
    }

}
