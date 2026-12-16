// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SaveAppProductAtomicRequest extends TeaModel {
    /**
     * <p>The business ID of the target site. Use a site that the current account has permissions to manage and where the standard CMS is initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261215090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The list of category UUIDs to associate with the product.</p>
     */
    @NameInMap("CategoryIds")
    public java.util.List<String> categoryIds;

    /**
     * <p>The idempotency token used to identify the same creation request. Keep the token and request content unchanged during retries.</p>
     * 
     * <strong>example:</strong>
     * <p>catalog-001-create-01</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Required when modifying a versioned record. Use the revision returned when reading the record. If a version conflict occurs, re-read the record first.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ExpectedRevision")
    public Long expectedRevision;

    /**
     * <p>The synchronization identifier of the product in the external system, used for subsequent lookups by business key.</p>
     * 
     * <strong>example:</strong>
     * <p>catalog-001</p>
     */
    @NameInMap("ExternalSyncKey")
    public String externalSyncKey;

    /**
     * <p>The writable fields of the product primary record. When creating a product, provide at least the title and slug.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;}</p>
     */
    @NameInMap("Product")
    public java.util.Map<String, ?> product;

    /**
     * <p>The UUID of the product to update. Provide this parameter along with ExpectedRevision when updating a product. Omit both parameters when creating a product.</p>
     * 
     * <strong>example:</strong>
     * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
     */
    @NameInMap("ProductId")
    public String productId;

    /**
     * <p>The product specification details. Each object describes a SKU and uses fields such as sku_code, spec_key, and price.</p>
     */
    @NameInMap("Skus")
    public java.util.List<java.util.Map<String, ?>> skus;

    /**
     * <p>The synchronization mode for child items. Use patch_children for partial updates and replace_children for full replacements. Provide all child items when performing a full replacement.</p>
     * 
     * <strong>example:</strong>
     * <p>patch_children</p>
     */
    @NameInMap("SyncMode")
    public String syncMode;

    public static SaveAppProductAtomicRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveAppProductAtomicRequest self = new SaveAppProductAtomicRequest();
        return TeaModel.build(map, self);
    }

    public SaveAppProductAtomicRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public SaveAppProductAtomicRequest setCategoryIds(java.util.List<String> categoryIds) {
        this.categoryIds = categoryIds;
        return this;
    }
    public java.util.List<String> getCategoryIds() {
        return this.categoryIds;
    }

    public SaveAppProductAtomicRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SaveAppProductAtomicRequest setExpectedRevision(Long expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    public SaveAppProductAtomicRequest setExternalSyncKey(String externalSyncKey) {
        this.externalSyncKey = externalSyncKey;
        return this;
    }
    public String getExternalSyncKey() {
        return this.externalSyncKey;
    }

    public SaveAppProductAtomicRequest setProduct(java.util.Map<String, ?> product) {
        this.product = product;
        return this;
    }
    public java.util.Map<String, ?> getProduct() {
        return this.product;
    }

    public SaveAppProductAtomicRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

    public SaveAppProductAtomicRequest setSkus(java.util.List<java.util.Map<String, ?>> skus) {
        this.skus = skus;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getSkus() {
        return this.skus;
    }

    public SaveAppProductAtomicRequest setSyncMode(String syncMode) {
        this.syncMode = syncMode;
        return this;
    }
    public String getSyncMode() {
        return this.syncMode;
    }

}
