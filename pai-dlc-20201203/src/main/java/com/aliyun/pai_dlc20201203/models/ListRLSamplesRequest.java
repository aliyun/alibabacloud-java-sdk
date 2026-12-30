// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class ListRLSamplesRequest extends TeaModel {
    /**
     * <p>The end time of the query window in UTC RFC 3339 format. Default value: now.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-07T00:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>Filters evaluation reward events by global step. The value must be a non-negative integer. 0 is a valid value. This parameter can be specified together with Task. If this parameter is specified and TrajectoryKind is set to train, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("GlobalStep")
    public Long globalStep;

    /**
     * <p>The page number. Pages start from 1. This parameter must be provided together with PageSize. If neither is provided, the default values PageNumber=1 and PageSize=10 are used.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Maximum value: 1000. This parameter must be provided together with PageNumber. If neither is provided, the default value 10 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the query window in UTC RFC 3339 format. Default value: EndTime-7d.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-04T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>Filters evaluation reward events by exact match of the full task path. The value can be up to 512 characters in length and cannot contain vertical lines or control characters. This parameter can be specified together with GlobalStep. If this parameter is specified and TrajectoryKind is set to train, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>math_opensource/train/cot/aime25</p>
     */
    @NameInMap("Task")
    public String task;

    /**
     * <p>The trajectory type. The value is case-sensitive. Set the value to train to select training sampling trajectories, or eval to select evaluation trajectories. If this parameter is omitted or left empty, both types of trajectories are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>train</p>
     */
    @NameInMap("TrajectoryKind")
    public String trajectoryKind;

    public static ListRLSamplesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListRLSamplesRequest self = new ListRLSamplesRequest();
        return TeaModel.build(map, self);
    }

    public ListRLSamplesRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListRLSamplesRequest setGlobalStep(Long globalStep) {
        this.globalStep = globalStep;
        return this;
    }
    public Long getGlobalStep() {
        return this.globalStep;
    }

    public ListRLSamplesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListRLSamplesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListRLSamplesRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListRLSamplesRequest setTask(String task) {
        this.task = task;
        return this;
    }
    public String getTask() {
        return this.task;
    }

    public ListRLSamplesRequest setTrajectoryKind(String trajectoryKind) {
        this.trajectoryKind = trajectoryKind;
        return this;
    }
    public String getTrajectoryKind() {
        return this.trajectoryKind;
    }

}
