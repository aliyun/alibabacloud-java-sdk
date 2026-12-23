// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class QueryAppInfoResponseBody extends TeaModel {
    /**
     * <p>The basic information about the application.</p>
     */
    @NameInMap("AppInfo")
    public QueryAppInfoResponseBodyAppInfo appInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>126D4DDD-05A5-49B1-B18C-39C4A929BFB2</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static QueryAppInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryAppInfoResponseBody self = new QueryAppInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryAppInfoResponseBody setAppInfo(QueryAppInfoResponseBodyAppInfo appInfo) {
        this.appInfo = appInfo;
        return this;
    }
    public QueryAppInfoResponseBodyAppInfo getAppInfo() {
        return this.appInfo;
    }

    public QueryAppInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class QueryAppInfoResponseBodyAppInfo extends TeaModel {
        /**
         * <p>The AppKey that uniquely identifies the application.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("AppKey")
        public String appKey;

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>My application</p>
         */
        @NameInMap("AppName")
        public String appName;

        /**
         * <p>The bundle ID of the iOS application.</p>
         * 
         * <strong>example:</strong>
         * <p>com.test.ios</p>
         */
        @NameInMap("BundleId")
        public String bundleId;

        /**
         * <p>Indicates whether the developer push certificate in the push configuration is available.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CertDevelopAvail")
        public Boolean certDevelopAvail;

        /**
         * <p>The expiration time of the push developer certificate, in UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-16T06:25:52Z</p>
         */
        @NameInMap("CertDevelopExpiration")
        public String certDevelopExpiration;

        /**
         * <p>Indicates whether the production push certificate in the push configuration is available.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CertProductAvail")
        public Boolean certProductAvail;

        /**
         * <p>The expiration time of the push production certificate, in UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-16T06:25:52Z</p>
         */
        @NameInMap("CertProductExpiration")
        public String certProductExpiration;

        /**
         * <p>The time when the application was created, in UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-16T06:25:52Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <strong>example:</strong>
         * <p>cn</p>
         */
        @NameInMap("DataRegion")
        public String dataRegion;

        /**
         * <p>The Base64-encoded string of the icon image.</p>
         * 
         * <strong>example:</strong>
         * <p>Base64-encoded string of the icon image</p>
         */
        @NameInMap("EncodedIcon")
        public String encodedIcon;

        /**
         * <p>The industry ID. Valid values:</p>
         * <ul>
         * <li>0: Social.</li>
         * <li>1: Photo and Video.</li>
         * <li>2: Productivity.</li>
         * <li>3: Lifestyle.</li>
         * <li>4: Food and Drink.</li>
         * <li>5: Utilities.</li>
         * <li>6: Entertainment.</li>
         * <li>7: Games.</li>
         * <li>8: Kids.</li>
         * <li>9: Education.</li>
         * <li>10: Newspapers and Magazines.</li>
         * <li>11: Health and Fitness.</li>
         * <li>12: Travel.</li>
         * <li>13: Music.</li>
         * <li>14: Sports.</li>
         * <li>15: Business.</li>
         * <li>16: News.</li>
         * <li>17: Finance.</li>
         * <li>18: Reference.</li>
         * <li>19: Navigation.</li>
         * <li>20: Medical.</li>
         * <li>21: Books.</li>
         * <li>22: Weather.</li>
         * <li>23: Smart IoT.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IndustryId")
        public Integer industryId;

        /**
         * <p>The package name of the Android application.</p>
         * 
         * <strong>example:</strong>
         * <p>com.test.android</p>
         */
        @NameInMap("PackageName")
        public String packageName;

        /**
         * <p>The ID of the workspace to which the application belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("ProductId")
        public Long productId;

        /**
         * <p>Indicates whether the application is in a read-only state.</p>
         * <blockquote>
         * <p>This field is used in specific scenarios and can be ignored if not needed.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Readonly")
        public Boolean readonly;

        /**
         * <p>The status of the application. Valid values:</p>
         * <ul>
         * <li>0: Normal.</li>
         * <li>-1: Soft deleted.</li>
         * <li>-2: Permanently deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The type of the application. Valid values:</p>
         * <ul>
         * <li>1: iOS.</li>
         * <li>2: Android.</li>
         * <li>8: Mobi web.</li>
         * <li>9: Mobi mobile.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static QueryAppInfoResponseBodyAppInfo build(java.util.Map<String, ?> map) throws Exception {
            QueryAppInfoResponseBodyAppInfo self = new QueryAppInfoResponseBodyAppInfo();
            return TeaModel.build(map, self);
        }

        public QueryAppInfoResponseBodyAppInfo setAppKey(String appKey) {
            this.appKey = appKey;
            return this;
        }
        public String getAppKey() {
            return this.appKey;
        }

        public QueryAppInfoResponseBodyAppInfo setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public QueryAppInfoResponseBodyAppInfo setBundleId(String bundleId) {
            this.bundleId = bundleId;
            return this;
        }
        public String getBundleId() {
            return this.bundleId;
        }

        public QueryAppInfoResponseBodyAppInfo setCertDevelopAvail(Boolean certDevelopAvail) {
            this.certDevelopAvail = certDevelopAvail;
            return this;
        }
        public Boolean getCertDevelopAvail() {
            return this.certDevelopAvail;
        }

        public QueryAppInfoResponseBodyAppInfo setCertDevelopExpiration(String certDevelopExpiration) {
            this.certDevelopExpiration = certDevelopExpiration;
            return this;
        }
        public String getCertDevelopExpiration() {
            return this.certDevelopExpiration;
        }

        public QueryAppInfoResponseBodyAppInfo setCertProductAvail(Boolean certProductAvail) {
            this.certProductAvail = certProductAvail;
            return this;
        }
        public Boolean getCertProductAvail() {
            return this.certProductAvail;
        }

        public QueryAppInfoResponseBodyAppInfo setCertProductExpiration(String certProductExpiration) {
            this.certProductExpiration = certProductExpiration;
            return this;
        }
        public String getCertProductExpiration() {
            return this.certProductExpiration;
        }

        public QueryAppInfoResponseBodyAppInfo setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public QueryAppInfoResponseBodyAppInfo setDataRegion(String dataRegion) {
            this.dataRegion = dataRegion;
            return this;
        }
        public String getDataRegion() {
            return this.dataRegion;
        }

        public QueryAppInfoResponseBodyAppInfo setEncodedIcon(String encodedIcon) {
            this.encodedIcon = encodedIcon;
            return this;
        }
        public String getEncodedIcon() {
            return this.encodedIcon;
        }

        public QueryAppInfoResponseBodyAppInfo setIndustryId(Integer industryId) {
            this.industryId = industryId;
            return this;
        }
        public Integer getIndustryId() {
            return this.industryId;
        }

        public QueryAppInfoResponseBodyAppInfo setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }
        public String getPackageName() {
            return this.packageName;
        }

        public QueryAppInfoResponseBodyAppInfo setProductId(Long productId) {
            this.productId = productId;
            return this;
        }
        public Long getProductId() {
            return this.productId;
        }

        public QueryAppInfoResponseBodyAppInfo setReadonly(Boolean readonly) {
            this.readonly = readonly;
            return this;
        }
        public Boolean getReadonly() {
            return this.readonly;
        }

        public QueryAppInfoResponseBodyAppInfo setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public QueryAppInfoResponseBodyAppInfo setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

}
