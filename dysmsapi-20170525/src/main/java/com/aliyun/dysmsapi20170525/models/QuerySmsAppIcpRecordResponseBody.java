// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySmsAppIcpRecordResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>A value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.htm">Error codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of app ICP filing entity details.</p>
     */
    @NameInMap("Data")
    public java.util.List<QuerySmsAppIcpRecordResponseBodyData> data;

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
     * <p>C9955E63-8BFF-101D-80A1-E6998DFEFF1A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the operation is successful. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: The operation is successful.</p>
     * </li>
     * <li><p><strong>false</strong>: The operation fails.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QuerySmsAppIcpRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySmsAppIcpRecordResponseBody self = new QuerySmsAppIcpRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySmsAppIcpRecordResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QuerySmsAppIcpRecordResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QuerySmsAppIcpRecordResponseBody setData(java.util.List<QuerySmsAppIcpRecordResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<QuerySmsAppIcpRecordResponseBodyData> getData() {
        return this.data;
    }

    public QuerySmsAppIcpRecordResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QuerySmsAppIcpRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QuerySmsAppIcpRecordResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QuerySmsAppIcpRecordResponseBodyData extends TeaModel {
        /**
         * <p>The approval date in the YYYY-MM-DD format.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-01-01</p>
         */
        @NameInMap("AppApprovalDate")
        public String appApprovalDate;

        /**
         * <p>The ICP filing number or license number.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("AppIcpLicenseNumber")
        public String appIcpLicenseNumber;

        /**
         * <p>The app ICP filing material ID.</p>
         * 
         * <strong>example:</strong>
         * <p>51</p>
         */
        @NameInMap("AppIcpRecordId")
        public Long appIcpRecordId;

        /**
         * <p>The file key of the app ICP filing screenshot returned by OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>10000025<em><strong><strong>02/ac181696-</strong></strong>-49c6-90dc-50689267aa00_mhsjd8b8_17****</em>662348.jpeg</p>
         */
        @NameInMap("AppIcpRecordPic")
        public String appIcpRecordPic;

        /**
         * <p>The URL of the app ICP filing screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://alicom-fc-media.oss-cn-zhangjiakou.aliyuncs.com/100000****50802/afde****-496d-46e4-899d-b43758****8_mhk9oz0p_176224****542.png?Expires=1762****6&OSSAccessKeyId=bypFN****73PsLI&Signature=BygI9X****h7%2FXmFIo****FB2c%3D">https://alicom-fc-media.oss-cn-zhangjiakou.aliyuncs.com/100000****50802/afde****-496d-46e4-899d-b43758****8_mhk9oz0p_176224****542.png?Expires=1762****6&amp;OSSAccessKeyId=bypFN****73PsLI&amp;Signature=BygI9X****h7%2FXmFIo****FB2c%3D</a></p>
         */
        @NameInMap("AppIcpRecordPicUrl")
        public String appIcpRecordPicUrl;

        /**
         * <p>The name of the organizer.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        @NameInMap("AppPrincipalUnitName")
        public String appPrincipalUnitName;

        /**
         * <p>The OSS key of the app runtime screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("AppRuntimePic")
        public String appRuntimePic;

        /**
         * <p>The URL of the app runtime screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("AppRuntimePicUrl")
        public String appRuntimePicUrl;

        /**
         * <p>The app service name.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("AppServiceName")
        public String appServiceName;

        /**
         * <p>The OSS key of the app store download screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("AppStoreDownloadPic")
        public String appStoreDownloadPic;

        /**
         * <p>The URL of the app store download screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        @NameInMap("AppStoreDownloadPicUrl")
        public String appStoreDownloadPicUrl;

        /**
         * <p>The link to the app in the app store.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://apps.apple.com/cn/app/%E9%98%BF%E9%87%8C%E4%BA%91/id981011420">https://apps.apple.com/cn/app/%E9%98%BF%E9%87%8C%E4%BA%91/id981011420</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        public static QuerySmsAppIcpRecordResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QuerySmsAppIcpRecordResponseBodyData self = new QuerySmsAppIcpRecordResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppApprovalDate(String appApprovalDate) {
            this.appApprovalDate = appApprovalDate;
            return this;
        }
        public String getAppApprovalDate() {
            return this.appApprovalDate;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppIcpLicenseNumber(String appIcpLicenseNumber) {
            this.appIcpLicenseNumber = appIcpLicenseNumber;
            return this;
        }
        public String getAppIcpLicenseNumber() {
            return this.appIcpLicenseNumber;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppIcpRecordId(Long appIcpRecordId) {
            this.appIcpRecordId = appIcpRecordId;
            return this;
        }
        public Long getAppIcpRecordId() {
            return this.appIcpRecordId;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppIcpRecordPic(String appIcpRecordPic) {
            this.appIcpRecordPic = appIcpRecordPic;
            return this;
        }
        public String getAppIcpRecordPic() {
            return this.appIcpRecordPic;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppIcpRecordPicUrl(String appIcpRecordPicUrl) {
            this.appIcpRecordPicUrl = appIcpRecordPicUrl;
            return this;
        }
        public String getAppIcpRecordPicUrl() {
            return this.appIcpRecordPicUrl;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppPrincipalUnitName(String appPrincipalUnitName) {
            this.appPrincipalUnitName = appPrincipalUnitName;
            return this;
        }
        public String getAppPrincipalUnitName() {
            return this.appPrincipalUnitName;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppRuntimePic(String appRuntimePic) {
            this.appRuntimePic = appRuntimePic;
            return this;
        }
        public String getAppRuntimePic() {
            return this.appRuntimePic;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppRuntimePicUrl(String appRuntimePicUrl) {
            this.appRuntimePicUrl = appRuntimePicUrl;
            return this;
        }
        public String getAppRuntimePicUrl() {
            return this.appRuntimePicUrl;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppServiceName(String appServiceName) {
            this.appServiceName = appServiceName;
            return this;
        }
        public String getAppServiceName() {
            return this.appServiceName;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppStoreDownloadPic(String appStoreDownloadPic) {
            this.appStoreDownloadPic = appStoreDownloadPic;
            return this;
        }
        public String getAppStoreDownloadPic() {
            return this.appStoreDownloadPic;
        }

        public QuerySmsAppIcpRecordResponseBodyData setAppStoreDownloadPicUrl(String appStoreDownloadPicUrl) {
            this.appStoreDownloadPicUrl = appStoreDownloadPicUrl;
            return this;
        }
        public String getAppStoreDownloadPicUrl() {
            return this.appStoreDownloadPicUrl;
        }

        public QuerySmsAppIcpRecordResponseBodyData setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

    }

}
