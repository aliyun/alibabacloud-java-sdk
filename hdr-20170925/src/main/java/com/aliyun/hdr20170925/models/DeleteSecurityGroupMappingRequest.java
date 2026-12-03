// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteSecurityGroupMappingRequest extends TeaModel {
    /**
     * <p>The ID of the security group mapping.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000s6m4oayoga6446ago</p>
     */
    @NameInMap("SecurityGroupMappingId")
    public String securityGroupMappingId;

    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>The resource mapping type. Valid values:</p>
     * <ul>
     * <li>DR: production to disaster recovery</li>
     * <li>DRILL: production to drill</li>
     * <li>PRODUCT: non-cloud to Alibaba Cloud
     * Default value: DR.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SiteScopeType")
    public String siteScopeType;

    public static DeleteSecurityGroupMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSecurityGroupMappingRequest self = new DeleteSecurityGroupMappingRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSecurityGroupMappingRequest setSecurityGroupMappingId(String securityGroupMappingId) {
        this.securityGroupMappingId = securityGroupMappingId;
        return this;
    }
    public String getSecurityGroupMappingId() {
        return this.securityGroupMappingId;
    }

    public DeleteSecurityGroupMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DeleteSecurityGroupMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

}
