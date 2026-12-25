// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class CreateUserCloudAccessResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public CreateUserCloudAccessResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>f12ab3e8-76a9-4f2b-8c10-2d31ae479006</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static CreateUserCloudAccessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateUserCloudAccessResponseBody self = new CreateUserCloudAccessResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateUserCloudAccessResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateUserCloudAccessResponseBody setData(CreateUserCloudAccessResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateUserCloudAccessResponseBodyData getData() {
        return this.data;
    }

    public CreateUserCloudAccessResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateUserCloudAccessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateUserCloudAccessResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class CreateUserCloudAccessResponseBodyData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>AWS 业务监控接入</p>
         */
        @NameInMap("CloudAccessDesc")
        public String cloudAccessDesc;

        /**
         * <strong>example:</strong>
         * <p>uoo5ql3lmh1hnbditdlpsl3026</p>
         */
        @NameInMap("CloudAccessId")
        public String cloudAccessId;

        /**
         * <strong>example:</strong>
         * <p>AKI***LE</p>
         */
        @NameInMap("CloudAccessKeyIdDigest")
        public String cloudAccessKeyIdDigest;

        /**
         * <strong>example:</strong>
         * <p>wJa***EY</p>
         */
        @NameInMap("CloudAccessSecretDigest")
        public String cloudAccessSecretDigest;

        /**
         * <strong>example:</strong>
         * <p>aws</p>
         */
        @NameInMap("CloudType")
        public String cloudType;

        /**
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CloudUserId")
        public String cloudUserId;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("KmsKeyRegion")
        public String kmsKeyRegion;

        /**
         * <strong>example:</strong>
         * <p>d20***fe930</p>
         */
        @NameInMap("KmsMainKeyId")
        public String kmsMainKeyId;

        public static CreateUserCloudAccessResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateUserCloudAccessResponseBodyData self = new CreateUserCloudAccessResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessDesc(String cloudAccessDesc) {
            this.cloudAccessDesc = cloudAccessDesc;
            return this;
        }
        public String getCloudAccessDesc() {
            return this.cloudAccessDesc;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessId(String cloudAccessId) {
            this.cloudAccessId = cloudAccessId;
            return this;
        }
        public String getCloudAccessId() {
            return this.cloudAccessId;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessKeyIdDigest(String cloudAccessKeyIdDigest) {
            this.cloudAccessKeyIdDigest = cloudAccessKeyIdDigest;
            return this;
        }
        public String getCloudAccessKeyIdDigest() {
            return this.cloudAccessKeyIdDigest;
        }

        public CreateUserCloudAccessResponseBodyData setCloudAccessSecretDigest(String cloudAccessSecretDigest) {
            this.cloudAccessSecretDigest = cloudAccessSecretDigest;
            return this;
        }
        public String getCloudAccessSecretDigest() {
            return this.cloudAccessSecretDigest;
        }

        public CreateUserCloudAccessResponseBodyData setCloudType(String cloudType) {
            this.cloudType = cloudType;
            return this;
        }
        public String getCloudType() {
            return this.cloudType;
        }

        public CreateUserCloudAccessResponseBodyData setCloudUserId(String cloudUserId) {
            this.cloudUserId = cloudUserId;
            return this;
        }
        public String getCloudUserId() {
            return this.cloudUserId;
        }

        public CreateUserCloudAccessResponseBodyData setKmsKeyRegion(String kmsKeyRegion) {
            this.kmsKeyRegion = kmsKeyRegion;
            return this;
        }
        public String getKmsKeyRegion() {
            return this.kmsKeyRegion;
        }

        public CreateUserCloudAccessResponseBodyData setKmsMainKeyId(String kmsMainKeyId) {
            this.kmsMainKeyId = kmsMainKeyId;
            return this;
        }
        public String getKmsMainKeyId() {
            return this.kmsMainKeyId;
        }

    }

}
