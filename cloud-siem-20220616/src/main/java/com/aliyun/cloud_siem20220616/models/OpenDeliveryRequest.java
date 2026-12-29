// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class OpenDeliveryRequest extends TeaModel {
    /**
     * <p>The log code of the cloud service, such as the process log in Security Center. This parameter is optional. If you do not specify this parameter, the operation applies to all logs of the cloud service.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_siem_cfw_flow</p>
     */
    @NameInMap("LogCode")
    public String logCode;

    /**
     * <p>The code of the cloud service. Valid values:</p>
     * <ul>
     * <li>qcloud_waf</li>
     * <li>qlcoud_cfw</li>
     * <li>hcloud_waf</li>
     * <li>hcloud_cfw</li>
     * <li>ddos</li>
     * <li>sas</li>
     * <li>cfw</li>
     * <li>config</li>
     * <li>csk</li>
     * <li>fc</li>
     * <li>rds</li>
     * <li>nas</li>
     * <li>apigateway</li>
     * <li>cdn</li>
     * <li>mongodb</li>
     * <li>eip</li>
     * <li>slb</li>
     * <li>vpc</li>
     * <li>actiontrail</li>
     * <li>waf</li>
     * <li>bastionhost</li>
     * <li>oss</li>
     * <li>polardb</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cfw</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The region where the data management center of Threat Analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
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
     * <p>The ID of the member whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li>0: the view of the current Alibaba Cloud account.</li>
     * <li>1: the view of all accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    public static OpenDeliveryRequest build(java.util.Map<String, ?> map) throws Exception {
        OpenDeliveryRequest self = new OpenDeliveryRequest();
        return TeaModel.build(map, self);
    }

    public OpenDeliveryRequest setLogCode(String logCode) {
        this.logCode = logCode;
        return this;
    }
    public String getLogCode() {
        return this.logCode;
    }

    public OpenDeliveryRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public OpenDeliveryRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public OpenDeliveryRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public OpenDeliveryRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

}
