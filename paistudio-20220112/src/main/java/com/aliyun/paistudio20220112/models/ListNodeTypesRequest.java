// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListNodeTypesRequest extends TeaModel {
    /**
     * <p>The accelerator type, such as CPU or GPU.</p>
     * 
     * <strong>example:</strong>
     * <p>GPU</p>
     */
    @NameInMap("AcceleratorType")
    public String acceleratorType;

    /**
     * <p>The GPU type. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>A10</p>
     */
    @NameInMap("GPUType")
    public String GPUType;

    /**
     * <p>The list of resource node specifications, separated by commas. If this parameter is not specified, a list of machines for all resource node specifications is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.c6.large,ecs.gn7i-c32g1.8xlarge</p>
     */
    @NameInMap("NodeTypes")
    public String nodeTypes;

    /**
     * <p>The resource quota ID. You must specify either this parameter or the <code>ResourceGroupIds</code> parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>quota123</p>
     */
    @NameInMap("QuotaId")
    public String quotaId;

    /**
     * <p>The list of resource group IDs, separated by commas. You must specify either this parameter or the <code>QuotaIds</code> parameter. Constraints: The <code>UserId</code> of the specified <code>ResourceGroupId</code> must match the <code>UserId</code> of the request. The types of the specified resource groups must be consistent. The VPCs recorded for the specified resource groups must be consistent.</p>
     * 
     * <strong>example:</strong>
     * <p>rg123,rg456</p>
     */
    @NameInMap("ResourceGroupIds")
    public String resourceGroupIds;

    public static ListNodeTypesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListNodeTypesRequest self = new ListNodeTypesRequest();
        return TeaModel.build(map, self);
    }

    public ListNodeTypesRequest setAcceleratorType(String acceleratorType) {
        this.acceleratorType = acceleratorType;
        return this;
    }
    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    public ListNodeTypesRequest setGPUType(String GPUType) {
        this.GPUType = GPUType;
        return this;
    }
    public String getGPUType() {
        return this.GPUType;
    }

    public ListNodeTypesRequest setNodeTypes(String nodeTypes) {
        this.nodeTypes = nodeTypes;
        return this;
    }
    public String getNodeTypes() {
        return this.nodeTypes;
    }

    public ListNodeTypesRequest setQuotaId(String quotaId) {
        this.quotaId = quotaId;
        return this;
    }
    public String getQuotaId() {
        return this.quotaId;
    }

    public ListNodeTypesRequest setResourceGroupIds(String resourceGroupIds) {
        this.resourceGroupIds = resourceGroupIds;
        return this;
    }
    public String getResourceGroupIds() {
        return this.resourceGroupIds;
    }

}
