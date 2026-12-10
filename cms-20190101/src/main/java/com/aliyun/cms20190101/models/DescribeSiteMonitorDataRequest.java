// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeSiteMonitorDataRequest extends TeaModel {
    /**
     * <p>The end time. Supported formats:</p>
     * <ul>
     * <li><p>UNIX timestamp: the number of milliseconds that have elapsed since January 1, 1970.</p>
     * </li>
     * <li><p>Format: YYYY-MM-DDThh:mm:ssZ.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1551581437000</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The number of data points to return.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("Length")
    public Integer length;

    /**
     * <p>The name of the metric. Valid values:</p>
     * <ul>
     * <li>Availability: availability</li>
     * <li>ResponseTime: response time</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Availability</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>49f7b317-7645-4cc9-94fd-ea42e5220930ea42e5220930ea42e522****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The statistical period. Unit: seconds. The value must be 60 or an integer multiple of 60.</p>
     * <blockquote>
     * <p>By default, data is returned based on the minimum period of the probing frequency.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("Period")
    public String period;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time. Supported formats:</p>
     * <ul>
     * <li><p>UNIX timestamp: the number of milliseconds that have elapsed since January 1, 1970.</p>
     * </li>
     * <li><p>Format: YYYY-MM-DDThh:mm:ssZ.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1551579637000</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The task ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>49f7b317-7645-4cc9-94fd-ea42e522****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The type of monitoring data. Valid values:</p>
     * <ul>
     * <li>metric: time series metric monitoring</li>
     * <li>event: event monitoring</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>metric</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeSiteMonitorDataRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSiteMonitorDataRequest self = new DescribeSiteMonitorDataRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSiteMonitorDataRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeSiteMonitorDataRequest setLength(Integer length) {
        this.length = length;
        return this;
    }
    public Integer getLength() {
        return this.length;
    }

    public DescribeSiteMonitorDataRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public DescribeSiteMonitorDataRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeSiteMonitorDataRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public DescribeSiteMonitorDataRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSiteMonitorDataRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public DescribeSiteMonitorDataRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeSiteMonitorDataRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
