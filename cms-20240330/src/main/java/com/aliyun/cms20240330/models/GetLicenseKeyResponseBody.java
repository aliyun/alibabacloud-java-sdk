// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetLicenseKeyResponseBody extends TeaModel {
    /**
     * <p>The access credential details.</p>
     */
    @NameInMap("data")
    public GetLicenseKeyResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetLicenseKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLicenseKeyResponseBody self = new GetLicenseKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLicenseKeyResponseBody setData(GetLicenseKeyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetLicenseKeyResponseBodyData getData() {
        return this.data;
    }

    public GetLicenseKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetLicenseKeyResponseBodyData extends TeaModel {
        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00.000Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the purpose of the access credential. If not specified, null is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Application access credential</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Indicates whether the access credential is the default credential.</p>
         */
        @NameInMap("isDefault")
        public Boolean isDefault;

        /**
         * <p>The name of the access credential. The name is case-sensitive and must be 1 to 32 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>prod01</p>
         */
        @NameInMap("keyName")
        public String keyName;

        /**
         * <p>The plaintext value of the access credential. Keep it secure and avoid writing it to logs.</p>
         * 
         * <strong>example:</strong>
         * <p>example-license-key-****</p>
         */
        @NameInMap("licenseKey")
        public String licenseKey;

        /**
         * <p>The last modified time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00.000Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetLicenseKeyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetLicenseKeyResponseBodyData self = new GetLicenseKeyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetLicenseKeyResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetLicenseKeyResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetLicenseKeyResponseBodyData setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        public GetLicenseKeyResponseBodyData setKeyName(String keyName) {
            this.keyName = keyName;
            return this;
        }
        public String getKeyName() {
            return this.keyName;
        }

        public GetLicenseKeyResponseBodyData setLicenseKey(String licenseKey) {
            this.licenseKey = licenseKey;
            return this;
        }
        public String getLicenseKey() {
            return this.licenseKey;
        }

        public GetLicenseKeyResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
