// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class VerifyResourceOwnershipUniqueResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of resources in the resource ownership check results.</p>
     */
    @NameInMap("Resources")
    public java.util.List<VerifyResourceOwnershipUniqueResponseBodyResources> resources;

    public static VerifyResourceOwnershipUniqueResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VerifyResourceOwnershipUniqueResponseBody self = new VerifyResourceOwnershipUniqueResponseBody();
        return TeaModel.build(map, self);
    }

    public VerifyResourceOwnershipUniqueResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public VerifyResourceOwnershipUniqueResponseBody setResources(java.util.List<VerifyResourceOwnershipUniqueResponseBodyResources> resources) {
        this.resources = resources;
        return this;
    }
    public java.util.List<VerifyResourceOwnershipUniqueResponseBodyResources> getResources() {
        return this.resources;
    }

    public static class VerifyResourceOwnershipUniqueResponseBodyResources extends TeaModel {
        /**
         * <p>The region where the resource is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The ID of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-0jl0dwz61hn59tto****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The name of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D Department Office Network</p>
         */
        @NameInMap("ResourceName")
        public String resourceName;

        public static VerifyResourceOwnershipUniqueResponseBodyResources build(java.util.Map<String, ?> map) throws Exception {
            VerifyResourceOwnershipUniqueResponseBodyResources self = new VerifyResourceOwnershipUniqueResponseBodyResources();
            return TeaModel.build(map, self);
        }

        public VerifyResourceOwnershipUniqueResponseBodyResources setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public VerifyResourceOwnershipUniqueResponseBodyResources setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public VerifyResourceOwnershipUniqueResponseBodyResources setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

    }

}
