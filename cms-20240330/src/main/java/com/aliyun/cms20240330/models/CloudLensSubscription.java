// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CloudLensSubscription extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoIntegration")
    public Boolean autoIntegration;

    /**
     * <strong>example:</strong>
     * <p>rw-abcd</p>
     */
    @NameInMap("bindStorageInstanceId")
    public String bindStorageInstanceId;

    /**
     * <strong>example:</strong>
     * <p>CS_CloudLens</p>
     */
    @NameInMap("edition")
    public String edition;

    /**
     * <strong>example:</strong>
     * <p>acs.ack.cluster</p>
     */
    @NameInMap("entityType")
    public String entityType;

    /**
     * <strong>example:</strong>
     * <p>c123...</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <strong>example:</strong>
     * <p>ca22ssx</p>
     */
    @NameInMap("ownerInstanceId")
    public String ownerInstanceId;

    /**
     * <strong>example:</strong>
     * <p>ack</p>
     */
    @NameInMap("product")
    public String product;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <strong>example:</strong>
     * <p>INSTANCE</p>
     */
    @NameInMap("scope")
    public String scope;

    /**
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("source")
    public String source;

    /**
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>cls-xxxxxxxx</p>
     */
    @NameInMap("subscriptionId")
    public String subscriptionId;

    /**
     * <strong>example:</strong>
     * <p>default-cms-123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CloudLensSubscription build(java.util.Map<String, ?> map) throws Exception {
        CloudLensSubscription self = new CloudLensSubscription();
        return TeaModel.build(map, self);
    }

    public CloudLensSubscription setAutoIntegration(Boolean autoIntegration) {
        this.autoIntegration = autoIntegration;
        return this;
    }
    public Boolean getAutoIntegration() {
        return this.autoIntegration;
    }

    public CloudLensSubscription setBindStorageInstanceId(String bindStorageInstanceId) {
        this.bindStorageInstanceId = bindStorageInstanceId;
        return this;
    }
    public String getBindStorageInstanceId() {
        return this.bindStorageInstanceId;
    }

    public CloudLensSubscription setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public CloudLensSubscription setEntityType(String entityType) {
        this.entityType = entityType;
        return this;
    }
    public String getEntityType() {
        return this.entityType;
    }

    public CloudLensSubscription setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CloudLensSubscription setOwnerInstanceId(String ownerInstanceId) {
        this.ownerInstanceId = ownerInstanceId;
        return this;
    }
    public String getOwnerInstanceId() {
        return this.ownerInstanceId;
    }

    public CloudLensSubscription setProduct(String product) {
        this.product = product;
        return this;
    }
    public String getProduct() {
        return this.product;
    }

    public CloudLensSubscription setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CloudLensSubscription setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public CloudLensSubscription setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public CloudLensSubscription setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CloudLensSubscription setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public CloudLensSubscription setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
