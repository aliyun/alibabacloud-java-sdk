// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveriesResponseBody extends TeaModel {
    /**
     * <p>The paged query results of zone-disaster recovery projects returned by paging.</p>
     */
    @NameInMap("data")
    public ListDisasterRecoveriesResponseBodyData data;

    /**
     * <p>The error code. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListDisasterRecoveriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveriesResponseBody self = new ListDisasterRecoveriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveriesResponseBody setData(ListDisasterRecoveriesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDisasterRecoveriesResponseBodyData getData() {
        return this.data;
    }

    public ListDisasterRecoveriesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListDisasterRecoveriesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListDisasterRecoveriesResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListDisasterRecoveriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDisasterRecoveriesResponseBodyDataDisasterRecoveries extends TeaModel {
        /**
         * <p>The disaster recovery status of each zone. The key is the zone ID, and the value is the corresponding storage and compute disaster recovery status.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-h&quot;:{&quot;storageAzStatus&quot;:&quot;inuse&quot;,&quot;computeAzStatus&quot;:&quot;inuse&quot;}}</p>
         */
        @NameInMap("azStatusDetail")
        public java.util.Map<String, DataDisasterRecoveriesAzStatusDetailValue> azStatusDetail;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-04T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The amount of data stored in the project.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("dataSize")
        public Long dataSize;

        /**
         * <p>The creation time of the project disaster recovery registration, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        @NameInMap("drCreateTime")
        public Long drCreateTime;

        /**
         * <p>The storage disaster recovery status. Valid values:</p>
         * <ul>
         * <li>preparing: The feature is being enabled.</li>
         * <li>inuse: The feature is enabled.</li>
         * <li>shrinking: The feature is being disabled.</li>
         * <li>normal: Normal storage is restored.</li>
         * <li>failed: The conversion failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        @NameInMap("drStatus")
        public String drStatus;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         */
        @NameInMap("isComputeDr")
        public Boolean isComputeDr;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         */
        @NameInMap("isResourceDr")
        public Boolean isResourceDr;

        /**
         * <p>The time when the default compute quota of the project was last switched to another active zone, represented as a UNIX timestamp in milliseconds. This parameter is empty if there is no available time.</p>
         * 
         * <strong>example:</strong>
         * <p>1735776000000</p>
         */
        @NameInMap("lastSwitchTime")
        public Long lastSwitchTime;

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_sales_prod</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>quota-demo</p>
         */
        @NameInMap("quotaNickname")
        public String quotaNickname;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>This field is not returned by the current list API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The number of project tables recorded in the disaster recovery metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("tableCnt")
        public Long tableCnt;

        public static ListDisasterRecoveriesResponseBodyDataDisasterRecoveries build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveriesResponseBodyDataDisasterRecoveries self = new ListDisasterRecoveriesResponseBodyDataDisasterRecoveries();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setAzStatusDetail(java.util.Map<String, DataDisasterRecoveriesAzStatusDetailValue> azStatusDetail) {
            this.azStatusDetail = azStatusDetail;
            return this;
        }
        public java.util.Map<String, DataDisasterRecoveriesAzStatusDetailValue> getAzStatusDetail() {
            return this.azStatusDetail;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setDataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }
        public Long getDataSize() {
            return this.dataSize;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setDrCreateTime(Long drCreateTime) {
            this.drCreateTime = drCreateTime;
            return this;
        }
        public Long getDrCreateTime() {
            return this.drCreateTime;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setDrStatus(String drStatus) {
            this.drStatus = drStatus;
            return this;
        }
        public String getDrStatus() {
            return this.drStatus;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setIsComputeDr(Boolean isComputeDr) {
            this.isComputeDr = isComputeDr;
            return this;
        }
        public Boolean getIsComputeDr() {
            return this.isComputeDr;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setIsResourceDr(Boolean isResourceDr) {
            this.isResourceDr = isResourceDr;
            return this;
        }
        public Boolean getIsResourceDr() {
            return this.isResourceDr;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setLastSwitchTime(Long lastSwitchTime) {
            this.lastSwitchTime = lastSwitchTime;
            return this;
        }
        public Long getLastSwitchTime() {
            return this.lastSwitchTime;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setQuotaNickname(String quotaNickname) {
            this.quotaNickname = quotaNickname;
            return this;
        }
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListDisasterRecoveriesResponseBodyDataDisasterRecoveries setTableCnt(Long tableCnt) {
            this.tableCnt = tableCnt;
            return this;
        }
        public Long getTableCnt() {
            return this.tableCnt;
        }

    }

    public static class ListDisasterRecoveriesResponseBodyData extends TeaModel {
        /**
         * <p>The list of projects on the current page, sorted by disaster recovery registration time in descending order. An empty list is returned if no matching registration records exist.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("disasterRecoveries")
        public java.util.List<ListDisasterRecoveriesResponseBodyDataDisasterRecoveries> disasterRecoveries;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The actual number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of disaster recovery registration records that meet the filtering conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListDisasterRecoveriesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveriesResponseBodyData self = new ListDisasterRecoveriesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveriesResponseBodyData setDisasterRecoveries(java.util.List<ListDisasterRecoveriesResponseBodyDataDisasterRecoveries> disasterRecoveries) {
            this.disasterRecoveries = disasterRecoveries;
            return this;
        }
        public java.util.List<ListDisasterRecoveriesResponseBodyDataDisasterRecoveries> getDisasterRecoveries() {
            return this.disasterRecoveries;
        }

        public ListDisasterRecoveriesResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListDisasterRecoveriesResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListDisasterRecoveriesResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
