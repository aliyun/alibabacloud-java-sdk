// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class PrepareMcpAuthorizationRequest extends TeaModel {
    /**
     * <p>The business channel. Valid values: ENTERPRISE and BUSINESS. Default value: ENTERPRISE.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the end user. If the user does not exist, automatic creation of a convenience account is performed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>user01</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The validity period of the token, in seconds. Default value: 15552000 (180 days). Valid values: 1 to 15552000.</p>
     * 
     * <strong>example:</strong>
     * <p>15552000</p>
     */
    @NameInMap("Expiration")
    public Integer expiration;

    /**
     * <p>The authorized resource. Currently, only a single cloud desktop pool (DESKTOP_GROUP) is supported.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Resource")
    public PrepareMcpAuthorizationRequestResource resource;

    public static PrepareMcpAuthorizationRequest build(java.util.Map<String, ?> map) throws Exception {
        PrepareMcpAuthorizationRequest self = new PrepareMcpAuthorizationRequest();
        return TeaModel.build(map, self);
    }

    public PrepareMcpAuthorizationRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public PrepareMcpAuthorizationRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public PrepareMcpAuthorizationRequest setExpiration(Integer expiration) {
        this.expiration = expiration;
        return this;
    }
    public Integer getExpiration() {
        return this.expiration;
    }

    public PrepareMcpAuthorizationRequest setResource(PrepareMcpAuthorizationRequestResource resource) {
        this.resource = resource;
        return this;
    }
    public PrepareMcpAuthorizationRequestResource getResource() {
        return this.resource;
    }

    public static class PrepareMcpAuthorizationRequestResource extends TeaModel {
        /**
         * <p>The resource ID, which is the cloud desktop pool ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dg-2i8qxpv6t1a03****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The resource type. Currently, only DESKTOP_GROUP is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DESKTOP_GROUP</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        public static PrepareMcpAuthorizationRequestResource build(java.util.Map<String, ?> map) throws Exception {
            PrepareMcpAuthorizationRequestResource self = new PrepareMcpAuthorizationRequestResource();
            return TeaModel.build(map, self);
        }

        public PrepareMcpAuthorizationRequestResource setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public PrepareMcpAuthorizationRequestResource setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

}
