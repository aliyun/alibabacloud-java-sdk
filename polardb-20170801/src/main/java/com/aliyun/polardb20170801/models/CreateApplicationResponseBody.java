// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateApplicationResponseBody extends TeaModel {
    /**
     * <p>The application ID.</p>
     * 
     * <strong>example:</strong>
     * <p>pa-********************</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The list of subcomponents.</p>
     */
    @NameInMap("Components")
    public java.util.List<CreateApplicationResponseBodyComponents> components;

    /**
     * <p>The application description.</p>
     * 
     * <strong>example:</strong>
     * <p>myapp</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the model space. This parameter is returned when the model space is formally created and used.</p>
     * 
     * <strong>example:</strong>
     * <p>pms-app01a2b3c4d5e6f7</p>
     */
    @NameInMap("ModelSpaceName")
    public String modelSpaceName;

    /**
     * <p>The generated order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2148126708*****</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3E5CD764-FCCA-5C9C-838E-20E0DE84B2AF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the resources are sufficient. This parameter is returned only when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ResourceAvailable")
    public Boolean resourceAvailable;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-********************</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>Indicates whether the model space is used. This parameter is returned during a dry run.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UseModelSpace")
    public Boolean useModelSpace;

    public static CreateApplicationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateApplicationResponseBody self = new CreateApplicationResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateApplicationResponseBody setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public CreateApplicationResponseBody setComponents(java.util.List<CreateApplicationResponseBodyComponents> components) {
        this.components = components;
        return this;
    }
    public java.util.List<CreateApplicationResponseBodyComponents> getComponents() {
        return this.components;
    }

    public CreateApplicationResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateApplicationResponseBody setModelSpaceName(String modelSpaceName) {
        this.modelSpaceName = modelSpaceName;
        return this;
    }
    public String getModelSpaceName() {
        return this.modelSpaceName;
    }

    public CreateApplicationResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public CreateApplicationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateApplicationResponseBody setResourceAvailable(Boolean resourceAvailable) {
        this.resourceAvailable = resourceAvailable;
        return this;
    }
    public Boolean getResourceAvailable() {
        return this.resourceAvailable;
    }

    public CreateApplicationResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateApplicationResponseBody setUseModelSpace(Boolean useModelSpace) {
        this.useModelSpace = useModelSpace;
        return this;
    }
    public Boolean getUseModelSpace() {
        return this.useModelSpace;
    }

    public static class CreateApplicationResponseBodyComponents extends TeaModel {
        /**
         * <p>The subcomponent ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pac-********************</p>
         */
        @NameInMap("ComponentId")
        public String componentId;

        public static CreateApplicationResponseBodyComponents build(java.util.Map<String, ?> map) throws Exception {
            CreateApplicationResponseBodyComponents self = new CreateApplicationResponseBodyComponents();
            return TeaModel.build(map, self);
        }

        public CreateApplicationResponseBodyComponents setComponentId(String componentId) {
            this.componentId = componentId;
            return this;
        }
        public String getComponentId() {
            return this.componentId;
        }

    }

}
