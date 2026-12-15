// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzedResourceResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>E50DF194-4173-5ECF-A2C1-EB2BF7C54868</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of the analyzed resource.</p>
     */
    @NameInMap("Resource")
    public GetAnalyzedResourceResponseBodyResource resource;

    public static GetAnalyzedResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzedResourceResponseBody self = new GetAnalyzedResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAnalyzedResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAnalyzedResourceResponseBody setResource(GetAnalyzedResourceResponseBodyResource resource) {
        this.resource = resource;
        return this;
    }
    public GetAnalyzedResourceResponseBodyResource getResource() {
        return this.resource;
    }

    public static class GetAnalyzedResourceResponseBodyResource extends TeaModel {
        /**
         * <p>The list of actions that external principals are allowed to perform on the resource. This parameter is returned only when an external access finding exists for the resource.</p>
         */
        @NameInMap("Actions")
        public java.util.List<String> actions;

        /**
         * <p>The time when the resource was last analyzed. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-19T08:02:36Z</p>
         */
        @NameInMap("AnalyzedTime")
        public String analyzedTime;

        /**
         * <p>The time when the finding for the resource was created. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T14:04:55Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The reason for the analysis error, if an error occurred during analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>Indicates whether all external access is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPublic")
        public Boolean isPublic;

        /**
         * <p>The resource ARN.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1944809621972557:role/testrole</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        /**
         * <p>The ID of the account that owns the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1944809621972557</p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACS::RAM::Role</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The exposure paths. This parameter has a value only when the resource type is OSS Bucket.</p>
         */
        @NameInMap("SourceTypes")
        public java.util.List<String> sourceTypes;

        /**
         * <p>The current status of the finding generated from the analyzed resource.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The time when the finding for the resource was updated. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-19T08:02:36Z</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static GetAnalyzedResourceResponseBodyResource build(java.util.Map<String, ?> map) throws Exception {
            GetAnalyzedResourceResponseBodyResource self = new GetAnalyzedResourceResponseBodyResource();
            return TeaModel.build(map, self);
        }

        public GetAnalyzedResourceResponseBodyResource setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        public GetAnalyzedResourceResponseBodyResource setAnalyzedTime(String analyzedTime) {
            this.analyzedTime = analyzedTime;
            return this;
        }
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        public GetAnalyzedResourceResponseBodyResource setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetAnalyzedResourceResponseBodyResource setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public GetAnalyzedResourceResponseBodyResource setIsPublic(Boolean isPublic) {
            this.isPublic = isPublic;
            return this;
        }
        public Boolean getIsPublic() {
            return this.isPublic;
        }

        public GetAnalyzedResourceResponseBodyResource setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

        public GetAnalyzedResourceResponseBodyResource setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public GetAnalyzedResourceResponseBodyResource setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetAnalyzedResourceResponseBodyResource setSourceTypes(java.util.List<String> sourceTypes) {
            this.sourceTypes = sourceTypes;
            return this;
        }
        public java.util.List<String> getSourceTypes() {
            return this.sourceTypes;
        }

        public GetAnalyzedResourceResponseBodyResource setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAnalyzedResourceResponseBodyResource setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

}
