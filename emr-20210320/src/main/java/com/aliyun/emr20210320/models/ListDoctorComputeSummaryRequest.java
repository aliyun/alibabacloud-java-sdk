// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListDoctorComputeSummaryRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b933c5aac8fe****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The type of resource to filter. Valid values:</p>
     * <ul>
     * <li>engine: Filters results by engine type.</li>
     * <li>queue: Filters results by queue.</li>
     * <li>cluster: Displays results for the entire cluster.</li>
     * </ul>
     * <p>If you do not specify this parameter, the information about the entire cluster is displayed by default. Only a single resource type is supported. If you specify multiple resource types, only the first one takes effect.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;queue&quot;]</p>
     */
    @NameInMap("ComponentTypes")
    public java.util.List<String> componentTypes;

    /**
     * <p>The date and time in ISO 8601 format. Example: 2023-01-01 represents January 1, 2023.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01</p>
     */
    @NameInMap("DateTime")
    public String dateTime;

    /**
     * <p>The maximum number of records to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that indicates the position from which to start reading.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort field. Valid values:</p>
     * <ol>
     * <li>vcoreSeconds: The total CPU usage of the resource.</li>
     * <li>memSeconds: The total memory usage of the resource.</li>
     * <li>vcoreUtilization: The average CPU utilization of the resource. This is equivalent to %CPU in Linux Top.</li>
     * <li>memUtilization: The average memory utilization of the resource.</li>
     * <li>vcoreSecondsDayGrowthRatio: The day-over-day growth ratio of the total CPU usage of the resource.</li>
     * <li>memSecondsDayGrowthRatio: The day-over-day growth ratio of the total memory usage of the resource.</li>
     * <li>readSize: The total amount of data read from the file system by the resource.</li>
     * <li>writeSize: The total amount of data written to the file system by the resource.</li>
     * <li>healthyJobCount: The total number of healthy jobs.</li>
     * <li>subHealthyJobCount: The total number of sub-healthy jobs.</li>
     * <li>unhealthyJobCount: The total number of unhealthy jobs.</li>
     * <li>needAttentionJobCount: The total number of jobs that require attention.</li>
     * <li>score: The resource job score.</li>
     * <li>scoreDayGrowthRatio: The day-over-day growth ratio of the resource job score.</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>score</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><p>ASC: ascending order</p>
     * </li>
     * <li><p>DESC: descending order</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("OrderType")
    public String orderType;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ListDoctorComputeSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDoctorComputeSummaryRequest self = new ListDoctorComputeSummaryRequest();
        return TeaModel.build(map, self);
    }

    public ListDoctorComputeSummaryRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListDoctorComputeSummaryRequest setComponentTypes(java.util.List<String> componentTypes) {
        this.componentTypes = componentTypes;
        return this;
    }
    public java.util.List<String> getComponentTypes() {
        return this.componentTypes;
    }

    public ListDoctorComputeSummaryRequest setDateTime(String dateTime) {
        this.dateTime = dateTime;
        return this;
    }
    public String getDateTime() {
        return this.dateTime;
    }

    public ListDoctorComputeSummaryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDoctorComputeSummaryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDoctorComputeSummaryRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListDoctorComputeSummaryRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public ListDoctorComputeSummaryRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
