// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSAssetListResponseBody extends TeaModel {
    /**
     * <p>The detailed information returned when access is denied.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code. OK indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated response data.</p>
     */
    @NameInMap("Data")
    public QueryRCSAssetListResponseBodyData data;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A90E4451-FED7-49D2-87C8-00700A8C4D0D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * <ul>
     * <li><strong>true</strong>: The call was successful.</li>
     * <li><strong>false</strong>: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryRCSAssetListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSAssetListResponseBody self = new QueryRCSAssetListResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryRCSAssetListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryRCSAssetListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryRCSAssetListResponseBody setData(QueryRCSAssetListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryRCSAssetListResponseBodyData getData() {
        return this.data;
    }

    public QueryRCSAssetListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryRCSAssetListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryRCSAssetListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo extends TeaModel {
        /**
         * <p>The review failure reason for the asset file.</p>
         * 
         * <strong>example:</strong>
         * <p>Image resolution is too low</p>
         */
        @NameInMap("AssetFileAuditFailReason")
        public String assetFileAuditFailReason;

        /**
         * <p>The review failure reason for the thumbnail file.</p>
         * 
         * <strong>example:</strong>
         * <p>Thumbnail format is not supported</p>
         */
        @NameInMap("ThumbnailFileAuditFailReason")
        public String thumbnailFileAuditFailReason;

        public static QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo self = new QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo setAssetFileAuditFailReason(String assetFileAuditFailReason) {
            this.assetFileAuditFailReason = assetFileAuditFailReason;
            return this;
        }
        public String getAssetFileAuditFailReason() {
            return this.assetFileAuditFailReason;
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo setThumbnailFileAuditFailReason(String thumbnailFileAuditFailReason) {
            this.thumbnailFileAuditFailReason = thumbnailFileAuditFailReason;
            return this;
        }
        public String getThumbnailFileAuditFailReason() {
            return this.thumbnailFileAuditFailReason;
        }

    }

    public static class QueryRCSAssetListResponseBodyDataListAuditStatusList extends TeaModel {
        /**
         * <p>The review failure information. This parameter has a value only when auditStatus is 2.</p>
         */
        @NameInMap("AuditFailInfo")
        public QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo auditFailInfo;

        /**
         * <p>The aggregated review status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: under review.</li>
         * <li><strong>1</strong>: approved.</li>
         * <li><strong>2</strong>: rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AuditStatus")
        public Long auditStatus;

        /**
         * <p>The product type. Valid values:</p>
         * <ul>
         * <li><strong>10</strong>: 5G notification.</li>
         * <li><strong>11</strong>: 5G marketing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("BizProductType")
        public Long bizProductType;

        /**
         * <p>The carrier. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: China Mobile.</li>
         * <li><strong>2</strong>: China Unicom.</li>
         * <li><strong>3</strong>: China Telecom.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Carrier")
        public Long carrier;

        public static QueryRCSAssetListResponseBodyDataListAuditStatusList build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetListResponseBodyDataListAuditStatusList self = new QueryRCSAssetListResponseBodyDataListAuditStatusList();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusList setAuditFailInfo(QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo auditFailInfo) {
            this.auditFailInfo = auditFailInfo;
            return this;
        }
        public QueryRCSAssetListResponseBodyDataListAuditStatusListAuditFailInfo getAuditFailInfo() {
            return this.auditFailInfo;
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusList setAuditStatus(Long auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }
        public Long getAuditStatus() {
            return this.auditStatus;
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusList setBizProductType(Long bizProductType) {
            this.bizProductType = bizProductType;
            return this;
        }
        public Long getBizProductType() {
            return this.bizProductType;
        }

        public QueryRCSAssetListResponseBodyDataListAuditStatusList setCarrier(Long carrier) {
            this.carrier = carrier;
            return this;
        }
        public Long getCarrier() {
            return this.carrier;
        }

    }

    public static class QueryRCSAssetListResponseBodyDataList extends TeaModel {
        /**
         * <p>The asset code.</p>
         * 
         * <strong>example:</strong>
         * <p>ASSET_1721932656000a1b2c3</p>
         */
        @NameInMap("AssetCode")
        public String assetCode;

        /**
         * <p>The asset file size, in kB.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("AssetFileSize")
        public Long assetFileSize;

        /**
         * <p>The asset file type. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: image.</li>
         * <li><strong>2</strong>: audio.</li>
         * <li><strong>3</strong>: video.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AssetFileType")
        public Long assetFileType;

        /**
         * <p>The downloadable OSS URL of the asset file, which contains a signature and an expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss.example.com/asset.jpg">https://oss.example.com/asset.jpg</a></p>
         */
        @NameInMap("AssetFileUrl")
        public String assetFileUrl;

        /**
         * <p>The list of review statuses aggregated by carrier and product type.</p>
         */
        @NameInMap("AuditStatusList")
        public java.util.List<QueryRCSAssetListResponseBodyDataListAuditStatusList> auditStatusList;

        /**
         * <p>The expiration status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: not expired.</li>
         * <li><strong>1</strong>: expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ExpireStatus")
        public Long expireStatus;

        /**
         * <p>The number of days since the asset was last used.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("LastUsedDays")
        public String lastUsedDays;

        /**
         * <p>The signature name.</p>
         * 
         * <strong>example:</strong>
         * <p>Chinese_Signature</p>
         */
        @NameInMap("SignName")
        public String signName;

        /**
         * <p>The downloadable OSS URL of the thumbnail file, which contains a signature and an expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss.example.com/thumb.jpg">https://oss.example.com/thumb.jpg</a></p>
         */
        @NameInMap("ThumbnailFileUrl")
        public String thumbnailFileUrl;

        public static QueryRCSAssetListResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetListResponseBodyDataList self = new QueryRCSAssetListResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetListResponseBodyDataList setAssetCode(String assetCode) {
            this.assetCode = assetCode;
            return this;
        }
        public String getAssetCode() {
            return this.assetCode;
        }

        public QueryRCSAssetListResponseBodyDataList setAssetFileSize(Long assetFileSize) {
            this.assetFileSize = assetFileSize;
            return this;
        }
        public Long getAssetFileSize() {
            return this.assetFileSize;
        }

        public QueryRCSAssetListResponseBodyDataList setAssetFileType(Long assetFileType) {
            this.assetFileType = assetFileType;
            return this;
        }
        public Long getAssetFileType() {
            return this.assetFileType;
        }

        public QueryRCSAssetListResponseBodyDataList setAssetFileUrl(String assetFileUrl) {
            this.assetFileUrl = assetFileUrl;
            return this;
        }
        public String getAssetFileUrl() {
            return this.assetFileUrl;
        }

        public QueryRCSAssetListResponseBodyDataList setAuditStatusList(java.util.List<QueryRCSAssetListResponseBodyDataListAuditStatusList> auditStatusList) {
            this.auditStatusList = auditStatusList;
            return this;
        }
        public java.util.List<QueryRCSAssetListResponseBodyDataListAuditStatusList> getAuditStatusList() {
            return this.auditStatusList;
        }

        public QueryRCSAssetListResponseBodyDataList setExpireStatus(Long expireStatus) {
            this.expireStatus = expireStatus;
            return this;
        }
        public Long getExpireStatus() {
            return this.expireStatus;
        }

        public QueryRCSAssetListResponseBodyDataList setLastUsedDays(String lastUsedDays) {
            this.lastUsedDays = lastUsedDays;
            return this;
        }
        public String getLastUsedDays() {
            return this.lastUsedDays;
        }

        public QueryRCSAssetListResponseBodyDataList setSignName(String signName) {
            this.signName = signName;
            return this;
        }
        public String getSignName() {
            return this.signName;
        }

        public QueryRCSAssetListResponseBodyDataList setThumbnailFileUrl(String thumbnailFileUrl) {
            this.thumbnailFileUrl = thumbnailFileUrl;
            return this;
        }
        public String getThumbnailFileUrl() {
            return this.thumbnailFileUrl;
        }

    }

    public static class QueryRCSAssetListResponseBodyData extends TeaModel {
        /**
         * <p>The list of assets.</p>
         */
        @NameInMap("List")
        public java.util.List<QueryRCSAssetListResponseBodyDataList> list;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Long pageNo;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of assets.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QueryRCSAssetListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetListResponseBodyData self = new QueryRCSAssetListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetListResponseBodyData setList(java.util.List<QueryRCSAssetListResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<QueryRCSAssetListResponseBodyDataList> getList() {
            return this.list;
        }

        public QueryRCSAssetListResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public QueryRCSAssetListResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public QueryRCSAssetListResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
