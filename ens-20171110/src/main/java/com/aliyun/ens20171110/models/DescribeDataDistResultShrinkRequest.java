// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeDataDistResultShrinkRequest extends TeaModel {
    /**
     * <p>The application ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e76f8985-7965-41fc-925b-9648bb6bf650</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <p>The names of the data files. This parameter is used as a filter condition for the query. You can specify multiple names separated by commas (,). By default, all data files are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>cloudgame-shanghai/deploy_app/20220215/1644895216305ACG_M21B-ota-1.1.2-D-0215.0628_V1_0002-pre-weiduan.zip</p>
     */
    @NameInMap("DataNames")
    public String dataNames;

    /**
     * <p>The version numbers of the data files. This parameter is used as a filter condition for the query. You can specify multiple version numbers separated by commas (,). By default, all versions are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>4885</p>
     */
    @NameInMap("DataVersions")
    public String dataVersions;

    /**
     * <p>The IDs of the ENS edge zones.</p>
     */
    @NameInMap("EnsRegionIds")
    public String ensRegionIdsShrink;

    /**
     * <p>The list of edge instance IDs. This parameter is used as a filter condition for the query. You can specify multiple instance IDs separated by commas (,). By default, all instance IDs are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>i-7ecpqvkicnchxccozrp,i-6ecpqvkicnchxccozrp</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The end time of the query. Specify the time in the yyyy-MM-dd format. By default, no time limit is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-02-01</p>
     */
    @NameInMap("MaxDate")
    public String maxDate;

    /**
     * <p>The start time of the query. Specify the time in the yyyy-MM-dd format. By default, no time limit is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-01-02</p>
     */
    @NameInMap("MinDate")
    public String minDate;

    /**
     * <p>The page number. Pages start from 1. You do not need to specify this parameter when you export all information.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return per page in a paging query. You do not need to specify this parameter when you export all entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static DescribeDataDistResultShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataDistResultShrinkRequest self = new DescribeDataDistResultShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDataDistResultShrinkRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public DescribeDataDistResultShrinkRequest setDataNames(String dataNames) {
        this.dataNames = dataNames;
        return this;
    }
    public String getDataNames() {
        return this.dataNames;
    }

    public DescribeDataDistResultShrinkRequest setDataVersions(String dataVersions) {
        this.dataVersions = dataVersions;
        return this;
    }
    public String getDataVersions() {
        return this.dataVersions;
    }

    public DescribeDataDistResultShrinkRequest setEnsRegionIdsShrink(String ensRegionIdsShrink) {
        this.ensRegionIdsShrink = ensRegionIdsShrink;
        return this;
    }
    public String getEnsRegionIdsShrink() {
        return this.ensRegionIdsShrink;
    }

    public DescribeDataDistResultShrinkRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public DescribeDataDistResultShrinkRequest setMaxDate(String maxDate) {
        this.maxDate = maxDate;
        return this;
    }
    public String getMaxDate() {
        return this.maxDate;
    }

    public DescribeDataDistResultShrinkRequest setMinDate(String minDate) {
        this.minDate = minDate;
        return this;
    }
    public String getMinDate() {
        return this.minDate;
    }

    public DescribeDataDistResultShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDataDistResultShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
