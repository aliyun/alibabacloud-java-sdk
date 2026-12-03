// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateManagedTransformRequest extends TeaModel {
    /**
     * <p>Specifies whether to add the visitor geolocation header. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("AddClientGeolocationHeader")
    public String addClientGeolocationHeader;

    /**
     * <p>Specifies whether to add the ali-real-client-ip header that contains the real client IP address. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("AddRealClientIpHeader")
    public String addRealClientIpHeader;

    /**
     * <p>The name of the real client IP address header. The name must start with a letter and can contain digits and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>test-header</p>
     */
    @NameInMap("RealClientIpHeaderName")
    public String realClientIpHeaderName;

    /**
     * <p>The ID of the site. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The version number of the site. For sites with version management enabled, you can use this parameter to specify the site version to which the configuration applies. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SiteVersion")
    public Integer siteVersion;

    public static UpdateManagedTransformRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateManagedTransformRequest self = new UpdateManagedTransformRequest();
        return TeaModel.build(map, self);
    }

    public UpdateManagedTransformRequest setAddClientGeolocationHeader(String addClientGeolocationHeader) {
        this.addClientGeolocationHeader = addClientGeolocationHeader;
        return this;
    }
    public String getAddClientGeolocationHeader() {
        return this.addClientGeolocationHeader;
    }

    public UpdateManagedTransformRequest setAddRealClientIpHeader(String addRealClientIpHeader) {
        this.addRealClientIpHeader = addRealClientIpHeader;
        return this;
    }
    public String getAddRealClientIpHeader() {
        return this.addRealClientIpHeader;
    }

    public UpdateManagedTransformRequest setRealClientIpHeaderName(String realClientIpHeaderName) {
        this.realClientIpHeaderName = realClientIpHeaderName;
        return this;
    }
    public String getRealClientIpHeaderName() {
        return this.realClientIpHeaderName;
    }

    public UpdateManagedTransformRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public UpdateManagedTransformRequest setSiteVersion(Integer siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public Integer getSiteVersion() {
        return this.siteVersion;
    }

}
