// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class CreatePostpaidInstanceRequest extends TeaModel {
    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the Alibaba Cloud resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm4gh****wela</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    /**
     * <p>The sale features of the instance.</p>
     */
    @NameInMap("SaleSpec")
    public CreatePostpaidInstanceRequestSaleSpec saleSpec;

    public static CreatePostpaidInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePostpaidInstanceRequest self = new CreatePostpaidInstanceRequest();
        return TeaModel.build(map, self);
    }

    public CreatePostpaidInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreatePostpaidInstanceRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public CreatePostpaidInstanceRequest setSaleSpec(CreatePostpaidInstanceRequestSaleSpec saleSpec) {
        this.saleSpec = saleSpec;
        return this;
    }
    public CreatePostpaidInstanceRequestSaleSpec getSaleSpec() {
        return this.saleSpec;
    }

    public static class CreatePostpaidInstanceRequestSaleSpec extends TeaModel {
        /**
         * <p>Specifies whether to enable Log Service.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogService")
        public Boolean logService;

        /**
         * <p>The storage capacity of Log Service.</p>
         * 
         * <strong>example:</strong>
         * <p>0.5</p>
         */
        @NameInMap("LogStorage")
        public Double logStorage;

        public static CreatePostpaidInstanceRequestSaleSpec build(java.util.Map<String, ?> map) throws Exception {
            CreatePostpaidInstanceRequestSaleSpec self = new CreatePostpaidInstanceRequestSaleSpec();
            return TeaModel.build(map, self);
        }

        public CreatePostpaidInstanceRequestSaleSpec setLogService(Boolean logService) {
            this.logService = logService;
            return this;
        }
        public Boolean getLogService() {
            return this.logService;
        }

        public CreatePostpaidInstanceRequestSaleSpec setLogStorage(Double logStorage) {
            this.logStorage = logStorage;
            return this;
        }
        public Double getLogStorage() {
            return this.logStorage;
        }

    }

}
