// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDisasterRecoveryResponseBody extends TeaModel {
    /**
     * <p>The disaster recovery details of the specified project. This parameter is empty if no disaster recovery registration record exists.</p>
     */
    @NameInMap("data")
    public GetDisasterRecoveryResponseBodyData data;

    /**
     * <p>The error code. This parameter is empty if the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the query is successful.</p>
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

    public static GetDisasterRecoveryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDisasterRecoveryResponseBody self = new GetDisasterRecoveryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDisasterRecoveryResponseBody setData(GetDisasterRecoveryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDisasterRecoveryResponseBodyData getData() {
        return this.data;
    }

    public GetDisasterRecoveryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetDisasterRecoveryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetDisasterRecoveryResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetDisasterRecoveryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDisasterRecoveryResponseBodyData extends TeaModel {
        /**
         * <p>The disaster recovery status of each zone. The key is the zone identifier, and the value is the status object of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cn-hangzhou-h&quot;:{&quot;storageAzStatus&quot;:&quot;inuse&quot;,&quot;computeAzStatus&quot;:&quot;inuse&quot;}}</p>
         */
        @NameInMap("azStatusDetail")
        public java.util.Map<String, DataAzStatusDetailValue> azStatusDetail;

        /**
         * <p>The time when disaster recovery was created. This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-04T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The volume of data stored in the project.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("dataSize")
        public Long dataSize;

        /**
         * <p>The creation time of the disaster recovery registration for the project, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        @NameInMap("drCreateTime")
        public Long drCreateTime;

        /**
         * <p>The storage disaster recovery status of the project. Valid values:</p>
         * <ul>
         * <li>preparing: Disaster recovery is being enabled.</li>
         * <li>inuse: Disaster recovery is enabled.</li>
         * <li>shrinking: Disaster recovery is being disabled.</li>
         * <li>normal: Storage is restored to normal.</li>
         * <li>failed: Status transition failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        @NameInMap("drStatus")
        public String drStatus;

        /**
         * <p>This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>Indicates whether disaster recovery is enabled for compute.</p>
         */
        @NameInMap("isComputeDr")
        public Boolean isComputeDr;

        /**
         * <p>Indicates whether disaster recovery is enabled for resources.</p>
         */
        @NameInMap("isResourceDr")
        public Boolean isResourceDr;

        /**
         * <p>The time when the default compute quota of the project last switched zones, represented as a UNIX timestamp in milliseconds. This field is empty if no switch time is available.</p>
         * 
         * <strong>example:</strong>
         * <p>1735776000000</p>
         */
        @NameInMap("lastSwitchTime")
        public Long lastSwitchTime;

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The quota name. This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>quota-demo</p>
         */
        @NameInMap("quotaNickname")
        public String quotaNickname;

        /**
         * <p>The region. This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The running status. This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The number of tables recorded in the disaster recovery metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("tableCnt")
        public Long tableCnt;

        public static GetDisasterRecoveryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDisasterRecoveryResponseBodyData self = new GetDisasterRecoveryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDisasterRecoveryResponseBodyData setAzStatusDetail(java.util.Map<String, DataAzStatusDetailValue> azStatusDetail) {
            this.azStatusDetail = azStatusDetail;
            return this;
        }
        public java.util.Map<String, DataAzStatusDetailValue> getAzStatusDetail() {
            return this.azStatusDetail;
        }

        public GetDisasterRecoveryResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetDisasterRecoveryResponseBodyData setDataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }
        public Long getDataSize() {
            return this.dataSize;
        }

        public GetDisasterRecoveryResponseBodyData setDrCreateTime(Long drCreateTime) {
            this.drCreateTime = drCreateTime;
            return this;
        }
        public Long getDrCreateTime() {
            return this.drCreateTime;
        }

        public GetDisasterRecoveryResponseBodyData setDrStatus(String drStatus) {
            this.drStatus = drStatus;
            return this;
        }
        public String getDrStatus() {
            return this.drStatus;
        }

        public GetDisasterRecoveryResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDisasterRecoveryResponseBodyData setIsComputeDr(Boolean isComputeDr) {
            this.isComputeDr = isComputeDr;
            return this;
        }
        public Boolean getIsComputeDr() {
            return this.isComputeDr;
        }

        public GetDisasterRecoveryResponseBodyData setIsResourceDr(Boolean isResourceDr) {
            this.isResourceDr = isResourceDr;
            return this;
        }
        public Boolean getIsResourceDr() {
            return this.isResourceDr;
        }

        public GetDisasterRecoveryResponseBodyData setLastSwitchTime(Long lastSwitchTime) {
            this.lastSwitchTime = lastSwitchTime;
            return this;
        }
        public Long getLastSwitchTime() {
            return this.lastSwitchTime;
        }

        public GetDisasterRecoveryResponseBodyData setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetDisasterRecoveryResponseBodyData setQuotaNickname(String quotaNickname) {
            this.quotaNickname = quotaNickname;
            return this;
        }
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        public GetDisasterRecoveryResponseBodyData setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetDisasterRecoveryResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetDisasterRecoveryResponseBodyData setTableCnt(Long tableCnt) {
            this.tableCnt = tableCnt;
            return this;
        }
        public Long getTableCnt() {
            return this.tableCnt;
        }

    }

}
