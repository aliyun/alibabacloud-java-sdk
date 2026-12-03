// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryStorageMetricRequest extends TeaModel {
    /**
     * <p>The project name.</p>
     */
    @NameInMap("projectList")
    public java.util.List<String> projectList;

    /**
     * <p>The storage type. Valid values:</p>
     * <ul>
     * <li>totalStorage</li>
     * <li>longTermStorage</li>
     * <li>lowFreqStorage</li>
     * <li>standardStorage</li>
     * <li>recycleBinStorage</li>
     * </ul>
     */
    @NameInMap("typeList")
    public java.util.List<String> typeList;

    /**
     * <p>The end time of the query range. The value is a UNIX timestamp in seconds. The value must be later than the start time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1735536322</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The start time of the query range. The value is a UNIX timestamp in seconds. The value must be greater than 0 and earlier than the end time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1735534322</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    public static QueryStorageMetricRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryStorageMetricRequest self = new QueryStorageMetricRequest();
        return TeaModel.build(map, self);
    }

    public QueryStorageMetricRequest setProjectList(java.util.List<String> projectList) {
        this.projectList = projectList;
        return this;
    }
    public java.util.List<String> getProjectList() {
        return this.projectList;
    }

    public QueryStorageMetricRequest setTypeList(java.util.List<String> typeList) {
        this.typeList = typeList;
        return this;
    }
    public java.util.List<String> getTypeList() {
        return this.typeList;
    }

    public QueryStorageMetricRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public QueryStorageMetricRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
