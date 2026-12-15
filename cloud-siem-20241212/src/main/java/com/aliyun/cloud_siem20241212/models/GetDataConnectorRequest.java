// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetDataConnectorRequest extends TeaModel {
    /**
     * <p>The ID of the data connector.</p>
     * 
     * <strong>example:</strong>
     * <p>dc-d77aa32c703070bf707157bccbc115f1</p>
     */
    @NameInMap("DataConnectorId")
    public String dataConnectorId;

    /**
     * <p>The name of the data connector.</p>
     * 
     * <strong>example:</strong>
     * <p>SAS-CTDR-2026070210****</p>
     */
    @NameInMap("DataConnectorName")
    public String dataConnectorName;

    /**
     * <p>The language of the returned message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region where the data management center for threat analysis is located. Select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Select this value if your assets are located in the Chinese mainland or Hong Kong (China).</li>
     * <li>ap-southeast-1: Select this value if your assets are located outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    public static GetDataConnectorRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDataConnectorRequest self = new GetDataConnectorRequest();
        return TeaModel.build(map, self);
    }

    public GetDataConnectorRequest setDataConnectorId(String dataConnectorId) {
        this.dataConnectorId = dataConnectorId;
        return this;
    }
    public String getDataConnectorId() {
        return this.dataConnectorId;
    }

    public GetDataConnectorRequest setDataConnectorName(String dataConnectorName) {
        this.dataConnectorName = dataConnectorName;
        return this;
    }
    public String getDataConnectorName() {
        return this.dataConnectorName;
    }

    public GetDataConnectorRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetDataConnectorRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetDataConnectorRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

}
