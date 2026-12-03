// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateSiteRequest extends TeaModel {
    /**
     * <p>The access type of the site. Valid values:</p>
     * <ul>
     * <li><strong>NS</strong>: Access by using managed name servers.</li>
     * <li><strong>CNAME</strong>: Access by configuring a CNAME record.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NS</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <p>The acceleration region. Valid values:</p>
     * <ul>
     * <li><strong>domestic</strong>: The Chinese mainland.</li>
     * <li><strong>global</strong>: Global.</li>
     * <li><strong>overseas</strong>: Global (excluding the Chinese mainland).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>domestic</p>
     */
    @NameInMap("Coverage")
    public String coverage;

    /**
     * <p>The instance ID. You can obtain the instance ID by calling the <a href="https://help.aliyun.com/document_detail/2852398.html">ListUserRatePlanInstances</a> operation. Specify at least one of the instance ID and the site ID. If both are specified, the instance ID takes precedence.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dbaudit-cn-nwy349jdb03</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The resource group ID. If you do not specify this parameter, the system automatically uses the default resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmw4znnok****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The UID of the owner of the site plan associated with the site. By default, you do not need to specify this parameter. Specify this parameter only when you use a cross-account shared site plan.</p>
     * 
     * <strong>example:</strong>
     * <p>122********801267</p>
     */
    @NameInMap("ResourceOwner")
    public Long resourceOwner;

    /**
     * <p>The site name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("SiteName")
    public String siteName;

    public static CreateSiteRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSiteRequest self = new CreateSiteRequest();
        return TeaModel.build(map, self);
    }

    public CreateSiteRequest setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public CreateSiteRequest setCoverage(String coverage) {
        this.coverage = coverage;
        return this;
    }
    public String getCoverage() {
        return this.coverage;
    }

    public CreateSiteRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateSiteRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateSiteRequest setResourceOwner(Long resourceOwner) {
        this.resourceOwner = resourceOwner;
        return this;
    }
    public Long getResourceOwner() {
        return this.resourceOwner;
    }

    public CreateSiteRequest setSiteName(String siteName) {
        this.siteName = siteName;
        return this;
    }
    public String getSiteName() {
        return this.siteName;
    }

}
