// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListDoctorHiveTablesRequest extends TeaModel {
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
     * <p>The pagination token that specifies the starting position for the next query.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort criterion. Valid values:</p>
     * <ul>
     * <li>partitionNum: the number of partitions.</li>
     * <li>totalFileCount: the total number of files.</li>
     * <li>largeFileCount: the number of large files. A large file is larger than 1 GB in size.</li>
     * <li>mediumFileCount: the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
     * <li>smallFileCount: the number of small files. A small file is 10 MB to 128 MB in size.</li>
     * <li>tinyFileCount: the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
     * <li>emptyFileCount: the number of empty files. An empty file is 0 MB in size.</li>
     * <li>largeFileRatio: the proportion of large files. A large file is larger than 1 GB in size.</li>
     * <li>mediumFileRatio: the proportion of medium files. A medium file is 128 MB to 1 GB in size.</li>
     * <li>smallFileRatio: the proportion of small files. A small file is 10 MB to 128 MB in size.</li>
     * <li>tinyFileRatio: the proportion of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
     * <li>emptyFileRatio: the proportion of empty files. An empty file is 0 MB in size.</li>
     * <li>hotDataSize: the size of hot data. Hot data refers to data accessed within the last 7 days.</li>
     * <li>warmDataSize: the size of warm data. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
     * <li>coldDataSize: the size of cold data. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
     * <li>freezeDataSize: the size of frozen data. Frozen data refers to data not accessed within the last 90 days.</li>
     * <li>totalDataSize: the total data size.</li>
     * <li>hotDataRatio: the proportion of hot data. Hot data refers to data accessed within the last 7 days.</li>
     * <li>warmDataRatio: the proportion of warm data. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
     * <li>coldDataRatio: the proportion of cold data. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
     * <li>freezeDataRatio: the proportion of frozen data. Frozen data refers to data not accessed within the last 90 days.</li>
     * <li>totalFileDayGrowthCount: the daily increment of the total number of files.</li>
     * <li>largeFileDayGrowthCount: the daily increment of the number of large files. A large file is larger than 1 GB in size.</li>
     * <li>mediumFileDayGrowthCount: the daily increment of the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
     * <li>smallFileDayGrowthCount: the daily increment of the number of small files. A small file is 10 MB to 128 MB in size.</li>
     * <li>tinyFileDayGrowthCount: the daily increment of the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
     * <li>emptyFileDayGrowthCount: the daily increment of the number of empty files. An empty file is 0 MB in size.</li>
     * <li>hotDataDayGrowthSize: the daily increment of the hot data size. Hot data refers to data accessed within the last 7 days.</li>
     * <li>warmDataDayGrowthSize: the daily increment of the warm data size. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
     * <li>coldDataDayGrowthSize: the daily increment of the cold data size. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
     * <li>freezeDataDayGrowthSize: the daily increment of the frozen data size. Frozen data refers to data not accessed within the last 90 days.</li>
     * <li>totalDataDayGrowthSize: the daily increment of the total data size.</li>
     * <li>totalFileCountDayGrowthRatio: the day-over-day growth rate of the total number of files.</li>
     * <li>largeFileCountDayGrowthRatio: the day-over-day growth rate of the number of large files. A large file is larger than 1 GB in size.</li>
     * <li>mediumFileCountDayGrowthRatio: the day-over-day growth rate of the number of medium files. A medium file is 128 MB to 1 GB in size.</li>
     * <li>smallFileCountDayGrowthRatio: the day-over-day growth rate of the number of small files. A small file is 10 MB to 128 MB in size.</li>
     * <li>tinyFileCountDayGrowthRatio: the day-over-day growth rate of the number of tiny files. A tiny file is larger than 0 MB and smaller than 10 MB in size.</li>
     * <li>emptyFileCountDayGrowthRatio: the day-over-day growth rate of the number of empty files. An empty file is 0 MB in size.</li>
     * <li>hotDataSizeDayGrowthRatio: the day-over-day growth rate of the hot data size. Hot data refers to data accessed within the last 7 days.</li>
     * <li>warmDataSizeDayGrowthRatio: the day-over-day growth rate of the warm data size. Warm data refers to data not accessed within the last 7 days but accessed within the last 30 days.</li>
     * <li>coldDataSizeDayGrowthRatio: the day-over-day growth rate of the cold data size. Cold data refers to data not accessed within the last 30 days but accessed within the last 90 days.</li>
     * <li>freezeDataSizeDayGrowthRatio: the day-over-day growth rate of the frozen data size. Frozen data refers to data not accessed within the last 90 days.</li>
     * <li>totalDataSizeDayGrowthRatio: the day-over-day growth rate of the total data size.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>totalFileCount</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><p>ASC: ascending order.</p>
     * </li>
     * <li><p>DESC: descending order.</p>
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

    /**
     * <p>The list of table names used to filter the results.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;dw.dwd_creta_service_order_long_renew_long_da&quot;]</p>
     */
    @NameInMap("TableNames")
    public java.util.List<String> tableNames;

    public static ListDoctorHiveTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDoctorHiveTablesRequest self = new ListDoctorHiveTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListDoctorHiveTablesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListDoctorHiveTablesRequest setDateTime(String dateTime) {
        this.dateTime = dateTime;
        return this;
    }
    public String getDateTime() {
        return this.dateTime;
    }

    public ListDoctorHiveTablesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDoctorHiveTablesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDoctorHiveTablesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListDoctorHiveTablesRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public ListDoctorHiveTablesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListDoctorHiveTablesRequest setTableNames(java.util.List<String> tableNames) {
        this.tableNames = tableNames;
        return this;
    }
    public java.util.List<String> getTableNames() {
        return this.tableNames;
    }

}
