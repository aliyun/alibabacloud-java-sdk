// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class DescribeMetricDataShrinkRequest extends TeaModel {
    /**
     * <p>The aggregation method for the time dimension. Valid values:</p>
     * <ul>
     * <li>SUM_OVER_TIME</li>
     * <li>COUNT_OVER_TIME</li>
     * <li>AVG_OVER_TIME</li>
     * <li>MAX_OVER_TIME</li>
     * <li>MIN_OVER_TIME</li>
     * <li>SUM_OVER_TIME_LCRO: calculates the sum over a left-closed and right-open interval.</li>
     * <li>AVG_OVER_TIME_LCRO: calculates the average over a left-closed and right-open interval.</li>
     * <li>SUM_OVER_TIME_LORC: calculates the sum over a left-open and right-closed interval.</li>
     * <li>AVG_OVER_TIME_LORC: calculates the average over a left-open and right-closed interval.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AVG_OVER_TIME</p>
     */
    @NameInMap("AggreOps")
    public String aggreOps;

    /**
     * <p>The aggregation method across time series. Valid values:</p>
     * <ul>
     * <li>NON: Does not perform aggregation.</li>
     * <li>SUM: Calculates the sum.</li>
     * <li>AVG: Calculates the average.</li>
     * <li>COUNT: Calculates the count.</li>
     * <li>MAX: Calculates the maximum value.</li>
     * <li>MIN: Calculates the minimum value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NON</p>
     */
    @NameInMap("AggreOverLineOps")
    public String aggreOverLineOps;

    /**
     * <p>The dimension map in JSON format, which specifies the dimensions to query. Valid keys:</p>
     * <ul>
     * <li>DiskId: the cloud disk ID, such as d-xxx.</li>
     * <li>DeviceType: the cloud disk category. Valid values: system (system cloud disk) and data (data cloud disk).</li>
     * <li>DeviceCategory: the cloud disk type, such as cloud_essd.</li>
     * <li>EcsInstanceId: the ID of the ECS instance to which the cloud disk is attached, such as i-xxx.</li>
     * <li>Azone: the zone, such as cn-hangzhou-a.</li>
     * </ul>
     * <p>The returned results are the intersection of all dimension filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DiskId&quot;:[&quot;d-bp14xxxx&quot;,&quot;d-bp11xxxx&quot;], &quot;DeviceCategory&quot;: [&quot;cloud_essd&quot;]}</p>
     */
    @NameInMap("Dimensions")
    public String dimensions;

    /**
     * <p>The end time to retrieve metric data. The end time cannot be later than the current time. Specify the time in the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time must be in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-11-21T02:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The list of fields used for grouping and aggregation.</p>
     */
    @NameInMap("GroupByLabels")
    public String groupByLabelsShrink;

    /**
     * <p>The metric name. Valid values:</p>
     * <ul>
     * <li>disk_bps_percent</li>
     * <li>disk_burst_io_count</li>
     * <li>disk_iops_percent</li>
     * <li>disk_read_block_size</li>
     * <li>disk_read_bps</li>
     * <li>disk_read_iops</li>
     * <li>disk_write_block_size</li>
     * <li>disk_write_bps</li>
     * <li>disk_write_iops</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>disk_bps_percent</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The interval to retrieve metric data. Unit: seconds. Default value: 5. Valid values:</p>
     * <ul>
     * <li>5: 5-second precision. The maximum query time range is 12 hours.</li>
     * <li>10: 10-second precision. The maximum query time range is 24 hours.</li>
     * <li>60: 60-second precision. The maximum query time range is 7 days.</li>
     * <li>300: 300-second precision. The maximum query time range is 30 days.</li>
     * <li>600: 600-second precision. The maximum query time range is 30 days.</li>
     * <li>3600: 3600-second precision. The maximum query time range is 30 days.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("Period")
    public Integer period;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time to retrieve metric data. The earliest start time can be 30 days before the current time. If both the StartTime and EndTime parameters are left empty, the monitoring metrics of the most recent period are queried by default. Specify the time in the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time must be in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-11-21T01:50:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static DescribeMetricDataShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricDataShrinkRequest self = new DescribeMetricDataShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMetricDataShrinkRequest setAggreOps(String aggreOps) {
        this.aggreOps = aggreOps;
        return this;
    }
    public String getAggreOps() {
        return this.aggreOps;
    }

    public DescribeMetricDataShrinkRequest setAggreOverLineOps(String aggreOverLineOps) {
        this.aggreOverLineOps = aggreOverLineOps;
        return this;
    }
    public String getAggreOverLineOps() {
        return this.aggreOverLineOps;
    }

    public DescribeMetricDataShrinkRequest setDimensions(String dimensions) {
        this.dimensions = dimensions;
        return this;
    }
    public String getDimensions() {
        return this.dimensions;
    }

    public DescribeMetricDataShrinkRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeMetricDataShrinkRequest setGroupByLabelsShrink(String groupByLabelsShrink) {
        this.groupByLabelsShrink = groupByLabelsShrink;
        return this;
    }
    public String getGroupByLabelsShrink() {
        return this.groupByLabelsShrink;
    }

    public DescribeMetricDataShrinkRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public DescribeMetricDataShrinkRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public DescribeMetricDataShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeMetricDataShrinkRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
