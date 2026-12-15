// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListFindingsResponseBody extends TeaModel {
    /**
     * <p>The list of findings.</p>
     */
    @NameInMap("Findings")
    public java.util.List<ListFindingsResponseBodyFindings> findings;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFindingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFindingsResponseBody self = new ListFindingsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFindingsResponseBody setFindings(java.util.List<ListFindingsResponseBodyFindings> findings) {
        this.findings = findings;
        return this;
    }
    public java.util.List<ListFindingsResponseBodyFindings> getFindings() {
        return this.findings;
    }

    public ListFindingsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListFindingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFindingsResponseBodyFindings extends TeaModel {
        /**
         * <p>The time when the resource was last analyzed. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-15T08:30:00Z</p>
         */
        @NameInMap("AnalyzedTime")
        public String analyzedTime;

        /**
         * <p>The time when the finding was created. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-10T06:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The error message during analysis. This value is empty if no error occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>The type of the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>ExternalAccess</p>
         */
        @NameInMap("FindingType")
        public String findingType;

        /**
         * <p>The unique identifier of the finding.</p>
         * 
         * <strong>example:</strong>
         * <p>53218979-82fe-476d-bba5-09879ef24b66</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the analyzed resource.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        /**
         * <p>The account ID that owns the analyzed resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The type of the analyzed resource.</p>
         * 
         * <strong>example:</strong>
         * <p>ACS::RAM::Role</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The status of the finding. Valid values:</p>
         * <ul>
         * <li>Active: Active.</li>
         * <li>Resolved: Resolved.</li>
         * <li>Archived: Archived.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The time when the finding was last updated. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-15T08:30:00Z</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static ListFindingsResponseBodyFindings build(java.util.Map<String, ?> map) throws Exception {
            ListFindingsResponseBodyFindings self = new ListFindingsResponseBodyFindings();
            return TeaModel.build(map, self);
        }

        public ListFindingsResponseBodyFindings setAnalyzedTime(String analyzedTime) {
            this.analyzedTime = analyzedTime;
            return this;
        }
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        public ListFindingsResponseBodyFindings setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public ListFindingsResponseBodyFindings setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public ListFindingsResponseBodyFindings setFindingType(String findingType) {
            this.findingType = findingType;
            return this;
        }
        public String getFindingType() {
            return this.findingType;
        }

        public ListFindingsResponseBodyFindings setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListFindingsResponseBodyFindings setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

        public ListFindingsResponseBodyFindings setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public ListFindingsResponseBodyFindings setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public ListFindingsResponseBodyFindings setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListFindingsResponseBodyFindings setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

}
