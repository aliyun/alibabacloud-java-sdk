// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSAssetDetailResponseBody extends TeaModel {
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
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public QueryRCSAssetDetailResponseBodyData data;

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

    public static QueryRCSAssetDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSAssetDetailResponseBody self = new QueryRCSAssetDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryRCSAssetDetailResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryRCSAssetDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryRCSAssetDetailResponseBody setData(QueryRCSAssetDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryRCSAssetDetailResponseBodyData getData() {
        return this.data;
    }

    public QueryRCSAssetDetailResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryRCSAssetDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryRCSAssetDetailResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo extends TeaModel {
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

        public static QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo self = new QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo setAssetFileAuditFailReason(String assetFileAuditFailReason) {
            this.assetFileAuditFailReason = assetFileAuditFailReason;
            return this;
        }
        public String getAssetFileAuditFailReason() {
            return this.assetFileAuditFailReason;
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo setThumbnailFileAuditFailReason(String thumbnailFileAuditFailReason) {
            this.thumbnailFileAuditFailReason = thumbnailFileAuditFailReason;
            return this;
        }
        public String getThumbnailFileAuditFailReason() {
            return this.thumbnailFileAuditFailReason;
        }

    }

    public static class QueryRCSAssetDetailResponseBodyDataAuditStatusList extends TeaModel {
        /**
         * <p>The review failure information. This parameter has a value only when auditStatus is 2.</p>
         */
        @NameInMap("AuditFailInfo")
        public QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo auditFailInfo;

        /**
         * <p>The aggregated review status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Under review.</li>
         * <li><strong>1</strong>: Approved.</li>
         * <li><strong>2</strong>: Rejected.</li>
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

        public static QueryRCSAssetDetailResponseBodyDataAuditStatusList build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetDetailResponseBodyDataAuditStatusList self = new QueryRCSAssetDetailResponseBodyDataAuditStatusList();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusList setAuditFailInfo(QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo auditFailInfo) {
            this.auditFailInfo = auditFailInfo;
            return this;
        }
        public QueryRCSAssetDetailResponseBodyDataAuditStatusListAuditFailInfo getAuditFailInfo() {
            return this.auditFailInfo;
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusList setAuditStatus(Long auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }
        public Long getAuditStatus() {
            return this.auditStatus;
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusList setBizProductType(Long bizProductType) {
            this.bizProductType = bizProductType;
            return this;
        }
        public Long getBizProductType() {
            return this.bizProductType;
        }

        public QueryRCSAssetDetailResponseBodyDataAuditStatusList setCarrier(Long carrier) {
            this.carrier = carrier;
            return this;
        }
        public Long getCarrier() {
            return this.carrier;
        }

    }

    public static class QueryRCSAssetDetailResponseBodyData extends TeaModel {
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
         * <li><strong>1</strong>: Image.</li>
         * <li><strong>2</strong>: Audio.</li>
         * <li><strong>3</strong>: Video.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AssetFileType")
        public Long assetFileType;

        /**
         * <p>The downloadable OSS URL of the asset file, which includes a signature and an expiration time.</p>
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
        public java.util.List<QueryRCSAssetDetailResponseBodyDataAuditStatusList> auditStatusList;

        /**
         * <p>The expiration status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Not expired.</li>
         * <li><strong>1</strong>: Expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ExpireStatus")
        public Long expireStatus;

        /**
         * <p>The downloadable OSS URL of the thumbnail file, which includes a signature and an expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss.example.com/thumb.jpg">https://oss.example.com/thumb.jpg</a></p>
         */
        @NameInMap("ThumbnailFileUrl")
        public String thumbnailFileUrl;

        public static QueryRCSAssetDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryRCSAssetDetailResponseBodyData self = new QueryRCSAssetDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryRCSAssetDetailResponseBodyData setAssetCode(String assetCode) {
            this.assetCode = assetCode;
            return this;
        }
        public String getAssetCode() {
            return this.assetCode;
        }

        public QueryRCSAssetDetailResponseBodyData setAssetFileSize(Long assetFileSize) {
            this.assetFileSize = assetFileSize;
            return this;
        }
        public Long getAssetFileSize() {
            return this.assetFileSize;
        }

        public QueryRCSAssetDetailResponseBodyData setAssetFileType(Long assetFileType) {
            this.assetFileType = assetFileType;
            return this;
        }
        public Long getAssetFileType() {
            return this.assetFileType;
        }

        public QueryRCSAssetDetailResponseBodyData setAssetFileUrl(String assetFileUrl) {
            this.assetFileUrl = assetFileUrl;
            return this;
        }
        public String getAssetFileUrl() {
            return this.assetFileUrl;
        }

        public QueryRCSAssetDetailResponseBodyData setAuditStatusList(java.util.List<QueryRCSAssetDetailResponseBodyDataAuditStatusList> auditStatusList) {
            this.auditStatusList = auditStatusList;
            return this;
        }
        public java.util.List<QueryRCSAssetDetailResponseBodyDataAuditStatusList> getAuditStatusList() {
            return this.auditStatusList;
        }

        public QueryRCSAssetDetailResponseBodyData setExpireStatus(Long expireStatus) {
            this.expireStatus = expireStatus;
            return this;
        }
        public Long getExpireStatus() {
            return this.expireStatus;
        }

        public QueryRCSAssetDetailResponseBodyData setThumbnailFileUrl(String thumbnailFileUrl) {
            this.thumbnailFileUrl = thumbnailFileUrl;
            return this;
        }
        public String getThumbnailFileUrl() {
            return this.thumbnailFileUrl;
        }

    }

}
