// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class PrepareMcpAuthorizationShrinkRequest extends TeaModel {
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
    public String resourceShrink;

    public static PrepareMcpAuthorizationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        PrepareMcpAuthorizationShrinkRequest self = new PrepareMcpAuthorizationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public PrepareMcpAuthorizationShrinkRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public PrepareMcpAuthorizationShrinkRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public PrepareMcpAuthorizationShrinkRequest setExpiration(Integer expiration) {
        this.expiration = expiration;
        return this;
    }
    public Integer getExpiration() {
        return this.expiration;
    }

    public PrepareMcpAuthorizationShrinkRequest setResourceShrink(String resourceShrink) {
        this.resourceShrink = resourceShrink;
        return this;
    }
    public String getResourceShrink() {
        return this.resourceShrink;
    }

}
