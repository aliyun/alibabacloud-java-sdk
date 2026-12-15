// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListAnalyzedResourcesResponseBody extends TeaModel {
    /**
     * <p>The list of analyzed resources.</p>
     */
    @NameInMap("AnalyzedResources")
    public java.util.List<ListAnalyzedResourcesResponseBodyAnalyzedResources> analyzedResources;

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

    public static ListAnalyzedResourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAnalyzedResourcesResponseBody self = new ListAnalyzedResourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAnalyzedResourcesResponseBody setAnalyzedResources(java.util.List<ListAnalyzedResourcesResponseBodyAnalyzedResources> analyzedResources) {
        this.analyzedResources = analyzedResources;
        return this;
    }
    public java.util.List<ListAnalyzedResourcesResponseBodyAnalyzedResources> getAnalyzedResources() {
        return this.analyzedResources;
    }

    public ListAnalyzedResourcesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAnalyzedResourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAnalyzedResourcesResponseBodyAnalyzedResources extends TeaModel {
        /**
         * <p>The resource ARN.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        /**
         * <p>The ID of the account that owns the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("ResourceOwnerAccount")
        public String resourceOwnerAccount;

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACS::OSS::Bucket</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        public static ListAnalyzedResourcesResponseBodyAnalyzedResources build(java.util.Map<String, ?> map) throws Exception {
            ListAnalyzedResourcesResponseBodyAnalyzedResources self = new ListAnalyzedResourcesResponseBodyAnalyzedResources();
            return TeaModel.build(map, self);
        }

        public ListAnalyzedResourcesResponseBodyAnalyzedResources setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

        public ListAnalyzedResourcesResponseBodyAnalyzedResources setResourceOwnerAccount(String resourceOwnerAccount) {
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        public ListAnalyzedResourcesResponseBodyAnalyzedResources setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

}
