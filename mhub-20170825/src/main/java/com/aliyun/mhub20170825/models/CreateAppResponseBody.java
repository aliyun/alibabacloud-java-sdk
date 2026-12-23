// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class CreateAppResponseBody extends TeaModel {
    /**
     * <p>The basic information of the application.</p>
     */
    @NameInMap("AppInfo")
    public CreateAppResponseBodyAppInfo appInfo;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>126D4DDD-05A5-49B1-B18C-39C4A929****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAppResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAppResponseBody self = new CreateAppResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAppResponseBody setAppInfo(CreateAppResponseBodyAppInfo appInfo) {
        this.appInfo = appInfo;
        return this;
    }
    public CreateAppResponseBodyAppInfo getAppInfo() {
        return this.appInfo;
    }

    public CreateAppResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateAppResponseBodyAppInfo extends TeaModel {
        /**
         * <p>The AppKey of the application, which uniquely identifies the application in API requests.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("AppKey")
        public String appKey;

        /**
         * <p>The bundle ID of the iOS application.</p>
         * 
         * <strong>example:</strong>
         * <p>com.test.ios</p>
         */
        @NameInMap("BundleId")
        public String bundleId;

        /**
         * <p>The UTC time when the application was created.</p>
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
         * <p>The description of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>Application description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The UTC time when the application was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-16T06:25:52Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>My application</p>
         */
        @NameInMap("Name")
        public String name;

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
         * <p>123456</p>
         */
        @NameInMap("ProductId")
        public Integer productId;

        /**
         * <p>The type of the application. Valid values:</p>
         * <ul>
         * <li>1: iOS</li>
         * <li>2: Android</li>
         * <li>8: Mobi web</li>
         * <li>9: Mobi mobile</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        public static CreateAppResponseBodyAppInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateAppResponseBodyAppInfo self = new CreateAppResponseBodyAppInfo();
            return TeaModel.build(map, self);
        }

        public CreateAppResponseBodyAppInfo setAppKey(String appKey) {
            this.appKey = appKey;
            return this;
        }
        public String getAppKey() {
            return this.appKey;
        }

        public CreateAppResponseBodyAppInfo setBundleId(String bundleId) {
            this.bundleId = bundleId;
            return this;
        }
        public String getBundleId() {
            return this.bundleId;
        }

        public CreateAppResponseBodyAppInfo setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public CreateAppResponseBodyAppInfo setDataRegion(String dataRegion) {
            this.dataRegion = dataRegion;
            return this;
        }
        public String getDataRegion() {
            return this.dataRegion;
        }

        public CreateAppResponseBodyAppInfo setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateAppResponseBodyAppInfo setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public CreateAppResponseBodyAppInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateAppResponseBodyAppInfo setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }
        public String getPackageName() {
            return this.packageName;
        }

        public CreateAppResponseBodyAppInfo setProductId(Integer productId) {
            this.productId = productId;
            return this;
        }
        public Integer getProductId() {
            return this.productId;
        }

        public CreateAppResponseBodyAppInfo setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

    }

}
