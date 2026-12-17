// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class ListApplicationsRequest extends TeaModel {
    /**
     * <p>The business service version numbers of the applications. You can specify multiple version numbers separated by commas (,). Enter All to return data for all versions. By default, only data associated with stable versions is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>v1,v2</p>
     */
    @NameInMap("AppVersions")
    public String appVersions;

    /**
     * <p>The names of the application clusters. You can specify multiple names separated by commas (,). Enter All to query applications in all clusters under your account. By default, all clusters are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>poc,pre</p>
     */
    @NameInMap("ClusterNames")
    public String clusterNames;

    /**
     * <p>The regional statistical level of application edge resources. Valid values:</p>
     * <ul>
     * <li>National: nationwide</li>
     * <li>Big: major region</li>
     * <li>Middle: province</li>
     * <li>Small: city</li>
     * <li>RegionId: edge node</li>
     * </ul>
     * <p>Default value: National.</p>
     * 
     * <strong>example:</strong>
     * <p>National</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The end time of the query. Format: yyyy-MM-dd. By default, no time limit is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-02-20</p>
     */
    @NameInMap("MaxDate")
    public String maxDate;

    /**
     * <p>The start time of the query. Format: yyyy-MM-dd. By default, no time limit is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-02-15</p>
     */
    @NameInMap("MinDate")
    public String minDate;

    /**
     * <p>Specifies whether to return information in dimensions such as statistical resource instances and container pods. The value is a JSON string. By default, all information is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;appInfo&quot;:true,&quot;detailStat&quot;: true, &quot;appVersionStat&quot;: true, &quot;districtStat&quot;:true ,&quot;instanceStat&quot;: true, &quot;podCountStat&quot;: true}</p>
     */
    @NameInMap("OutAppInfoParams")
    public String outAppInfoParams;

    /**
     * <p>The page number. The minimum value is 1. This parameter is not required when you export all information.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in the paging Settings for a paged query. This parameter is not required when you export all entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListApplicationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListApplicationsRequest self = new ListApplicationsRequest();
        return TeaModel.build(map, self);
    }

    public ListApplicationsRequest setAppVersions(String appVersions) {
        this.appVersions = appVersions;
        return this;
    }
    public String getAppVersions() {
        return this.appVersions;
    }

    public ListApplicationsRequest setClusterNames(String clusterNames) {
        this.clusterNames = clusterNames;
        return this;
    }
    public String getClusterNames() {
        return this.clusterNames;
    }

    public ListApplicationsRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public ListApplicationsRequest setMaxDate(String maxDate) {
        this.maxDate = maxDate;
        return this;
    }
    public String getMaxDate() {
        return this.maxDate;
    }

    public ListApplicationsRequest setMinDate(String minDate) {
        this.minDate = minDate;
        return this;
    }
    public String getMinDate() {
        return this.minDate;
    }

    public ListApplicationsRequest setOutAppInfoParams(String outAppInfoParams) {
        this.outAppInfoParams = outAppInfoParams;
        return this;
    }
    public String getOutAppInfoParams() {
        return this.outAppInfoParams;
    }

    public ListApplicationsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListApplicationsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
