// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListDoctorHiveDatabasesRequest extends TeaModel {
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
     * <p>The list of database names.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;db1&quot;]</p>
     */
    @NameInMap("DatabaseNames")
    public java.util.List<String> databaseNames;

    /**
     * <p>The date. Format: YYYY-MM-DD.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01</p>
     */
    @NameInMap("DateTime")
    public String dateTime;

    /**
     * <p>The maximum number of records to retrieve at a time.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that indicates the starting position for reading.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort criterion. Valid values:</p>
     * <ul>
     * <li>tableCount: The number of tables.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tableCount</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><p>ASC: Ascending order.</p>
     * </li>
     * <li><p>DESC: Descending order.</p>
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

    public static ListDoctorHiveDatabasesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDoctorHiveDatabasesRequest self = new ListDoctorHiveDatabasesRequest();
        return TeaModel.build(map, self);
    }

    public ListDoctorHiveDatabasesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListDoctorHiveDatabasesRequest setDatabaseNames(java.util.List<String> databaseNames) {
        this.databaseNames = databaseNames;
        return this;
    }
    public java.util.List<String> getDatabaseNames() {
        return this.databaseNames;
    }

    public ListDoctorHiveDatabasesRequest setDateTime(String dateTime) {
        this.dateTime = dateTime;
        return this;
    }
    public String getDateTime() {
        return this.dateTime;
    }

    public ListDoctorHiveDatabasesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDoctorHiveDatabasesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDoctorHiveDatabasesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListDoctorHiveDatabasesRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public ListDoctorHiveDatabasesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
