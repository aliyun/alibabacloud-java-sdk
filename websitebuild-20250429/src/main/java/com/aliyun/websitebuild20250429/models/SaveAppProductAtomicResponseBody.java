// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SaveAppProductAtomicResponseBody extends TeaModel {
    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SITE_ACCESS_DENIED</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The result of saving the product, its categories, and its specifications in a single transaction.</p>
     */
    @NameInMap("Data")
    public SaveAppProductAtomicResponseBodyData data;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>No permissions to access the target site</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SaveAppProductAtomicResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SaveAppProductAtomicResponseBody self = new SaveAppProductAtomicResponseBody();
        return TeaModel.build(map, self);
    }

    public SaveAppProductAtomicResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SaveAppProductAtomicResponseBody setData(SaveAppProductAtomicResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SaveAppProductAtomicResponseBodyData getData() {
        return this.data;
    }

    public SaveAppProductAtomicResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SaveAppProductAtomicResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SaveAppProductAtomicResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SaveAppProductAtomicResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether a record was created.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Created")
        public Boolean created;

        /**
         * <p>The saved product main record.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;,&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;,&quot;revision&quot;:3}</p>
         */
        @NameInMap("Product")
        public java.util.Map<String, ?> product;

        /**
         * <p>The product-category association records returned in this save operation.</p>
         */
        @NameInMap("ProductCategoryLinks")
        public java.util.List<java.util.Map<String, ?>> productCategoryLinks;

        /**
         * <p>The SKU records returned in this save operation.</p>
         */
        @NameInMap("ProductSkus")
        public java.util.List<java.util.Map<String, ?>> productSkus;

        /**
         * <p>The record version number after the operation is completed. You can use this version number for the next version check.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static SaveAppProductAtomicResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SaveAppProductAtomicResponseBodyData self = new SaveAppProductAtomicResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SaveAppProductAtomicResponseBodyData setCreated(Boolean created) {
            this.created = created;
            return this;
        }
        public Boolean getCreated() {
            return this.created;
        }

        public SaveAppProductAtomicResponseBodyData setProduct(java.util.Map<String, ?> product) {
            this.product = product;
            return this;
        }
        public java.util.Map<String, ?> getProduct() {
            return this.product;
        }

        public SaveAppProductAtomicResponseBodyData setProductCategoryLinks(java.util.List<java.util.Map<String, ?>> productCategoryLinks) {
            this.productCategoryLinks = productCategoryLinks;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getProductCategoryLinks() {
            return this.productCategoryLinks;
        }

        public SaveAppProductAtomicResponseBodyData setProductSkus(java.util.List<java.util.Map<String, ?>> productSkus) {
            this.productSkus = productSkus;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getProductSkus() {
            return this.productSkus;
        }

        public SaveAppProductAtomicResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
