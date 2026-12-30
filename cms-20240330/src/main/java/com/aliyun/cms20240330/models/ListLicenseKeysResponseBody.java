// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListLicenseKeysResponseBody extends TeaModel {
    /**
     * <p>The list of collection credential metadata in the workspace. The plaintext of the credentials is not included.</p>
     */
    @NameInMap("data")
    public java.util.List<ListLicenseKeysResponseBodyData> data;

    /**
     * <p>The maximum number of results to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>fe39a2c1b00f4a0eb7ba4f81d983165d27809294417b4b488f4f099220d31f60</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListLicenseKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLicenseKeysResponseBody self = new ListLicenseKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLicenseKeysResponseBody setData(java.util.List<ListLicenseKeysResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListLicenseKeysResponseBodyData> getData() {
        return this.data;
    }

    public ListLicenseKeysResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLicenseKeysResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListLicenseKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListLicenseKeysResponseBodyData extends TeaModel {
        /**
         * <p>The time when the credential was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00.000Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the collection credential. If no description is provided, null is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Application collection credential</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Indicates whether the credential is the default collection credential.</p>
         */
        @NameInMap("isDefault")
        public Boolean isDefault;

        /**
         * <p>The name of the collection credential. The name is case-sensitive and must be 1 to 32 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>prod01</p>
         */
        @NameInMap("keyName")
        public String keyName;

        /**
         * <p>The time when the credential was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00.000Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListLicenseKeysResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListLicenseKeysResponseBodyData self = new ListLicenseKeysResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListLicenseKeysResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListLicenseKeysResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListLicenseKeysResponseBodyData setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        public ListLicenseKeysResponseBodyData setKeyName(String keyName) {
            this.keyName = keyName;
            return this;
        }
        public String getKeyName() {
            return this.keyName;
        }

        public ListLicenseKeysResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
