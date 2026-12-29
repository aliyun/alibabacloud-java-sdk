// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class ListAccountsByLogRequest extends TeaModel {
    /**
     * <p>The code of the cloud provider.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hcloud</p>
     */
    @NameInMap("CloudCode")
    public String cloudCode;

    /**
     * <p>The list of log codes. This parameter is a repeatList array parameter that must be passed in dot-separated expanded form, for example, LogCodes.1=cloud_siem_hcloud_waf_alert_log. Passing a JSON array string directly is not supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>LogCodes.1=cloud_siem_hcloud_waf_alert_log</p>
     */
    @NameInMap("LogCodes")
    public java.util.List<String> logCodes;

    /**
     * <p>The code of the product.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>qcloud_waf</p>
     */
    @NameInMap("ProdCode")
    public String prodCode;

    /**
     * <p>The region where the CTDR data management center is located. Select the management center based on the region of your assets. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: the assets belong to the Chinese mainland or Hong Kong (China).</li>
     * <li>ap-southeast-1: the assets belong to regions outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the member to which the administrator switches the view.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type.</p>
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

    public static ListAccountsByLogRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAccountsByLogRequest self = new ListAccountsByLogRequest();
        return TeaModel.build(map, self);
    }

    public ListAccountsByLogRequest setCloudCode(String cloudCode) {
        this.cloudCode = cloudCode;
        return this;
    }
    public String getCloudCode() {
        return this.cloudCode;
    }

    public ListAccountsByLogRequest setLogCodes(java.util.List<String> logCodes) {
        this.logCodes = logCodes;
        return this;
    }
    public java.util.List<String> getLogCodes() {
        return this.logCodes;
    }

    public ListAccountsByLogRequest setProdCode(String prodCode) {
        this.prodCode = prodCode;
        return this;
    }
    public String getProdCode() {
        return this.prodCode;
    }

    public ListAccountsByLogRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListAccountsByLogRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public ListAccountsByLogRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

}
