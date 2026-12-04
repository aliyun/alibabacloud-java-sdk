// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryParentTunnelMetricRequest extends TeaModel {
    /**
     * <p>The list of grouping dimensions. Supported values are quota and project. The project dimension is only applicable to the slot usage of the default Tunnel.</p>
     */
    @NameInMap("groupList")
    public java.util.List<String> groupList;

    /**
     * <p>The sampling interval in seconds. Valid values: 60, 300, and 900. If this parameter is explicitly specified, the maximum query span is 3 days. If this parameter is omitted, the interval is automatically selected based on the duration.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("interval")
    public Long interval;

    /**
     * <p>The level-1 Tunnel quota selection. Set this parameter to default to query the default Tunnel. If this parameter is omitted, the summary of exclusive Tunnels is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("parentQuotaNickname")
    public String parentQuotaNickname;

    /**
     * <p>The end time of the query, represented as a UNIX timestamp in seconds. The value must be greater than startTime.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1767229200</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The start time of the query, represented as a UNIX timestamp in seconds. The maximum query span is 7 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1767225600</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The aggregation method within the sampling window. Valid values:</p>
     * <ul>
     * <li>max: the maximum value.</li>
     * <li>avg: the average value.
     * Default value: max.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>max</p>
     */
    @NameInMap("strategy")
    public String strategy;

    public static QueryParentTunnelMetricRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryParentTunnelMetricRequest self = new QueryParentTunnelMetricRequest();
        return TeaModel.build(map, self);
    }

    public QueryParentTunnelMetricRequest setGroupList(java.util.List<String> groupList) {
        this.groupList = groupList;
        return this;
    }
    public java.util.List<String> getGroupList() {
        return this.groupList;
    }

    public QueryParentTunnelMetricRequest setInterval(Long interval) {
        this.interval = interval;
        return this;
    }
    public Long getInterval() {
        return this.interval;
    }

    public QueryParentTunnelMetricRequest setParentQuotaNickname(String parentQuotaNickname) {
        this.parentQuotaNickname = parentQuotaNickname;
        return this;
    }
    public String getParentQuotaNickname() {
        return this.parentQuotaNickname;
    }

    public QueryParentTunnelMetricRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public QueryParentTunnelMetricRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public QueryParentTunnelMetricRequest setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }
    public String getStrategy() {
        return this.strategy;
    }

}
