// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetDeadLockDetailListRequest extends TeaModel {
    /**
     * <p>The names of the databases. Separate multiple database names with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>testdb1,testdb2</p>
     */
    @NameInMap("DbNameList")
    public String dbNameList;

    /**
     * <p>The end time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1702360530292</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The database instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze2016723b32****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page number. Valid values: any integer greater than 0 and less than or equal to the maximum value of the Integer data type. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public String pageNo;

    /**
     * <p>The maximum number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    /**
     * <p>The start time of the query. The time is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1701755730292</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static GetDeadLockDetailListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDeadLockDetailListRequest self = new GetDeadLockDetailListRequest();
        return TeaModel.build(map, self);
    }

    public GetDeadLockDetailListRequest setDbNameList(String dbNameList) {
        this.dbNameList = dbNameList;
        return this;
    }
    public String getDbNameList() {
        return this.dbNameList;
    }

    public GetDeadLockDetailListRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetDeadLockDetailListRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetDeadLockDetailListRequest setPageNo(String pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public String getPageNo() {
        return this.pageNo;
    }

    public GetDeadLockDetailListRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

    public GetDeadLockDetailListRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
