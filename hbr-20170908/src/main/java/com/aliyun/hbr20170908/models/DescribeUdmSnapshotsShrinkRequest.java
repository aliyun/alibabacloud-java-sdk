// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribeUdmSnapshotsShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the cloud disk.</p>
     * 
     * <strong>example:</strong>
     * <p>d-bp1560750pclffpzxy70</p>
     */
    @NameInMap("DiskId")
    public String diskId;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1643092168</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The ECS instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp18x2k7sw925ir7ofh8</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The ID of the backup job.</p>
     * 
     * <strong>example:</strong>
     * <p>job-*********************</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The list of snapshot IDs. This parameter takes effect as a list of strings. Pass it in JSON array format, such as [&quot;s-xxx1&quot;,&quot;s-xxx2&quot;]. Passing it in object format returns a BadRequest error. Use JobId or InstanceId to filter and query snapshots.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;s-0xi5wj5<em><strong><strong>v3j3bh2gj5&quot;,&quot;s-0xi5wj5</strong></strong></em>v3j3bh2gj6&quot;]</p>
     */
    @NameInMap("SnapshotIds")
    @Deprecated
    public String snapshotIdsShrink;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>UDM_ECS</strong>: Instance backup.</li>
     * <li><strong>UDM_ECS_DISK</strong>: Cloud disk subtask for instance backup.</li>
     * <li><strong>UDM_DISK</strong>: Cloud disk backup.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>UDM_ECS</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1642057551</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("UdmRegionId")
    public String udmRegionId;

    public static DescribeUdmSnapshotsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUdmSnapshotsShrinkRequest self = new DescribeUdmSnapshotsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUdmSnapshotsShrinkRequest setDiskId(String diskId) {
        this.diskId = diskId;
        return this;
    }
    public String getDiskId() {
        return this.diskId;
    }

    public DescribeUdmSnapshotsShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeUdmSnapshotsShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeUdmSnapshotsShrinkRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    @Deprecated
    public DescribeUdmSnapshotsShrinkRequest setSnapshotIdsShrink(String snapshotIdsShrink) {
        this.snapshotIdsShrink = snapshotIdsShrink;
        return this;
    }
    public String getSnapshotIdsShrink() {
        return this.snapshotIdsShrink;
    }

    public DescribeUdmSnapshotsShrinkRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public DescribeUdmSnapshotsShrinkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeUdmSnapshotsShrinkRequest setUdmRegionId(String udmRegionId) {
        this.udmRegionId = udmRegionId;
        return this;
    }
    public String getUdmRegionId() {
        return this.udmRegionId;
    }

}
