// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantObjectBindingsByAsyncRequest extends TeaModel {
    /**
     * <p>The query dimension. A value of project indicates that resources bound to a specified project are queried. A value of tenant indicates that projects bound to a specified resource are queried.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tenant</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>The pagination cursor. This parameter can be omitted for the first query. To query the next page, pass the marker returned from the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>next-page-token</p>
     */
    @NameInMap("marker")
    public String marker;

    /**
     * <p>The maximum number of records to query per page. Default value: 10. If a value greater than 10 is specified, it is processed as 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>The name of the bound object. If key is project, specify the project name. If key is tenant, specify the tenant resource name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_quota</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The MaxCompute region ID where the resource resides. If omitted, the region in the call context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant in the call context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The type of the resource to attach. Common valid values include QUOTA (quota), NETWORKLINK (network connectivity), SERVER (external data source), and IMAGE (image).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>QUOTA</p>
     */
    @NameInMap("type")
    public String type;

    public static ListTenantObjectBindingsByAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTenantObjectBindingsByAsyncRequest self = new ListTenantObjectBindingsByAsyncRequest();
        return TeaModel.build(map, self);
    }

    public ListTenantObjectBindingsByAsyncRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public ListTenantObjectBindingsByAsyncRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListTenantObjectBindingsByAsyncRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListTenantObjectBindingsByAsyncRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListTenantObjectBindingsByAsyncRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListTenantObjectBindingsByAsyncRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public ListTenantObjectBindingsByAsyncRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
