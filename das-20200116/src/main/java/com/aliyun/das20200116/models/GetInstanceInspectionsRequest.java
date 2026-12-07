// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetInstanceInspectionsRequest extends TeaModel {
    /**
     * <p>The end time of the task. The value is a UNIX timestamp in milliseconds.</p>
     * <blockquote>
     * <p>The end time must be later than the start time.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1655427625000</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The database engine. Valid values:</p>
     * <ul>
     * <li><strong>MySQL</strong></li>
     * <li><strong>Redis</strong></li>
     * <li><strong>PolarDB MySQL</strong></li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("Engine")
    public String engine;

    /**
     * <p>The database service to which the instance belongs. Valid values:</p>
     * <ul>
     * <li><strong>RDS</strong>: cloud instances.</li>
     * <li><strong>ECS</strong>: self-managed instances on ECS instances.</li>
     * <li><strong>IDC</strong>: self-managed instances in data centers.</li>
     * </ul>
     * <blockquote>
     * <p>IDC refers to a user data center.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("InstanceArea")
    public String instanceArea;

    /**
     * <p>The page number. The value must be an integer greater than 0 and less than or equal to the maximum value of the Integer data type. Default value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public String pageNo;

    /**
     * <p>The maximum number of entries per page. Default value: 10.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2eil6npi****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The filter conditions. You can filter data based on the following conditions:</p>
     * <ul>
     * <li>To filter by a single instance ID, use the following format: {&quot;InstanceId&quot;:&quot;Instance ID&quot;}.</li>
     * <li>To filter by multiple instance IDs, use the following format: {&quot;InstanceIds&quot;:[&quot;Instance ID 1&quot;,&quot;Instance ID 2&quot;]}. Separate multiple instance IDs with commas (,).</li>
     * <li>To filter by the region where the instance is located, use the following format: {&quot;region&quot;:&quot;Region ID&quot;}.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;InstanceId&quot;:&quot;rm-bp10usoc1erj7****&quot;}</p>
     */
    @NameInMap("SearchMap")
    public String searchMap;

    /**
     * <p>The start time of the task. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1655416825000</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static GetInstanceInspectionsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInstanceInspectionsRequest self = new GetInstanceInspectionsRequest();
        return TeaModel.build(map, self);
    }

    public GetInstanceInspectionsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetInstanceInspectionsRequest setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    public String getEngine() {
        return this.engine;
    }

    public GetInstanceInspectionsRequest setInstanceArea(String instanceArea) {
        this.instanceArea = instanceArea;
        return this;
    }
    public String getInstanceArea() {
        return this.instanceArea;
    }

    public GetInstanceInspectionsRequest setPageNo(String pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public String getPageNo() {
        return this.pageNo;
    }

    public GetInstanceInspectionsRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

    public GetInstanceInspectionsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public GetInstanceInspectionsRequest setSearchMap(String searchMap) {
        this.searchMap = searchMap;
        return this;
    }
    public String getSearchMap() {
        return this.searchMap;
    }

    public GetInstanceInspectionsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
