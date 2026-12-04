// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eas20210701.models;

import com.aliyun.tea.*;

public class UpdateVirtualResourceRequest extends TeaModel {
    /**
     * <p>Specifies whether to disable the protection period for spot instances.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DisableSpotProtectionPeriod")
    public Boolean disableSpotProtectionPeriod;

    /**
     * <p>The list of resources contained in the virtual resource group.</p>
     * <blockquote>
     * <p>Notice: If specified, the previous data will be overwritten.</notice></p>
     * </blockquote>
     */
    @NameInMap("Resources")
    public java.util.List<UpdateVirtualResourceRequestResources> resources;

    /**
     * <p>The new name of the virtual resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>NewMyVirtualResource</p>
     */
    @NameInMap("VirtualResourceName")
    public String virtualResourceName;

    public static UpdateVirtualResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateVirtualResourceRequest self = new UpdateVirtualResourceRequest();
        return TeaModel.build(map, self);
    }

    public UpdateVirtualResourceRequest setDisableSpotProtectionPeriod(Boolean disableSpotProtectionPeriod) {
        this.disableSpotProtectionPeriod = disableSpotProtectionPeriod;
        return this;
    }
    public Boolean getDisableSpotProtectionPeriod() {
        return this.disableSpotProtectionPeriod;
    }

    public UpdateVirtualResourceRequest setResources(java.util.List<UpdateVirtualResourceRequestResources> resources) {
        this.resources = resources;
        return this;
    }
    public java.util.List<UpdateVirtualResourceRequestResources> getResources() {
        return this.resources;
    }

    public UpdateVirtualResourceRequest setVirtualResourceName(String virtualResourceName) {
        this.virtualResourceName = virtualResourceName;
        return this;
    }
    public String getVirtualResourceName() {
        return this.virtualResourceName;
    }

    public static class UpdateVirtualResourceRequestResources extends TeaModel {
        /**
         * <p>The instance type of the public resource group.</p>
         * <blockquote>
         * <p>Notice: You must specify exactly one of the InstanceType, ResourceId, and QuotaId fields.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ecs.s6-c1m2.xlarge</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The resource scheduling priority. A larger value indicates a higher scheduling priority.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The Lingjun resource quota ID.</p>
         * <blockquote>
         * <p>Notice: You must specify exactly one of the InstanceType, ResourceId, and QuotaId fields.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>quota185lqf994k6</p>
         */
        @NameInMap("QuotaId")
        public String quotaId;

        /**
         * <p>The region where the resource resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The ID of the dedicated resource group. For more information about how to query the ID of a dedicated resource group, see <a href="https://help.aliyun.com/document_detail/412133.html">ListResources</a>.</p>
         * <blockquote>
         * <p>Notice: You must specify exactly one of the InstanceType, ResourceId, and QuotaId fields.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>eas-r-g55ieatgg3butwrn7a</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The maximum price for spot instances in the public resource group.
         * <notice>If this parameter is not specified, spot instances are not used.</notice></p>
         * 
         * <strong>example:</strong>
         * <p>10.05</p>
         */
        @NameInMap("SpotPriceLimit")
        public Float spotPriceLimit;

        public static UpdateVirtualResourceRequestResources build(java.util.Map<String, ?> map) throws Exception {
            UpdateVirtualResourceRequestResources self = new UpdateVirtualResourceRequestResources();
            return TeaModel.build(map, self);
        }

        public UpdateVirtualResourceRequestResources setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public UpdateVirtualResourceRequestResources setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateVirtualResourceRequestResources setQuotaId(String quotaId) {
            this.quotaId = quotaId;
            return this;
        }
        public String getQuotaId() {
            return this.quotaId;
        }

        public UpdateVirtualResourceRequestResources setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public UpdateVirtualResourceRequestResources setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public UpdateVirtualResourceRequestResources setSpotPriceLimit(Float spotPriceLimit) {
            this.spotPriceLimit = spotPriceLimit;
            return this;
        }
        public Float getSpotPriceLimit() {
            return this.spotPriceLimit;
        }

    }

}
