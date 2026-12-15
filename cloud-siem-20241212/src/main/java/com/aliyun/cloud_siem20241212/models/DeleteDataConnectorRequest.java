// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class DeleteDataConnectorRequest extends TeaModel {
    /**
     * <p>The ID of the collector to delete.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dc-07423146****</p>
     */
    @NameInMap("DataConnectorId")
    public String dataConnectorId;

    /**
     * <p>The display language of the returned content. zh indicates Chinese, and en indicates English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The user ID from the member perspective.</p>
     * 
     * <strong>example:</strong>
     * <p>173326****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    public static DeleteDataConnectorRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataConnectorRequest self = new DeleteDataConnectorRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDataConnectorRequest setDataConnectorId(String dataConnectorId) {
        this.dataConnectorId = dataConnectorId;
        return this;
    }
    public String getDataConnectorId() {
        return this.dataConnectorId;
    }

    public DeleteDataConnectorRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DeleteDataConnectorRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DeleteDataConnectorRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

}
