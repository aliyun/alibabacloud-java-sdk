// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class DescribeTopKeysRequest extends TeaModel {
    /**
     * <p>The end time of the query. It is a UNIX timestamp in milliseconds. It must be at least 1 second later than StartTime, and the interval between it and StartTime cannot exceed 7 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796554800000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The list of optional filter conditions. The key must be the same as the returned field name, and the value is the filter value. Keys irrelevant to the current type are ignored.</p>
     */
    @NameInMap("Filters")
    public java.util.List<DescribeTopKeysRequestFilters> filters;

    /**
     * <p>The ID of the Lindorm instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ld-bp********</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The number of entries to return on each page. Default value: 10. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the query. It is a UNIX timestamp in milliseconds. The earliest time can be traced back to 30 days before the current time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796551200000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The detail type. Valid values:</p>
     * <ul>
     * <li>hotkey: hotkey details</li>
     * <li>bigcall: big call details</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hotkey</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeTopKeysRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeTopKeysRequest self = new DescribeTopKeysRequest();
        return TeaModel.build(map, self);
    }

    public DescribeTopKeysRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeTopKeysRequest setFilters(java.util.List<DescribeTopKeysRequestFilters> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<DescribeTopKeysRequestFilters> getFilters() {
        return this.filters;
    }

    public DescribeTopKeysRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeTopKeysRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public DescribeTopKeysRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeTopKeysRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeTopKeysRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class DescribeTopKeysRequestFilters extends TeaModel {
        /**
         * <p>The filter key, which must be the same as the returned field name.</p>
         * <ul>
         * <li>For hotkey, exact match filtering is supported for tableName, rowKey, and operation, and integer range filtering is supported for qpsMin, qpsMax, throughputMin, throughputMax, rtMin, and rtMax.</li>
         * <li>For bigcall, exact match filtering is supported for tableName and method, and integer range filtering is supported for blocksReadMin and blocksReadMax.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>rowKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The filter value. Exact match filtering performs exact string matching. Range filtering requires integers, and the lower limit cannot be greater than the upper limit.</p>
         * 
         * <strong>example:</strong>
         * <p>user:1001</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeTopKeysRequestFilters build(java.util.Map<String, ?> map) throws Exception {
            DescribeTopKeysRequestFilters self = new DescribeTopKeysRequestFilters();
            return TeaModel.build(map, self);
        }

        public DescribeTopKeysRequestFilters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeTopKeysRequestFilters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
