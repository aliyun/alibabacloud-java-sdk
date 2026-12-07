// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class BatchUnbindDevicesRequest extends TeaModel {
    /**
     * <p>The user information.</p>
     */
    @NameInMap("BatchUnbindDevicesParams")
    public java.util.List<BatchUnbindDevicesRequestBatchUnbindDevicesParams> batchUnbindDevicesParams;

    public static BatchUnbindDevicesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUnbindDevicesRequest self = new BatchUnbindDevicesRequest();
        return TeaModel.build(map, self);
    }

    public BatchUnbindDevicesRequest setBatchUnbindDevicesParams(java.util.List<BatchUnbindDevicesRequestBatchUnbindDevicesParams> batchUnbindDevicesParams) {
        this.batchUnbindDevicesParams = batchUnbindDevicesParams;
        return this;
    }
    public java.util.List<BatchUnbindDevicesRequestBatchUnbindDevicesParams> getBatchUnbindDevicesParams() {
        return this.batchUnbindDevicesParams;
    }

    public static class BatchUnbindDevicesRequestBatchUnbindDevicesParams extends TeaModel {
        /**
         * <p>The language identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        @NameInMap("AcceptLanguage")
        public String acceptLanguage;

        /**
         * <p>The AD domain.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.example.com</p>
         */
        @NameInMap("AdDomain")
        public String adDomain;

        /**
         * <p>The directory ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-83k2example</p>
         */
        @NameInMap("DirectoryId")
        public String directoryId;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The user type.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMPLE</p>
         */
        @NameInMap("UserType")
        public String userType;

        public static BatchUnbindDevicesRequestBatchUnbindDevicesParams build(java.util.Map<String, ?> map) throws Exception {
            BatchUnbindDevicesRequestBatchUnbindDevicesParams self = new BatchUnbindDevicesRequestBatchUnbindDevicesParams();
            return TeaModel.build(map, self);
        }

        public BatchUnbindDevicesRequestBatchUnbindDevicesParams setAcceptLanguage(String acceptLanguage) {
            this.acceptLanguage = acceptLanguage;
            return this;
        }
        public String getAcceptLanguage() {
            return this.acceptLanguage;
        }

        public BatchUnbindDevicesRequestBatchUnbindDevicesParams setAdDomain(String adDomain) {
            this.adDomain = adDomain;
            return this;
        }
        public String getAdDomain() {
            return this.adDomain;
        }

        public BatchUnbindDevicesRequestBatchUnbindDevicesParams setDirectoryId(String directoryId) {
            this.directoryId = directoryId;
            return this;
        }
        public String getDirectoryId() {
            return this.directoryId;
        }

        public BatchUnbindDevicesRequestBatchUnbindDevicesParams setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public BatchUnbindDevicesRequestBatchUnbindDevicesParams setUserType(String userType) {
            this.userType = userType;
            return this;
        }
        public String getUserType() {
            return this.userType;
        }

    }

}
