// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryAzResponseBody extends TeaModel {
    /**
     * <p>The query result of the zone-disaster recovery zones for the project.</p>
     */
    @NameInMap("data")
    public ListDisasterRecoveryAzResponseBodyData data;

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

    public static ListDisasterRecoveryAzResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryAzResponseBody self = new ListDisasterRecoveryAzResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryAzResponseBody setData(ListDisasterRecoveryAzResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListDisasterRecoveryAzResponseBodyData getData() {
        return this.data;
    }

    public ListDisasterRecoveryAzResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListDisasterRecoveryAzResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListDisasterRecoveryAzResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListDisasterRecoveryAzResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus extends TeaModel {
        /**
         * <p>The compute disaster recovery status. A value of inuse is returned for the zone where the source cluster resides, and a value of reserved is returned for the zone where the disaster recovery cluster resides. This value is not set for other zones.</p>
         * 
         * <strong>example:</strong>
         * <p>inuse</p>
         */
        @NameInMap("computeAzStatus")
        public String computeAzStatus;

        /**
         * <p>The storage disaster recovery status. preparing indicates that preparation is in progress, and ready indicates that the zone is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("storageAzStatus")
        public String storageAzStatus;

        public static ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus self = new ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus setComputeAzStatus(String computeAzStatus) {
            this.computeAzStatus = computeAzStatus;
            return this;
        }
        public String getComputeAzStatus() {
            return this.computeAzStatus;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus setStorageAzStatus(String storageAzStatus) {
            this.storageAzStatus = storageAzStatus;
            return this;
        }
        public String getStorageAzStatus() {
            return this.storageAzStatus;
        }

    }

    public static class ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones extends TeaModel {
        /**
         * <p>The ID of the zone corresponding to this entry.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("availableZone")
        public String availableZone;

        /**
         * <p>The amount of data stored in the project. Entries for different zones of the same project return the same project statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>1048576</p>
         */
        @NameInMap("dataSize")
        public Long dataSize;

        /**
         * <p>This field is not returned by the current API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("id")
        public Long id;

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The minimum number of compute units (CUs) for this compute quota.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("quota")
        public Long quota;

        /**
         * <p>The name of the parent quota to which the default compute quota of the project belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_parent_quota</p>
         */
        @NameInMap("quotaName")
        public String quotaName;

        /**
         * <p>The alias of the default compute quota for the project.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_quota</p>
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
         * <p>The name of the source compute cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_cluster</p>
         */
        @NameInMap("srcCluster")
        public String srcCluster;

        /**
         * <p>The status of the disaster recovery zone.</p>
         */
        @NameInMap("status")
        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus status;

        /**
         * <p>The time when the server generated the status entry for this zone. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        @NameInMap("statusModifiedTime")
        public Long statusModifiedTime;

        /**
         * <p>The number of project tables recorded in the disaster recovery metadata. Entries for different zones of the same project return the same project statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("tableCnt")
        public Long tableCnt;

        public static ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones self = new ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setAvailableZone(String availableZone) {
            this.availableZone = availableZone;
            return this;
        }
        public String getAvailableZone() {
            return this.availableZone;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setDataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }
        public Long getDataSize() {
            return this.dataSize;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setQuota(Long quota) {
            this.quota = quota;
            return this;
        }
        public Long getQuota() {
            return this.quota;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setQuotaName(String quotaName) {
            this.quotaName = quotaName;
            return this;
        }
        public String getQuotaName() {
            return this.quotaName;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setQuotaNickname(String quotaNickname) {
            this.quotaNickname = quotaNickname;
            return this;
        }
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setSrcCluster(String srcCluster) {
            this.srcCluster = srcCluster;
            return this;
        }
        public String getSrcCluster() {
            return this.srcCluster;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setStatus(ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus status) {
            this.status = status;
            return this;
        }
        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZonesStatus getStatus() {
            return this.status;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setStatusModifiedTime(Long statusModifiedTime) {
            this.statusModifiedTime = statusModifiedTime;
            return this;
        }
        public Long getStatusModifiedTime() {
            return this.statusModifiedTime;
        }

        public ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones setTableCnt(Long tableCnt) {
            this.tableCnt = tableCnt;
            return this;
        }
        public Long getTableCnt() {
            return this.tableCnt;
        }

    }

    public static class ListDisasterRecoveryAzResponseBodyData extends TeaModel {
        /**
         * <p>The list of zone-disaster recovery zones configured for the project. Each element corresponds to a zone. This field is omitted in the response if the project has no disaster recovery registration records or if no compute disaster recovery quota is matched.</p>
         */
        @NameInMap("disasterRecoveriesAvailableZones")
        public java.util.List<ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones> disasterRecoveriesAvailableZones;

        public static ListDisasterRecoveryAzResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListDisasterRecoveryAzResponseBodyData self = new ListDisasterRecoveryAzResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListDisasterRecoveryAzResponseBodyData setDisasterRecoveriesAvailableZones(java.util.List<ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones> disasterRecoveriesAvailableZones) {
            this.disasterRecoveriesAvailableZones = disasterRecoveriesAvailableZones;
            return this;
        }
        public java.util.List<ListDisasterRecoveryAzResponseBodyDataDisasterRecoveriesAvailableZones> getDisasterRecoveriesAvailableZones() {
            return this.disasterRecoveriesAvailableZones;
        }

    }

}
